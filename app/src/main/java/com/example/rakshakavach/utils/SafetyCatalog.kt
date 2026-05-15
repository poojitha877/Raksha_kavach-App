package com.example.rakshakavach.utils

import com.example.rakshakavach.data.model.QuizQuestion
import com.example.rakshakavach.data.model.RiskLevel
import com.example.rakshakavach.data.model.SafetyTask

object SafetyCatalog {
    const val GUEST_USER_ID = 0L
    const val GUEST_NAME = "Guest Worker"

    val tasks = listOf(
        SafetyTask(
            name = "Welding",
            ppeItems = listOf("Helmet", "Welding goggles", "Gloves", "Safety boots", "Face shield"),
            injuryWarning = "Missing welding PPE can cause burns, eye injury, and face impact wounds.",
            accent = 0xFFFFC107
        ),
        SafetyTask(
            name = "Height Work",
            ppeItems = listOf("Helmet", "Safety harness", "Non-slip boots", "Gloves"),
            injuryWarning = "Missing height PPE can lead to falls, head trauma, and grip injuries.",
            accent = 0xFF03A9F4
        ),
        SafetyTask(
            name = "Digging Trench",
            ppeItems = listOf("Helmet", "Gloves", "Safety boots", "Reflective vest"),
            injuryWarning = "Missing trench PPE raises the risk of crush injuries, cuts, and foot trauma.",
            accent = 0xFF8BC34A
        ),
        SafetyTask(
            name = "Machine Operation",
            ppeItems = listOf("Helmet", "Ear protection", "Gloves", "Safety boots", "Goggles"),
            injuryWarning = "Missing machine PPE can cause hearing loss, eye injury, and pinch wounds.",
            accent = 0xFF9C27B0
        ),
        SafetyTask(
            name = "Electrical Work",
            ppeItems = listOf("Insulated gloves", "Safety boots", "Helmet", "Face shield"),
            injuryWarning = "Missing electrical PPE can lead to electric shock, burns, and arc flash injury.",
            accent = 0xFFFF5722
        ),
        SafetyTask(
            name = "Chemical Handling",
            ppeItems = listOf("Mask", "Gloves", "Goggles", "Safety boots", "Apron"),
            injuryWarning = "Missing chemical PPE can cause inhalation injury, burns, and eye damage.",
            accent = 0xFF00BCD4
        ),
        SafetyTask(
            name = "Road Construction",
            ppeItems = listOf("Helmet", "Reflective vest", "Safety boots", "Gloves", "Mask"),
            injuryWarning = "Missing road PPE increases vehicle strike, dust exposure, and foot injury risk.",
            accent = 0xFFFF9800
        )
    )

    val incidentTypes = listOf(
        "Slip or trip",
        "Falling object",
        "Tool malfunction",
        "PPE missing",
        "Chemical spill",
        "Electrical hazard",
        "Vehicle movement"
    )

    val severities = listOf("Low", "Medium", "High")

    val quizQuestions = listOf(
        QuizQuestion(
            question = "What should be worn during welding?",
            options = listOf("Sunglasses", "Welding goggles", "Cotton cap", "No protection"),
            correctAnswer = "Welding goggles"
        ),
        QuizQuestion(
            question = "What PPE helps prevent falls during height work?",
            options = listOf("Safety harness", "Apron", "Ear plugs", "Dust mask"),
            correctAnswer = "Safety harness"
        ),
        QuizQuestion(
            question = "Why is a reflective vest important on road sites?",
            options = listOf("It keeps you warm", "It improves visibility", "It replaces a helmet", "It stores tools"),
            correctAnswer = "It improves visibility"
        ),
        QuizQuestion(
            question = "Which PPE protects hearing near heavy machines?",
            options = listOf("Face shield", "Ear protection", "Safety harness", "Apron"),
            correctAnswer = "Ear protection"
        ),
        QuizQuestion(
            question = "What should workers do before starting electrical work?",
            options = listOf("Wear insulated gloves", "Remove boots", "Wet the floor", "Skip inspection"),
            correctAnswer = "Wear insulated gloves"
        ),
        QuizQuestion(
            question = "Which item protects eyes while handling chemicals?",
            options = listOf("Goggles", "Cotton scarf", "Non-slip boots", "Reflective vest"),
            correctAnswer = "Goggles"
        ),
        QuizQuestion(
            question = "When should near-miss incidents be logged?",
            options = listOf("Only after injury", "At the end of the month", "As soon as possible", "Never"),
            correctAnswer = "As soon as possible"
        ),
        QuizQuestion(
            question = "Which PPE is commonly required for trench digging?",
            options = listOf("Helmet", "Sandals", "Sunglasses only", "No gloves"),
            correctAnswer = "Helmet"
        ),
        QuizQuestion(
            question = "What does a high risk result mean?",
            options = listOf("Start immediately", "Stop and fix missing PPE", "Ignore it", "Work faster"),
            correctAnswer = "Stop and fix missing PPE"
        ),
        QuizQuestion(
            question = "What is the best habit before daily work begins?",
            options = listOf("Complete a PPE safety check", "Skip briefing", "Share passwords", "Avoid reporting hazards"),
            correctAnswer = "Complete a PPE safety check"
        )
    )

    fun taskByName(taskName: String): SafetyTask {
        return tasks.firstOrNull { it.name == taskName } ?: tasks.first()
    }

    fun riskForPercentage(percentage: Int): RiskLevel {
        return when (percentage) {
            in 0..40 -> RiskLevel.High
            in 41..75 -> RiskLevel.Medium
            else -> RiskLevel.Low
        }
    }
}
