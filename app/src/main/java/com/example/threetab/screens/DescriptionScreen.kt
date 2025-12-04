package com.example.threetab.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.threetab.R

@Composable
fun DescriptionScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // ------- LOGO --------
        Image(
            painter = painterResource(id = R.drawable.gdgc_logo),
            contentDescription = "GDGC Logo",
            modifier = Modifier
                .size(200.dp)
                .padding(bottom = 16.dp)
        )

        // ------- TITLE --------
        Text(
            text = "About GDGC",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ------- DESCRIPTION TEXT --------
        Text(
            text = """
                GDG (Google Developer Groups) are community groups for developers 
                who are interested in Google technologies. GDGs provide a place 
                to learn, share knowledge, build projects, and grow as a developer.
                
                This app demonstrates a simple 3-tab UI including feed, description, 
                and profile features using Kotlin Jetpack Compose.
            """.trimIndent(),
            fontSize = 16.sp,
            lineHeight = 22.sp
        )
    }
}
