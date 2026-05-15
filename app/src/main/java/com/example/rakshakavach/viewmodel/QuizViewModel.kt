package com.example.rakshakavach.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.rakshakavach.data.local.AppDatabase
import com.example.rakshakavach.data.local.entity.QuizResultEntity
import com.example.rakshakavach.data.repository.SafetyRepository
import com.example.rakshakavach.utils.SafetyCatalog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizUiState(
    val currentIndex: Int = 0,
    val selectedAnswer: String? = null,
    val answers: Map<Int, String> = emptyMap(),
    val isFinished: Boolean = false,
    val score: Int = 0,
    val resultSaved: Boolean = false
)

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = SafetyRepository(AppDatabase.getDatabase(application))
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()
    val questions = SafetyCatalog.quizQuestions

    fun selectAnswer(answer: String) {
        _uiState.update { it.copy(selectedAnswer = answer) }
    }

    fun next(userId: Long) {
        val state = _uiState.value
        val selected = state.selectedAnswer ?: return
        val updatedAnswers = state.answers + (state.currentIndex to selected)
        if (state.currentIndex == questions.lastIndex) {
            val score = questions.indices.count { index ->
                updatedAnswers[index] == questions[index].correctAnswer
            }
            _uiState.update {
                it.copy(
                    answers = updatedAnswers,
                    isFinished = true,
                    score = score,
                    resultSaved = true
                )
            }
            saveQuizResult(userId, score)
        } else {
            _uiState.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedAnswer = null,
                    answers = updatedAnswers
                )
            }
        }
    }

    fun restart() {
        _uiState.value = QuizUiState()
    }

    private fun saveQuizResult(userId: Long, score: Int) {
        viewModelScope.launch {
            repository.saveQuizResult(
                QuizResultEntity(
                    userId = userId,
                    score = score,
                    totalQuestions = questions.size,
                    dateTime = System.currentTimeMillis()
                )
            )
        }
    }
}
