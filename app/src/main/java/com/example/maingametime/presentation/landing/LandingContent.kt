package com.example.maingametime.presentation.landing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uikit.UiKitCard

@Composable
fun LandingContent(modifier: Modifier = Modifier, onCardClick: (LandingCardType) -> Unit) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 30.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(vertical = 10.dp)
    ) {
        items(LandingCardContent) { item ->
            UiKitCard(
                header = item.title,
                description = item.description,
                img = item.imgRes,
                onClick = {onCardClick(item.cardType)},
                imgModifier = Modifier.size(120.dp, 100.dp)
            )
        }
    }
}