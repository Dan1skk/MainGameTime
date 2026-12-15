package com.example.maingametime.presentation.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun CustomAlertDialog(onDismissReq: () -> Unit, textMsg: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = {}),
        contentAlignment = Alignment.Center
    ) {
        AlertDialog(
            onDismissRequest = { onDismissReq() },
            title = { Text("Attention") },
            text = { Text(textMsg) },
            confirmButton = { TextButton(onClick = onDismissReq) { Text("OK") } }
        )
    }
}