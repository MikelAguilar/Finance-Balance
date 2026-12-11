package com.miguelaguilar.financebalance.data.security

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyPermanentlyInvalidatedException
import android.security.keystore.KeyProperties
import android.security.keystore.StrongBoxUnavailableException
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.fragment.app.FragmentActivity
import com.miguelaguilar.financebalance.R
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.security.KeyFactory
import java.security.KeyPairGenerator
import java.security.KeyStore
import java.security.PrivateKey
import java.security.PublicKey
import java.security.spec.MGF1ParameterSpec
import java.security.spec.X509EncodedKeySpec
import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.OAEPParameterSpec
import javax.crypto.spec.PSource
import javax.crypto.spec.SecretKeySpec
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

private val Context.vaultDataStore by preferencesDataStore(name = "token_vault")

data class Tokens(val access: String, val refresh: String)

/**
 * Tokens cifrados con AES-256-GCM; esa clave AES va envuelta con RSA-OAEP.
 * La clave RSA vive en el Keystore (StrongBox si existe): la pública cifra sin huella
 * (el Authenticator guarda en segundo plano) y la privada, que nunca sale del chip,
 * exige BIOMETRIC_STRONG en cada uso para descifrar.
 */
@Singleton
class TokenVault @Inject constructor(
    @ApplicationContext private val context: Context
) {
    @Volatile
    private var tokens: Tokens? = null

    fun accessToken(): String? = tokens?.access

    fun refreshToken(): String? = tokens?.refresh

    suspend fun hasSavedSession(): Boolean = context.vaultDataStore.data.first()[WRAPPED_KEY] != null

    suspend fun save(newTokens: Tokens) {
        val aesKey = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES).apply { init(256) }.generateKey()
        val aes = Cipher.getInstance(AES_MODE).apply { init(Cipher.ENCRYPT_MODE, aesKey) }
        val data = aes.doFinal("${newTokens.access}\n${newTokens.refresh}".toByteArray())
        val rsa = Cipher.getInstance(RSA_MODE).apply { init(Cipher.ENCRYPT_MODE, publicKey(), OAEP) }
        val wrappedKey = rsa.doFinal(aesKey.encoded)
        context.vaultDataStore.edit {
            it[WRAPPED_KEY] = encode(wrappedKey)
            it[IV] = encode(aes.iv)
            it[DATA] = encode(data)
        }
        tokens = newTokens
    }

    suspend fun unlock(activity: FragmentActivity): Boolean {
        val prefs = context.vaultDataStore.data.first()
        val wrappedKey = prefs[WRAPPED_KEY] ?: return false
        val iv = prefs[IV] ?: return false
        val data = prefs[DATA] ?: return false
        val privateKey = keyStore().getKey(ALIAS, null) as PrivateKey? ?: return false

        // Si se agregó o borró una huella, la clave queda invalidada: se borra todo y hay que volver a iniciar sesión.
        val rsa = try {
            Cipher.getInstance(RSA_MODE).apply { init(Cipher.DECRYPT_MODE, privateKey, OAEP) }
        } catch (e: KeyPermanentlyInvalidatedException) {
            clear()
            return false
        }
        val authorized = authenticate(activity, rsa) ?: return false

        val aesKey = SecretKeySpec(authorized.doFinal(decode(wrappedKey)), KeyProperties.KEY_ALGORITHM_AES)
        val plain = Cipher.getInstance(AES_MODE)
            .apply { init(Cipher.DECRYPT_MODE, aesKey, GCMParameterSpec(TAG_BITS, decode(iv))) }
            .doFinal(decode(data))
        val (access, refresh) = String(plain).split("\n")
        tokens = Tokens(access, refresh)
        return true
    }

    fun lock() {
        tokens = null
    }

    suspend fun clear() {
        tokens = null
        context.vaultDataStore.edit { it.clear() }
        keyStore().deleteEntry(ALIAS)
    }

    private suspend fun authenticate(activity: FragmentActivity, cipher: Cipher): Cipher? =
        withContext(Dispatchers.Main) {
            suspendCancellableCoroutine { continuation ->
                val callback = object : BiometricPrompt.AuthenticationCallback() {
                    override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                        continuation.resume(result.cryptoObject?.cipher)
                    }

                    override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                        continuation.resume(null)
                    }
                }
                val prompt = BiometricPrompt(activity, ContextCompat.getMainExecutor(activity), callback)
                val info = BiometricPrompt.PromptInfo.Builder()
                    .setTitle(activity.getString(R.string.biometric_prompt_title))
                    .setNegativeButtonText(activity.getString(R.string.biometric_prompt_cancel))
                    .setAllowedAuthenticators(BIOMETRIC_STRONG)
                    .build()
                prompt.authenticate(info, BiometricPrompt.CryptoObject(cipher))
                continuation.invokeOnCancellation { prompt.cancelAuthentication() }
            }
        }

    // Copia sin restricciones de la pública: el Keystore no impone nada al cifrar con ella.
    private fun publicKey(): PublicKey {
        val key = keyStore().getCertificate(ALIAS)?.publicKey ?: generateKeyPair()
        return KeyFactory.getInstance(key.algorithm).generatePublic(X509EncodedKeySpec(key.encoded))
    }

    private fun generateKeyPair(strongBox: Boolean = true): PublicKey = try {
        val spec = KeyGenParameterSpec.Builder(
            ALIAS,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setKeySize(2048)
            .setDigests(KeyProperties.DIGEST_SHA256)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_RSA_OAEP)
            .setUserAuthenticationRequired(true)
            .setUserAuthenticationParameters(0, KeyProperties.AUTH_BIOMETRIC_STRONG)
            .setInvalidatedByBiometricEnrollment(true)
            .setIsStrongBoxBacked(strongBox)
            .build()
        KeyPairGenerator.getInstance(KeyProperties.KEY_ALGORITHM_RSA, ANDROID_KEYSTORE)
            .apply { initialize(spec) }
            .generateKeyPair()
            .public
    } catch (e: StrongBoxUnavailableException) {
        generateKeyPair(strongBox = false)
    }

    private fun keyStore() = KeyStore.getInstance(ANDROID_KEYSTORE).apply { load(null) }

    private fun encode(bytes: ByteArray) = Base64.getEncoder().encodeToString(bytes)

    private fun decode(text: String) = Base64.getDecoder().decode(text)

    private companion object {
        const val ANDROID_KEYSTORE = "AndroidKeyStore"
        const val ALIAS = "token_vault_rsa"
        const val AES_MODE = "AES/GCM/NoPadding"
        const val RSA_MODE = "RSA/ECB/OAEPPadding"
        const val TAG_BITS = 128

        // El Keystore solo acepta SHA-1 en MGF1 (setMgf1Digests llega en API 34; minSdk es 31).
        val OAEP = OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT)

        val WRAPPED_KEY = stringPreferencesKey("wrapped_key")
        val IV = stringPreferencesKey("iv")
        val DATA = stringPreferencesKey("data")
    }
}
