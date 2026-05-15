package com.example.rakshakavach.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rakshakavach.data.local.entity.IncidentEntity
import com.example.rakshakavach.ui.components.InfoCard
import com.example.rakshakavach.ui.components.LargeSafetyButton
import com.example.rakshakavach.ui.components.SafetyScaffold
import com.example.rakshakavach.ui.theme.RiskGreen
import com.example.rakshakavach.ui.theme.RiskOrange
import com.example.rakshakavach.ui.theme.RiskRed
import com.example.rakshakavach.utils.SafetyCatalog
import com.example.rakshakavach.utils.toDisplayDateTime
import com.example.rakshakavach.viewmodel.IncidentViewModel

@Composable
fun IncidentLogScreen(
    userId: Long,
    viewModel: IncidentViewModel,
    onBack: () -> Unit
) {
    val formState by viewModel.formState.collectAsState()
    val incidents by viewModel.incidents.collectAsState()

    SafetyScaffold(title = "Near-Miss Log", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("Add incident", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
            }
            item {
                InfoCard {
                    ChoiceChips(
                        title = "Task",
                        options = SafetyCatalog.tasks.map { it.name },
                        selected = formState.taskName,
                        onSelected = viewModel::updateTask
                    )
                    ChoiceChips(
                        title = "Incident type",
                        options = SafetyCatalog.incidentTypes,
                        selected = formState.incidentType,
                        onSelected = viewModel::updateIncidentType
                    )
                    ChoiceChips(
                        title = "Severity",
                        options = SafetyCatalog.severities,
                        selected = formState.severity,
                        onSelected = viewModel::updateSeverity
                    )
                    OutlinedTextField(
                        value = formState.description,
                        onValueChange = viewModel::updateDescription,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Description") },
                        minLines = 3,
                        maxLines = 5,
                        shape = RoundedCornerShape(8.dp)
                    )
                    formState.message?.let {
                        Text(
                            text = it,
                            color = if (it.contains("saved", ignoreCase = true)) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error
                        )
                    }
                    LargeSafetyButton(
                        text = "Save Incident Log",
                        onClick = { viewModel.submitIncident(userId) },
                        icon = Icons.Default.Add
                    )
                }
            }
            item {
                Text("Previous logs", style = MaterialTheme.typography.titleLarge)
            }
            if (incidents.isEmpty()) {
                item {
                    InfoCard {
                        Text("No near-miss logs yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            } else {
                items(incidents, key = { it.id }) { incident ->
                    IncidentCard(
                        incident = incident,
                        onDelete = { viewModel.deleteIncident(incident) }
                    )
                }
            }
            item { Spacer(Modifier.height(18.dp)) }
        }
    }
}

@Composable
private fun ChoiceChips(
    title: String,
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            options.forEach { option ->
                FilterChip(
                    selected = selected == option,
                    onClick = { onSelected(option) },
                    label = { Text(option) }
                )
            }
        }
    }
}

@Composable
private fun IncidentCard(
    incident: IncidentEntity,
    onDelete: () -> Unit
) {
    val severityColor = when (incident.severity) {
        "High" -> RiskRed
        "Medium" -> RiskOrange
        else -> RiskGreen
    }
    InfoCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                Text(incident.taskName, style = MaterialTheme.typography.titleMedium)
                Text(incident.incidentType, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = severityColor.copy(alpha = 0.14f),
                contentColor = severityColor
            ) {
                Text(
                    incident.severity,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelLarge
                )
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete incident")
            }
        }
        Text(incident.description)
        Text(
            incident.dateTime.toDisplayDateTime(),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
