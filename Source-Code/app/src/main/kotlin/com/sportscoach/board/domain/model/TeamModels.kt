package com.sportscoach.board.domain.model

data class Team(
    val id: String,
    val name: String,
    val sport: String,
    val category: String,
    val ageGroup: String,
    val season: String,
    val description: String = "",
    val isArchived: Boolean = false
)
