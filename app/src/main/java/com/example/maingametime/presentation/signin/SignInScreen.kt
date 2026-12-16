package com.example.maingametime.presentation.signin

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maingametime.R
import com.example.maingametime.presentation.common.CustomAlertDialog
import com.example.maingametime.presentation.common.CustomIndicator
import com.example.uikit.UiKitButton
import com.example.uikit.UiKitColor
import com.example.uikit.UiKitInputField
import org.koin.androidx.compose.koinViewModel

@Composable
fun SignInScreen(
    vm: SignInVM = koinViewModel(),
    onSignUpTravel: () -> Unit,
    onNextTravel: () -> Unit
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(state.signInComplete) {
        if (state.signInComplete) onNextTravel()
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            item {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopStart) {
                    Image(
                        painter = painterResource(R.drawable.signinimg),
                        contentDescription = null,
                        Modifier.size(323.dp, 205.dp)
                    )
                }
                Spacer(Modifier.height(40.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 52.dp)
                ) {
                    Text(
                        "Welcome Back!",
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                        color = UiKitColor.redMain
                    )
//                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Hi, Kindly login to continue battle",
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg)),
                        fontSize = 12.sp
                    )
                    Spacer(Modifier.height(34.dp))
                    UiKitInputField(
                        value = state.emailInput,
                        onValueChange = { vm.EmailUpdate(it) },
                        placeholder = "Email"
                    )
                    UiKitInputField(
                        value = state.passInput,
                        onValueChange = { vm.PassUpdate(it) },
                        placeholder = "Password",
                        trailIco = true
                    )
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                        Text(
                            "Forgot Password?",
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg))
                        )
                    }
                    Spacer(Modifier.height(24.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        UiKitButton(
                            onClick = { vm.OnSignIn() },
                            name = "Let’s Combat!",
                        )
                        Spacer(Modifier.height(34.dp))
                        Text(
                            "Connect With:",
                            fontSize = 12.sp,
                            fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                            color = UiKitColor.redMain
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(15.dp)
                        ) {
                            Image(
                                painter = painterResource(R.drawable.google),
                                contentDescription = null,
                                modifier = Modifier.size(34.dp)
                            )
                            Image(
                                painter = painterResource(R.drawable.facebook),
                                contentDescription = null,
                                modifier = Modifier.size(34.dp)
                            )

                        }
                        Spacer(Modifier.height(24.dp))
                        Text(
                            "Don’t have an account?",
                            fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg)),
                            fontSize = 12.sp
                        )
                        Text(
                            "Create Account",
                            color = UiKitColor.redMain,
                            fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                            fontSize = 12.sp,
                            modifier = Modifier.clickable(onClick = onSignUpTravel)
                        )
                    }
                }
            }
        }
        if (state.errorMsg.isNotBlank()) CustomAlertDialog(
            onDismissReq = { vm.ErrorMsgCleaner() },
            textMsg = state.errorMsg
        )

        if (state.isLoading) CustomIndicator()
    }
}