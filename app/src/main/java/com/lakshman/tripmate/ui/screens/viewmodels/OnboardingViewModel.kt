package com.lakshman.tripmate.ui.screens.viewmodels

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lakshman.tripmate.data.repository.OnboardingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


data class OnboardingUiState(
    val showOnboarding: Boolean = true,
    val hasLocationPermission: Boolean = false,
    val showLocationRationale: Boolean = false,
    val isLoading: Boolean = false,
    val isOnboardingComplete: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val repository: OnboardingRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    private val requiredPermissions = arrayOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    )

    fun checkLocationPermission(context: Context) {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)

                val hasPermission = requiredPermissions.any { permission ->
                    ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
                }

                _uiState.value = _uiState.value.copy(
                    hasLocationPermission = hasPermission,
                    isLoading = false
                )
            } catch (e: Exception) {
                Log.e("OnboardingViewModel","error on checkLocationPermission: $e")
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to check location permission"
                )
            }
        }
    }

    fun onSkipOnboarding() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(showOnboarding = false)
            completeOnboarding()
        }
    }

    fun onGetStarted() {
        _uiState.value = _uiState.value.copy(showOnboarding = false)
    }

    fun onLocationPermissionResult(granted: Boolean) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                hasLocationPermission = granted,
                isOnboardingComplete = granted
            )
        }
    }

    fun completeOnboarding() {
        viewModelScope.launch {
            try {
                repository.setOnBoardingCompleted(true)
                _uiState.value = _uiState.value.copy(isOnboardingComplete = true)
            } catch (e: Exception) {
                Log.e("OnboardingViewModel","error on completeOnboarding: $e")
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to complete onboarding"
                )
            }
        }
    }

    fun shouldShowOnboarding(): Boolean = !repository.isOnBoardingCompleted()

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}