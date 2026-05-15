package com.example.rakshakavach.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rakshakavach.ui.components.InfoCard
import com.example.rakshakavach.ui.components.LargeSafetyButton
import com.example.rakshakavach.ui.components.SafetyScaffold
import com.example.rakshakavach.ui.theme.HazardBlack
import com.example.rakshakavach.ui.theme.RiskGreen
import com.example.rakshakavach.ui.theme.SafetyYellow
import com.example.rakshakavach.viewmodel.QuizViewModel

@Composable
fun QuizScreen(
    userId: Long,
    viewModel: QuizViewModel,
    onBack: () -> Unit,
    onDashboard: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val questions = viewModel.questions
    val question = questions[state.currentIndex]
    val progress = (state.currentIndex + 1).toFloat() / questions.size

    SafetyScaffold(title = "Daily Quiz", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (state.isFinished) {
                InfoCard {
                    Text("Quiz complete", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    Text(
                        "Score: ${state.score}/${questions.size}",
                        style = MaterialTheme.typography.titleLarge,
                        color = RiskGreen
                    )
                    Text("Bonus points have been added to your safety score.")
                    LargeSafetyButton(
                        text = "Back to Dashboard",
                        onClick = onDashboard,
                        icon = Icons.Default.CheckCircle
                    )
                    OutlinedButton(
                        onClick = viewModel::restart,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Retake Quiz")
                    }
                }
            } else {
                Text("Question ${state.currentIndex + 1} of ${questions.size}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(50)),
                    color = SafetyYellow,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
                InfoCard {
                    Text(question.question, style = MaterialTheme.typography.titleLarge)
                    question.options.forEach { option ->
                        val selected = state.selectedAnswer == option
                        if (selected) {
                            Button(
                                onClick = { viewModel.selectAnswer(option) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SafetyYellow,
                                    contentColor = HazardBlack
                                ),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(option, style = MaterialTheme.typography.labelLarge)
                            }
                        } else {
                            OutlinedButton(
                                onClick = { viewModel.selectAnswer(option) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(option, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
                LargeSafetyButton(
                    text = if (state.currentIndex == questions.lastIndex) "Finish Quiz" else "Next Question",
                    onClick = { viewModel.next(userId) },
                    enabled = state.selectedAnswer != null,
                    icon = Icons.Default.PlayArrow
                )
            }
            Spacer(Modifier.height(18.dp))
        }
    }
}
