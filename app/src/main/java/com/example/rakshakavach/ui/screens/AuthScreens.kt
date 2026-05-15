package com.example.rakshakavach.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.rakshakavach.data.local.entity.UserEntity
import com.example.rakshakavach.ui.components.InfoCard
import com.example.rakshakavach.ui.components.LargeSafetyButton
import com.example.rakshakavach.ui.components.SafetyLogo
import com.example.rakshakavach.ui.components.SafetyScaffold
import com.example.rakshakavach.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(
    viewModel: AuthViewModel,
    onBack: () -> Unit,
    onRegistered: (UserEntity) -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    SafetyScaffold(title = "Register", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SafetyLogo(compact = true)
            Text("Create worker profile", style = MaterialTheme.typography.headlineMedium)
            InfoCard {
                OutlinedTextField(
                    value = state.name,
                    onValueChange = viewModel::updateName,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Name") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp)
                )
                OutlinedTextField(
                    value = state.workerId,
                    onValueChange = viewModel::updateWorkerId,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Worker ID") },
                    leadingIcon = { Icon(Icons.Default.CheckCircle, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp)
                )
                Text("Role", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    listOf("Worker", "Supervisor").forEach { role ->
                        FilterChip(
                            selected = state.role == role,
                            onClick = { viewModel.updateRole(role) },
                            label = { Text(role) }
                        )
                    }
                }
                OutlinedTextField(
                    value = state.password,
                    onValueChange = viewModel::updatePassword,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Password") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    shape = RoundedCornerShape(8.dp)
                )
                state.errorMessage?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
                LargeSafetyButton(
                    text = if (state.isLoading) "Registering..." else "Register",
                    onClick = { viewModel.register(onRegistered) },
                    enabled = !state.isLoading
                )
            }
        }
    }
}

@Composable
fun LoginScreen(
    viewModel: AuthViewModel,
    onBack: () -> Unit,
    onLoggedIn: (UserEntity) -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    SafetyScaffold(title = "Login", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SafetyLogo(compact = true)
            Text("Welcome back", style = MaterialTheme.typography.headlineMedium)
            InfoCard {
                OutlinedTextField(
                    value = state.workerId,
                    onValueChange = viewModel::updateWorkerId,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Worker ID") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp)
                )
                OutlinedTextField(
                    value = state.password,
                    onValueChange = viewModel::updatePassword,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Password") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    shape = RoundedCornerShape(8.dp)
                )
                state.errorMessage?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
                LargeSafetyButton(
                    text = if (state.isLoading) "Checking..." else "Login",
                    onClick = { viewModel.login(onLoggedIn) },
                    enabled = !state.isLoading
                )
            }
        }
    }
}
