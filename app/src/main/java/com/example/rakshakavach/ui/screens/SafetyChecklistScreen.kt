package com.example.rakshakavach.ui.screens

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rakshakavach.data.model.SafetyTask
import com.example.rakshakavach.ui.components.InfoCard
import com.example.rakshakavach.ui.components.LargeSafetyButton
import com.example.rakshakavach.ui.components.RiskMeter
import com.example.rakshakavach.ui.components.SafetyScaffold
import com.example.rakshakavach.ui.components.WorkerAvatarCard
import com.example.rakshakavach.utils.SafetyCatalog
import kotlin.math.roundToInt

@Composable
fun SafetyChecklistScreen(
    task: SafetyTask,
    onBack: () -> Unit,
    onSubmit: (Set<String>, () -> Unit) -> Unit
) {
    var checkedItems by remember(task.name) { mutableStateOf(setOf<String>()) }
    var savedMessage by remember(task.name) { mutableStateOf<String?>(null) }
    val percentage = ((checkedItems.size.toFloat() / task.ppeItems.size.coerceAtLeast(1)) * 100).roundToInt()
    val riskLevel = SafetyCatalog.riskForPercentage(percentage)
    val missingItems = task.ppeItems.filterNot { checkedItems.contains(it) }

    SafetyScaffold(title = "Safety Checklist", onBack = onBack) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(task.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    Text("Confirm every PPE item before work begins.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            item {
                WorkerAvatarCard(task = task, checkedItems = checkedItems)
            }
            item {
                InfoCard {
                    Text("Required PPE", style = MaterialTheme.typography.titleMedium)
                    task.ppeItems.forEach { item ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = checkedItems.contains(item),
                                onCheckedChange = { checked ->
                                    checkedItems = if (checked) checkedItems + item else checkedItems - item
                                    savedMessage = null
                                }
                            )
                            Text(item, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
            item {
                RiskMeter(percentage = percentage, riskLevel = riskLevel)
            }
            item {
                InfoCard {
                    Text("Likely injury warning", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = if (missingItems.isEmpty()) {
                            "All PPE confirmed. Keep monitoring the work area and report hazards early."
                        } else {
                            task.injuryWarning + "\nMissing: " + missingItems.joinToString()
                        },
                        color = if (missingItems.isEmpty()) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            item {
                LargeSafetyButton(
                    text = "Submit Safety Check",
                    onClick = {
                        onSubmit(checkedItems) {
                            savedMessage = "Safety check saved."
                        }
                    },
                    icon = Icons.Default.CheckCircle
                )
                savedMessage?.let {
                    Spacer(Modifier.height(8.dp))
                    Text(it, color = MaterialTheme.colorScheme.tertiary)
                }
            }
            item { Spacer(Modifier.height(18.dp)) }
        }
    }
}
