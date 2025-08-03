package com.lakshman.tripmate.data.local

import android.content.Context
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class OnboardingPrefs @Inject constructor(@ApplicationContext context: Context) {
    private val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)

    fun saveOnBoardingState(value: Boolean) {
        prefs.edit { putBoolean("onBoardState", value) }
    }

    fun getOnBoardingState(): Boolean {
        return prefs.getBoolean("onBoardState", false)
    }
}