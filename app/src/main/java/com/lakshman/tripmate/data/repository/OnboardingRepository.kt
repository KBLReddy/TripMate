package com.lakshman.tripmate.data.repository

import com.lakshman.tripmate.data.local.OnboardingPrefs
import javax.inject.Inject

class OnboardingRepository @Inject constructor(
    private val onboardingPrefs: OnboardingPrefs
)  {
     fun setOnBoardingCompleted(completed: Boolean) {
        onboardingPrefs.saveOnBoardingState(completed)
    }

     fun isOnBoardingCompleted(): Boolean {
        return onboardingPrefs.getOnBoardingState()
    }
}