package com.miguelaguilar.financebalance

import android.os.Bundle
import android.os.SystemClock
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import com.miguelaguilar.financebalance.core.navigation.NavigationWrapper
import com.miguelaguilar.financebalance.data.security.TokenVault
import com.miguelaguilar.financebalance.ui.theme.FinanceBalanceTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : FragmentActivity() {

    @Inject
    lateinit var tokenVault: TokenVault

    private var lastInteraction = SystemClock.elapsedRealtime()

    // Al cambiar, key() rehace la navegación desde su inicio (Splash), que vuelve a pedir la huella.
    private var lockCount by mutableIntStateOf(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // El sistema cerró la app con una sesión abierta: al volver no hay token en memoria.
        if (savedInstanceState?.getBoolean(HAD_SESSION) == true && tokenVault.accessToken() == null) lockCount++
        enableEdgeToEdge()
        setContent {
            FinanceBalanceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    key(lockCount) {
                        NavigationWrapper(modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }

    override fun onUserInteraction() {
        super.onUserInteraction()
        lastInteraction = SystemClock.elapsedRealtime()
    }

    override fun onStart() {
        super.onStart()
        val idle = SystemClock.elapsedRealtime() - lastInteraction
        if (tokenVault.accessToken() != null && idle >= INACTIVITY_LIMIT_MS) {
            tokenVault.lock()
            lockCount++
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(HAD_SESSION, tokenVault.accessToken() != null)
    }

    private companion object {
        const val INACTIVITY_LIMIT_MS = 10 * 60 * 1000L
        const val HAD_SESSION = "had_session"
    }
}
