package com.example.maingametime.presentation.sidemenu

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R

@Composable
fun SideMenuElement(
    imgRes: Int,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier.clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(painter = painterResource(imgRes), contentDescription = null)
        Spacer(Modifier.width(24.dp))
        Text(
            title,
            fontFamily = FontFamily(Font(R.font.poppins_reg)),
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}