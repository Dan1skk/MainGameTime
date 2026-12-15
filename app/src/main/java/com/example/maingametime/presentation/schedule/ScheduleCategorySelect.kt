package com.example.maingametime.presentation.schedule

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.uikit.UiKitColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScheduleCategorySelect(
    selectedCategory: String,
    options: List<String> = listOf("circle", "image"),
    onCategorySelected: (String) -> Unit
) {
    var sheetState by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = { sheetState = true })
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(16.dp))
            Text(
                text = selectedCategory.ifBlank { "Category" },
                fontSize = 12.sp,
                fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg))
            )
            Spacer(Modifier.weight(1f))
            Icon(
                painter = painterResource(R.drawable.dropdown),
                contentDescription = null,
                tint = UiKitColor.redMain
            )

        }
        Spacer(Modifier.height(8.dp))
        HorizontalDivider(thickness = 2.dp, color = UiKitColor.redMain)
    }

    if (sheetState) {
        ModalBottomSheet(onDismissRequest = { sheetState = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Choose game category", fontSize = 16.sp)
                Spacer(Modifier.height(24.dp))
                options.forEach { option ->
                    Text(
                        text = option,
                        fontSize = 12.sp,
                        modifier = Modifier.clickable {
                            onCategorySelected(option)
                            sheetState = false
                        }
                            .padding(vertical = 14.dp)
                    )
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}