package com.example.maingametime.presentation.schedule

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.maingametime.presentation.common.CustomAlertDialog
import com.example.maingametime.presentation.common.CustomIndicator
import com.example.maingametime.presentation.common.SuccessScreen
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitCheckBox
import com.example.uikit.UiKitColor
import com.example.uikit.UiKitInputField
import com.example.uikit.UiKitSelect
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun ScheduleScreen(
    vm: ScheduleVM = koinViewModel(),
    onCloseClick: () -> Unit,
    onStatisticsClick: () -> Unit,
    backClick: () -> Unit
) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current


    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .then(if (state.isGameCreated) Modifier.blur(16.dp) else Modifier)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(start = 30.dp)
                ) {
                    Spacer(Modifier.height(16.dp))
                    Image(
                        painter = painterResource(R.drawable.back_icon),
                        contentDescription = null,
                        modifier = Modifier.clickable(onClick = backClick)
                    )
                    Spacer(Modifier.height(36.dp))
                }
            }
            item {
                Text(
                    "Schedule Game",
                    fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                    fontSize = 22.sp,
                    color = UiKitColor.redMain,
                    modifier = Modifier.padding(horizontal = 30.dp)
                )
                Spacer(Modifier.height(26.dp))
            }
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    UiKitInputField(
                        value = state.gameName,
                        onValueChange = vm::gameNameUpdate,
                        placeholder = "Game Name"
                    )
                    ScheduleCategorySelect(
                        selectedCategory = state.categoryGame,
                        onCategorySelected = vm::gameCategoryUpdate
                    )
                    UiKitInputField(
                        value = state.winningPrice,
                        onValueChange = vm::winPriceUpdate,
                        placeholder = "Winning Price"
                    )
                }
            }
            item {
                Spacer(Modifier.height(46.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    UiKitSelect(
                        topText = "FROM",
                        mainText = state.dateFrom.ifBlank { "Select Date" },
                        onClick = {
                            Log.d("SCHEDULE", "Button is pushed!")
                            DatePickerDialog(
                                context,
                                { _, y, m, d -> vm.dateFromUpdate("$d.${m + 1}.$y") },
                                2026,
                                11,
                                16
                            ).apply {
                                datePicker.minDate = System.currentTimeMillis()
                            }.show()
                        }
                    )
                    UiKitSelect(
                        topText = "",
                        mainText = state.timeFrom.ifBlank { "Select Time" },
                        onClick = {
                            TimePickerDialog(
                                context,
                                { _, h, m -> vm.timeFromUpdate("$h:$m") },
                                12,
                                30,
                                true
                            ).show()
                        }
                    )
                }
            }
            item {
                Spacer(Modifier.height(18.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    UiKitSelect(
                        topText = "TO",
                        mainText = state.dateTo.ifBlank { "Select Date" },
                        onClick = {
                            DatePickerDialog(
                                context,
                                { _, y, m, d -> vm.dateToUpdate("$d.${m + 1}.$y") },
                                2026,
                                11,
                                16,
                            ).apply { datePicker.minDate = System.currentTimeMillis() }.show()
                        }
                    )
                    UiKitSelect(
                        topText = "",
                        mainText = state.timeTo.ifBlank { "Select Time" },
                        onClick = {
                            TimePickerDialog(
                                context,
                                { _, h, m -> vm.timeToUpdate("$h:$m") },
                                12,
                                30,
                                true
                            ).show()
                        }
                    )
                }
            }
            item {
                Spacer(Modifier.height(82.dp))
                UiKitInputField(
                    value = state.description,
                    onValueChange = vm::descriptionUpdate,
                    placeholder = "Description",
                    modifier = Modifier.padding(horizontal = 30.dp)
                )
            }
            item {
                Spacer(Modifier.height(54.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 21.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "REMINDERS",
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg)),
                        fontSize = 12.sp,
                        color = UiKitColor.redMain
                    )
                    UiKitCheckBox(
                        checked = state.isNotifyEnabled,
                        onCheckedChange = { vm.notifySwitch() },
                    )
                }
            }
            item {
                Spacer(Modifier.height(42.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 21.dp),
                    contentAlignment = Alignment.Center
                ) {
                    UiKitButton(
                        onClick = vm::onPublish,
                        name = "Publish"
                    )
                }
            }
        }
        if (state.isLoading) CustomIndicator()
        if (state.errorMsg.isNotBlank()) {
            CustomAlertDialog(
                onDismissReq = vm::errorMsgCleaner,
                textMsg = state.errorMsg
            )
        }
        if (state.isGameCreated) {
            SuccessScreen(
                onCloseClick = onCloseClick,
                title = "Published Successful",
                description = "Wanna change/edit your scheduled game before it begins?",
                onButtonClick = onStatisticsClick,
                buttonText = "Statistics"
            )
        }
    }
}