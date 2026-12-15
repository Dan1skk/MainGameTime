package com.example.maingametime.presentation.onboard

import com.example.maingametime.R

data class OnBoardingPage(
    val title: String,
    val description: String,
    val imgRes: Int
)

val OnBoardingPages = listOf(
    OnBoardingPage(
        title = "Get Paid! Playing Video Game",
        description = "Earn points and real cash when you win a battle with no delay in cashing out",
        imgRes = R.drawable.onboardimg1
    ),
    OnBoardingPage(
        title = "Schedule Games With Friends ",
        description = "Easily create an upcoming event and get ready for battle. Yeah! real combat fella.",
        imgRes = R.drawable.onboardimg2
    ),
    OnBoardingPage(
        title = "Text, Audio and Video Chat",
        description = "Intuitive real life experience on mobile. Chat with fellow gamers before and after combat for free!",
        imgRes = R.drawable.onboardimg3
    )
)
