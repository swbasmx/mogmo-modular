package com.swbasmx.mogmomodular.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.swbasmx.mogmomodular.core.ui.EmptyState
import com.swbasmx.mogmomodular.model.Account
import com.swbasmx.mogmomodular.ui.viewmodel.HomeViewModel
import com.swbasmx.mogmomodular.core.money.Money

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onAddAccount: () -> Unit,
    onAccountClick: (Long) -> Unit,
    onSettings: () -> Unit
) {
    val accounts by viewModel.accounts.collectAsState()
    var query by remember { mutableStateOf("") }
    val filtered = accounts.filter { it.name.contains(query, ignoreCase = true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mogmo") },
                actions = { IconButton(onClick = onSettings) { Icon(Icons.Default.Settings, "Ajustes") } }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddAccount) { Icon(Icons.Default.Add, "Añadir cuenta") }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Buscar cuenta") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )
            if (filtered.isEmpty()) {
                EmptyState(
                    title = if (accounts.isEmpty()) "Sin cuentas aún" else "Sin resultados",
                    description = if (accounts.isEmpty()) "Pulsa + para crear tu primera cuenta." else "Prueba otra búsqueda.",
                    actionLabel = if (accounts.isEmpty()) "Añadir cuenta" else null,
                    onAction = if (accounts.isEmpty()) onAddAccount else null
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filtered, key = { it.id }) { account ->
                        AccountCard(account = account, viewModel = viewModel, onClick = { onAccountClick(account.id) })
                    }
                    item { Spacer(Modifier.height(80.dp)) }
                }
            }
        }
    }
}

@Composable
fun AccountCard(account: Account, viewModel: HomeViewModel, onClick: () -> Unit) {
    val sum by viewModel.movementSum(account.id).collectAsState(initial = 0L)
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(account.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(account.type.name, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(
                text = Money.formatCents(account.initialAmountCents + sum),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}