package com.example.maingametime.presentation.landing

import com.example.maingametime.R

data class LandingCardModel(
    val title: String,
    val description: String,
    val imgRes: Int,
    val cardType: LandingCardType
)

enum class LandingCardType{
    SCHEDULE,
    STATISTICS,
    DISCOVER,
    CHAT
}

val LandingCardContent = listOf(
    LandingCardModel(
        title = "Schedule",
        description = "Easily schedule event/games then find like minded players for battle. You up for it?",
        imgRes = R.drawable.landing1,
        cardType = LandingCardType.SCHEDULE
    ),
    LandingCardModel(
        title = "Statistics",
        description = "All data from previous and upcoming games can be found here ",
        imgRes = R.drawable.landing2,
        cardType = LandingCardType.STATISTICS
    ),
    LandingCardModel(
        title = "Discover  Combats",
        description = "Find out what’s new and compete among players with new challenges and earn cash with game points ",
        imgRes = R.drawable.landing3,
        cardType = LandingCardType.DISCOVER
    ),
    LandingCardModel(
        title = "Message Players",
        description = "Found the profile of a player that interests you? Start a conversation",
        imgRes = R.drawable.landing4,
        cardType = LandingCardType.CHAT
    )
)