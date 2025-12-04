package com.example.threetab.network

import retrofit2.http.GET

// Data model for the response
data class ImageItem(
    val id: String,
    val author: String,
    val download_url: String
)

// API interface

