package com.swbasmx.mogmomodular.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.swbasmx.mogmomodular.BuildConfig
import com.swbasmx.mogmomodular.data.Repository
import com.swbasmx.mogmomodular.ui.viewmodel.SettingsViewModel
import com.swbasmx.mogmomodular.util.CsvExporter
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: SettingsViewModel, repository: Repository, onBack: () -> Unit) {
    val dark by viewModel.darkMode.collectAsState()
    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()
    val launcher = androidx.activity.compose.rememberLauncherForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.CreateDocument("text/csv")
    ) { uri: Uri? ->
        uri?.let { scope.launch { CsvExporter.export(context, repository, it) } }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Ajustes") }, navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Atrás") } }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Modo oscuro", Modifier.weight(1f))
                Switch(checked = dark, onCheckedChange = { viewModel.setDarkMode(it) }, modifier = Modifier.semantics { contentDescription = "Modo oscuro" })
            }
            if (BuildConfig.FULL) {
                Spacer(Modifier.height(24.dp))
                Button(onClick = { launcher.launch("mogmo_export.csv") }, modifier = Modifier.fillMaxWidth()) {
                    Text("Exportar CSV (full)")
                }
            }
            Spacer(Modifier.height(24.dp))
            Text("Mogmo Modular v1.0", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}