package com.example.coil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import coil.compose.AsyncImage
import com.example.coil.ui.theme.CoilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val imageUrl = "https://cdn.pixabay.com/photo/2025/12/08/11/05/pinecone-10001896_1280.jpg"

        enableEdgeToEdge()
        setContent {
            CoilTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(3649f/5780f)
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}
