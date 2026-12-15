package com.example.maingametime.presentation.landing

import com.example.maingametime.R

data class LandingCardModel(
    val title: String,
    val description: String,
    val imgRes: Int
)

val LandingCardContent = listOf<LandingCardModel>(
    LandingCardModel(
        title = "Schedule",
        description = "Easily schedule event/games\n" +
                "then find like minded players for battle. You up for it?",
        imgRes = R.drawable.landing1
    ),
    LandingCardModel(
        title = "Statistics",
        description = "All data from previous and \n" +
                "upcoming games can be found here ",
        imgRes = R.drawable.landing2
    ),
    LandingCardModel(
        title = "Discover  Combats",
        description = "Find out what’s new and compete among players with new challenges and earn cash with game points ",
        imgRes = R.drawable.landing3
    ),
    LandingCardModel(
        title = "Message Players",
        description = "Found the profile of a player\n" +
                "that interests you? Start a\n" +
                "conversation",
        imgRes = R.drawable.landing4
    )
)