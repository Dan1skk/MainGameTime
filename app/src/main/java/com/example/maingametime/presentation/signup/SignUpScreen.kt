package com.example.maingametime.presentation.signup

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
fun SignUpScreen(
    vm: SignUpVM = koinViewModel(),
    onSignInTravel: () -> Unit,
    onNextTravel: () -> Unit
) {
    val state = vm.state.collectAsState()

    LaunchedEffect(state.value.signUpComplete) {
        if (state.value.signUpComplete) {
            onNextTravel()
        }
    }

    Scaffold(modifier = Modifier.fillMaxSize().imePadding()) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 27.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.signupimg),
                        contentDescription = null,
                        modifier = Modifier.size(322.dp, 348.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 52.dp)
                ) {
//                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Create Account",
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                        color = UiKitColor.redMain
                    )
//                    Spacer(Modifier.height(12.dp))
                    Text(
                        "Hi, kindly fill in the form to proceed combat",
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg)),
                        fontSize = 12.sp
                    )
//                    Spacer(Modifier.height(24.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp)
                    ) {
                        UiKitInputField(
                            value = state.value.fullName,
                            onValueChange = { vm.FullNameUpdate(it) },
                            placeholder = "Full Name",
                        )
                        UiKitInputField(
                            value = state.value.userName,
                            onValueChange = { vm.UserNameUpdate(it) },
                            placeholder = "User Name",
                        )
                        UiKitInputField(
                            value = state.value.phoneNumber,
                            onValueChange = { vm.PhoneNumberUpdate(it) },
                            placeholder = "Your Phone"
                        )
                        UiKitInputField(
                            value = state.value.emailInput,
                            onValueChange = { vm.EmailUpdate(it) },
                            "Email"
                        )
                        UiKitInputField(
                            value = state.value.passInput,
                            onValueChange = { vm.PasswordUpdate(it) },
                            placeholder = "Password",
                            trailIco = true
                        )
                        UiKitInputField(
                            value = state.value.passConfirm,
                            onValueChange = { vm.PassConfirmUpdate(it) },
                            placeholder = "Confirm Password",
                            trailIco = true
                        )
                    }
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(44.dp))
                    UiKitButton(
                        onClick = { vm.OnSignUp() },
                        name = "Create Account"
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
                        "Already have an account?",
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_reg)),
                        fontSize = 12.sp
                    )
                    Text(
                        "Login",
                        color = UiKitColor.redMain,
                        fontFamily = FontFamily(Font(com.example.uikit.R.font.poppins_bold)),
                        fontSize = 12.sp,
                        modifier = Modifier.clickable(onClick = onSignInTravel)
                    )
                }
            }
        }
        if (state.value.errorMsg.isNotBlank()) CustomAlertDialog(
            onDismissReq = { vm.ErrorMsgCleaner() },
            textMsg = state.value.errorMsg
        )
        if (state.value.isLoading) CustomIndicator()
    }
}