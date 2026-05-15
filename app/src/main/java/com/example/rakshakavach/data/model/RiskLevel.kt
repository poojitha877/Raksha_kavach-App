package com.example.rakshakavach.data.model

import androidx.compose.ui.graphics.Color
import com.example.rakshakavach.ui.theme.RiskGreen
import com.example.rakshakavach.ui.theme.RiskOrange
import com.example.rakshakavach.ui.theme.RiskRed

enum class RiskLevel(
    val label: String,
    val shortGuidance: String,
    val color: Color
) {
    High("High Risk", "Stop work and complete critical PPE.", RiskRed),
    Medium("Medium Risk", "Improve PPE coverage before starting.", RiskOrange),
    Low("Low Risk", "Good to begin with continued awareness.", RiskGreen)
}
