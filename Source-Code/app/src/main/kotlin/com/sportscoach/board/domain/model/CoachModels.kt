package com.sportscoach.board.domain.model

enum class PlayerPosition(val label: String) {
    GK("Goalkeeper"),
    DEF("Defender"),
    MID("Midfielder"),
    FWD("Forward")
}

data class Player(
    val id: String,
    val name: String,
    val number: Int,
    val position: PlayerPosition,
    val fitnessScore: Int,
    val isAvailable: Boolean = true,
    val notes: String = ""
)

enum class DrillIntensity(val label: String) {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High")
}

data class Drill(
    val id: String,
    val title: String,
    val focus: String,
    val durationMinutes: Int,
    val intensity: DrillIntensity,
    val isCompleted: Boolean = false
)

data class BoardToken(
    val id: String,
    val label: String,
    val xFraction: Float,
    val yFraction: Float,
    val isHomeTeam: Boolean = true
)

enum class FormationPreset(val label: String) {
    F_4_3_3("4-3-3"),
    F_4_4_2("4-4-2"),
    F_3_5_2("3-5-2")
}
