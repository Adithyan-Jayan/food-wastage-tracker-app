package com.example.foodwastagetracker5.data


import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// ✅ Define DataStore as an extension property OUTSIDE the class
private val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserPreferences(private val context: Context) {

    companion object {
        private val USERNAME_KEY = stringPreferencesKey("username")
        private val PASSWORD_KEY = stringPreferencesKey("password")
    }

    // ✅ Save credentials
    suspend fun saveCredentials(username: String, password: String) {
        context.dataStore.edit { prefs ->
            prefs[USERNAME_KEY] = username
            prefs[PASSWORD_KEY] = password
        }
    }

    // ✅ Read username
    val getUsername: Flow<String?> = context.dataStore.data
        .map { prefs -> prefs[USERNAME_KEY] }

    // ✅ Read password
    val getPassword: Flow<String?> = context.dataStore.data
        .map { prefs -> prefs[PASSWORD_KEY] }
}
