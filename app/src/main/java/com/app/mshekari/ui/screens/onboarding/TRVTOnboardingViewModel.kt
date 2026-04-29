package com.app.mshekari.ui.screens.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.mshekari.data.local.DataStoreManager
import kotlinx.coroutines.launch

class TRVTOnboardingViewModel(private val dataStoreManager: DataStoreManager) : ViewModel() {

    fun completeOnboarding() {
        viewModelScope.launch { dataStoreManager.setOnboardingCompleted(true) }
    }
}
