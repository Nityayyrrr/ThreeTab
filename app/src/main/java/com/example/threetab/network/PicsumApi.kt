package com.example.threetab.network

import retrofit2.http.GET
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Data class representing each image from Picsum API
data class PicsumItem(
    val id: String,
    val author: String,
    val download_url: String
)

// Retrofit API interface for Picsum
interface PicsumApi {

    // Endpoint to get a list of images (first 10 images)
    @GET("v2/list?page=1&limit=10")
    suspend fun getImages(): List<PicsumItem>

    companion object {
        private const val BASE_URL = "https://picsum.photos/"

        // Function to create a Retrofit instance for this API
        fun create(): PicsumApi {
            return Retrofit.Builder()
                .baseUrl(BASE_URL) // Root URL
                .addConverterFactory(GsonConverterFactory.create()) // Converts JSON to Kotlin objects
                .build()
                .create(PicsumApi::class.java) // Generate implementation
        }
    }

}
