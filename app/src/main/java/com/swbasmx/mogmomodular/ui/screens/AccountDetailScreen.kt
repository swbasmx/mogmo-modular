package com.swbasmx.mogmomodular.ui.screens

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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.swbasmx.mogmomodular.model.Movement
import com.swbasmx.mogmomodular.ui.viewmodel.AccountDetailViewModel
import com.swbasmx.mogmomodular.core.money.Money

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountDetailScreen(viewModel: AccountDetailViewModel, onBack: () -> Unit) {
    val account by viewModel.account.collectAsState()
    val movements by viewModel.movements.collectAsState()
    val total by viewModel.totalCents.collectAsState()
    var showAdd by remember { mutableStateOf(false) }
    var concept by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(account?.name ?: "Cuenta") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Atrás") } }
            )
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Saldo: ${Money.formatCents(total)}", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            if (movements.isEmpty()) {
                Text("Sin movimientos aún.", style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(movements, key = { it.id }) { m ->
                        MovementRow(m)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Button(onClick = { showAdd = true }, modifier = Modifier.fillMaxWidth()) {
                Text("Añadir movimiento")
            }
        }
    }

    if (showAdd) {
        AlertDialog(
            onDismissRequest = { showAdd = false },
            title = { Text("Nuevo movimiento") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = concept, onValueChange = { concept = it }, label = { Text("Concepto") })
                    OutlinedTextField(value = amountText, onValueChange = { amountText = it }, label = { Text("Monto") })
                }
            },
            confirmButton = {
                val cents = Money.parseToCents(amountText)
                TextButton(onClick = {
                    if (cents == null || concept.isBlank()) return@TextButton
                    viewModel.addMovement(concept, cents)
                    concept = ""; amountText = ""; showAdd = false
                }, enabled = cents != null && concept.isNotBlank()) { Text("Guardar") }
            },
            dismissButton = { TextButton(onClick = { showAdd = false }) { Text("Cancelar") } }
        )
    }
}

@Composable
fun MovementRow(m: Movement) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Column(Modifier.weight(1f)) {
            Text(m.concept, style = MaterialTheme.typography.bodyLarge)
            Text(java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault()).format(java.util.Date(m.date)),
                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(Money.formatCents(m.amountCents), style = MaterialTheme.typography.bodyLarge)
    }
}