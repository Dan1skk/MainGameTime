package com.example.maingametime.presentation.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun CustomIndicator() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = {})
            .background(color = Color.Transparent.copy(alpha = 0.5f)),
        contentAlignment = Alignment.Center
    ) {
        CircularWavyProgressIndicator()
    }
}