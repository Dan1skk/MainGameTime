package com.example.maingametime.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitColor


@Composable
fun SuccessScreen(
    modifier: Modifier = Modifier,
    onCloseClick: () -> Unit,
    title: String,
    description: String = "",
    onButtonClick: () -> Unit,
    buttonText: String
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .clickable(onClick = {})
            .background(color = UiKitColor.redMain.copy(alpha = 0.5f))
            .statusBarsPadding()
            .padding(horizontal = 44.dp, vertical = 68.dp),
    ) {
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
            Image(
                painter = painterResource(R.drawable.close),
                contentDescription = null,
                modifier = Modifier.clickable(onClick = onCloseClick)
            )
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(58.dp))
            Image(
                painter = painterResource(R.drawable.successxml),
                contentDescription = null,
                Modifier.size(138.dp)
            )
            Spacer(Modifier.height(36.dp))
            Text(
                text = title,
                fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                fontSize = 22.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(20.dp))
            if (description.isNotBlank()) {
                Text(
                    text = description,
                    fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg)),
                    fontSize = 14.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            }
            Spacer(Modifier.height(32.dp))
            UiKitButton(
                onClick = onButtonClick,
                name = buttonText,
            )

        }
    }
}