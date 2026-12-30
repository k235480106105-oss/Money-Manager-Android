package com.moneymanager.app.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_settings")

data class UserPreferences(
    val userName: String = "Người dùng",
    val userEmail: String = "Chưa cập nhật email",
    val monthlyBudget: Long = 10_000_000L,
    val isDarkMode: Boolean = false,
    val sampleInitialized: Boolean = false
)

class UserPreferencesRepository(private val context: Context) {
    private object Keys {
        val USER_NAME = stringPreferencesKey("user_name")
        val USER_EMAIL = stringPreferencesKey("user_email")
        val MONTHLY_BUDGET = longPreferencesKey("monthly_budget")
        val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
        val SAMPLE_INITIALIZED = booleanPreferencesKey("sample_initialized")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            userName = prefs[Keys.USER_NAME] ?: "Người dùng",
            userEmail = prefs[Keys.USER_EMAIL] ?: "Chưa cập nhật email",
            monthlyBudget = prefs[Keys.MONTHLY_BUDGET] ?: 10_000_000L,
            isDarkMode = prefs[Keys.IS_DARK_MODE] ?: false,
            sampleInitialized = prefs[Keys.SAMPLE_INITIALIZED] ?: false
        )
    }

    suspend fun updateProfile(name: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = name.trim().ifEmpty { "Người dùng" }
            prefs[Keys.USER_EMAIL] = email.trim().ifEmpty { "Chưa cập nhật email" }
        }
    }

    suspend fun updateMonthlyBudget(budget: Long) {
        context.dataStore.edit { prefs ->
            prefs[Keys.MONTHLY_BUDGET] = budget
        }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.IS_DARK_MODE] = enabled
        }
    }

    suspend fun markSampleInitialized() {
        context.dataStore.edit { prefs ->
            prefs[Keys.SAMPLE_INITIALIZED] = true
        }
    }

    suspend fun resetBudgetAndPreferences() {
        context.dataStore.edit { prefs ->
            prefs[Keys.MONTHLY_BUDGET] = 0L
            prefs[Keys.SAMPLE_INITIALIZED] = true
        }
    }
}
