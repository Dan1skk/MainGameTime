package com.example.maingametime.presentation.onboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitColor
import com.example.uikit.UiKitPagination

@Composable
fun OnBoardContent(
    page: OnBoardingPage,
    isLastPage: Boolean,
    onNext: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(120.dp))

        Image(
            painter = painterResource(page.imgRes),
            contentDescription = null,
            modifier = Modifier.size(width = 300.dp, height = 200.dp)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 76.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(36.dp))
            Text(
                page.title,
                fontSize = 24.sp,
                color = UiKitColor.redMain,
                fontWeight = FontWeight(700),
                fontFamily = FontFamily(
                    Font(com.example.uikit.R.font.poppins_bold)
                ),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(36.dp))
            Text(
                page.description,
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg)),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(64.dp))
            if (isLastPage) {
                UiKitButton(
                    onClick = onNext,
                    name = "Let’s Combat!"
                )
            } else {
                TextButton(onClick = onNext) {
                    Text(
                        "Skip",
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                        color = UiKitColor.redMain
                    )
                }

            }
            Spacer(Modifier.height(38.dp))

        }
    }
}