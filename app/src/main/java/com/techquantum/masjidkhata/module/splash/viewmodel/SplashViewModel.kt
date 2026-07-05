package com.techquantum.masjidkhata.module.splash.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techquantum.masjidkhata.data.db.dao.MosqueDao
import com.techquantum.masjidkhata.data.preferences.AppPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val mosqueDao: MosqueDao,
    private val appPreferences: AppPreferences
) : ViewModel() {

    private val _navigationEvent = MutableSharedFlow<SplashNavigationEvent>()
    val navigationEvent: SharedFlow<SplashNavigationEvent> = _navigationEvent.asSharedFlow()

    init {
        decideNextScreen()
    }

    private fun decideNextScreen() {
        viewModelScope.launch {
            val startTime = System.currentTimeMillis()
            
            val mosqueCount = mosqueDao.getMosqueCount()
            val pinEnabled = appPreferences.isPinEnabled().first()
            
            val elapsedTime = System.currentTimeMillis() - startTime
            val remainingDelay = 2000L - elapsedTime
            if (remainingDelay > 0) {
                delay(remainingDelay)
            }

            val event = when {
                mosqueCount == 0 -> SplashNavigationEvent.EmptyDashboard
                pinEnabled -> SplashNavigationEvent.PinEntry
                else -> SplashNavigationEvent.MasjidList
            }
            _navigationEvent.emit(event)
        }
    }
}

sealed class SplashNavigationEvent {
    object EmptyDashboard : SplashNavigationEvent()
    object PinEntry : SplashNavigationEvent()
    object MasjidList : SplashNavigationEvent()
}
