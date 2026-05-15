package com.example.rakshakavach.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.rakshakavach.data.local.AppDatabase
import com.example.rakshakavach.data.local.entity.IncidentEntity
import com.example.rakshakavach.data.repository.SafetyRepository
import com.example.rakshakavach.utils.SafetyCatalog
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class IncidentFormState(
    val taskName: String = SafetyCatalog.tasks.first().name,
    val incidentType: String = SafetyCatalog.incidentTypes.first(),
    val description: String = "",
    val severity: String = "Low",
    val message: String? = null
)

@OptIn(ExperimentalCoroutinesApi::class)
class IncidentViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = SafetyRepository(AppDatabase.getDatabase(application))
    private val currentUserId = MutableStateFlow(SafetyCatalog.GUEST_USER_ID)
    private val _formState = MutableStateFlow(IncidentFormState())
    val formState: StateFlow<IncidentFormState> = _formState.asStateFlow()

    val incidents: StateFlow<List<IncidentEntity>> = currentUserId
        .flatMapLatest { repository.observeIncidents(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun setUserId(userId: Long) {
        currentUserId.value = userId
    }

    fun updateTask(value: String) = _formState.update { it.copy(taskName = value, message = null) }
    fun updateIncidentType(value: String) = _formState.update { it.copy(incidentType = value, message = null) }
    fun updateDescription(value: String) = _formState.update { it.copy(description = value, message = null) }
    fun updateSeverity(value: String) = _formState.update { it.copy(severity = value, message = null) }

    fun submitIncident(userId: Long) {
        val state = _formState.value
        if (state.description.isBlank()) {
            _formState.update { it.copy(message = "Add a short description before saving.") }
            return
        }
        viewModelScope.launch {
            repository.addIncident(
                IncidentEntity(
                    userId = userId,
                    taskName = state.taskName,
                    incidentType = state.incidentType,
                    description = state.description.trim(),
                    severity = state.severity,
                    dateTime = System.currentTimeMillis()
                )
            )
            _formState.update {
                it.copy(description = "", severity = "Low", message = "Near-miss log saved.")
            }
        }
    }

    fun deleteIncident(incident: IncidentEntity) {
        viewModelScope.launch {
            repository.deleteIncident(incident)
        }
    }
}
