package com.example.maingametime.presentation.discovercombats.topbar

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.maingametime.presentation.common.PoppinsReg
import com.example.uikit.UiKitColor


@Composable
fun DiscoverSearch(
    modifier: Modifier = Modifier,
    textFieldValue: String,
    textFieldChange: (String) -> Unit
) {
    TextField(
        value = textFieldValue,
        onValueChange = textFieldChange,
        modifier = modifier.fillMaxWidth(),
        shape = CircleShape,
        placeholder = {
            Text(
                text = "Search Combat",
                fontSize = 12.sp,
                fontFamily = PoppinsReg.fontFamily,
                color = Color(0xFFC9C9C9)
            )
        },
        leadingIcon = {
            Icon(
                painter = painterResource(R.drawable.search_icon), contentDescription = null,
                tint = UiKitColor.redMain
            )
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            cursorColor = UiKitColor.redMain
        )
    )
}