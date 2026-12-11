package com.miguelaguilar.financebalance.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.miguelaguilar.financebalance.di.retrofit.IdempotencyStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.runBlocking
import java.util.UUID
import javax.inject.Inject

private val Context.idempotencyDataStore by preferencesDataStore(name = "idempotency")

// runBlocking es válido: OkHttp llama a los interceptores fuera del hilo principal.
class DataStoreIdempotencyStore @Inject constructor(
    @ApplicationContext private val context: Context
) : IdempotencyStore {

    override fun getOrCreate(signature: String): String = runBlocking {
        val key = stringPreferencesKey(signature)
        context.idempotencyDataStore.edit { prefs ->
            if (key !in prefs) prefs[key] = UUID.randomUUID().toString()
        }[key]!!
    }

    override fun remove(signature: String) {
        runBlocking {
            context.idempotencyDataStore.edit { it.remove(stringPreferencesKey(signature)) }
        }
    }
}
