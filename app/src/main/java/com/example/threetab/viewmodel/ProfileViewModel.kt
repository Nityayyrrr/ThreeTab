package com.example.threetab.viewmodel

import androidx.lifecycle.ViewModel

// UI state for Profile Screen
data class ProfileUiState(
    val username: String = "",
    val bio: String = ""
)

// ViewModel for Profile Screen
class ProfileViewModel : ViewModel() {

    // You can later add LiveData or MutableStateFlow here
    // Example:
    // var uiState = MutableStateFlow(ProfileUiState())
}
