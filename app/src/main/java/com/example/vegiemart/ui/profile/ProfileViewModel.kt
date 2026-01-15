package com.example.vegiemart.ui.profile

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.vegiemart.VegieMartApplication
import com.example.vegiemart.data.local.SharedPrefsManager
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = SharedPrefsManager(application)
    private val repository = (application as VegieMartApplication).cartRepository

    private val _userName = MutableLiveData<String>()
    val userName: LiveData<String> = _userName

    private val _userEmail = MutableLiveData<String>()
    val userEmail: LiveData<String> = _userEmail

    private val _isDarkMode = MutableLiveData<Boolean>()
    val isDarkMode: LiveData<Boolean> = _isDarkMode

    init {
        loadUserProfile()
        _isDarkMode.value = prefs.isDarkMode()
    }

    private fun loadUserProfile() {
        _userName.value = prefs.getUserName() ?: "Guest"
        _userEmail.value = prefs.getUserEmail() ?: "guest@vegiemart.com"
    }

    fun toggleTheme(isDark: Boolean) {
        prefs.saveTheme(isDark)
        _isDarkMode.value = isDark
        
        val mode = if (isDark) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        AppCompatDelegate.setDefaultNightMode(mode)
    }

    fun logout() {
        viewModelScope.launch {
            repository.clearCart() // Clear cart on logout
            prefs.logout()
        }
    }
}
