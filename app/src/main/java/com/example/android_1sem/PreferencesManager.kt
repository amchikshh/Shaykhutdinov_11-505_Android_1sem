package com.example.android_1sem

import android.content.Context
import androidx.core.content.edit

object Config {
    const val PREFERENCES_NAME = "app_preferences"
    const val IS_ONBOARDING_COMPLETED = "onboarding_completed"
    const val SORT_TYPE = "sort_type"
    val DEFAULT_SORT_TYPE = "alphabetical"
}

class PreferencesManager(context: Context) {
    private val preferences = context.getSharedPreferences(
        Config.PREFERENCES_NAME,
        Context.MODE_PRIVATE
    )

    fun isOnboardingCompleted(): Boolean {
        return preferences.getBoolean(Config.IS_ONBOARDING_COMPLETED, false)
    }

    fun completeOnboarding() {
        preferences.edit {
            putBoolean(Config.IS_ONBOARDING_COMPLETED, true)
        }
    }

    fun getSortType(): String {
        return preferences.getString(Config.SORT_TYPE, Config.DEFAULT_SORT_TYPE) ?: Config.DEFAULT_SORT_TYPE
    }

    fun saveSortType(sortType: String) {
        preferences.edit {
            putString(Config.SORT_TYPE, sortType)
        }
    }
}