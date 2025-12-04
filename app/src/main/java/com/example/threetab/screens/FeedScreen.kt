package com.example.threetab.screens

import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen() {

    // STEP 1: Create random posts
    val posts = remember { generateRandomPosts(15) }

    // STEP 2: Screen layout using Scaffold (Top Bar)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Feed") }
            )
        }
    ) { paddingValues ->

        // STEP 3: Scrollable List of Posts
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(12.dp)
        ) {

            // Display each item in list
            items(posts) { post ->
                PostItem(post)
            }
        }
    }
}

@Composable
fun PostItem(text: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(16.dp)
        )
    }
}

fun generateRandomPosts(count: Int): List<String> {
    val sampleTexts = listOf(
        "Learning Kotlin is fun!",
        "Jetpack Compose is awesome!",
        "Working on my first Android app.",
        "Hello from the Feed Tab!",
        "This is a random post.",
        "Compose makes UI building easy.",
        "Today is a great day to code!",
        "Tabs + Feed Screen working together!",
        "Android development is amazing.",
        "Keep learning every day!"
    )

    return List(count) { sampleTexts.random() }
}
