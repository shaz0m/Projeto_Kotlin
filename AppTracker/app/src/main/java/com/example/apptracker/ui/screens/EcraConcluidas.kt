package com.example.apptracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apptracker.ui.viewmodel.AplicacaoViewModel

// Lista apenas as aplicacoes com estado "concluida"
@Composable
fun EcraConcluidas(viewModel: AplicacaoViewModel) {
    val concluidas by viewModel.concluidas.collectAsState(initial = emptyList())

    if (concluidas.size == 0) {
        Box(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Ainda nao ha aplicacoes concluidas.")
        }
    } else {
        LazyColumn(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(concluidas) { app ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        // Pequeno icone que identifica a aplicacao
                        Text(
                            text = app.icone,
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                        Column {
                            Text(app.nome, style = MaterialTheme.typography.titleMedium)
                            Text("Concluída a 100%", style = MaterialTheme.typography.bodySmall)
                            if (app.observacoes.length > 0) {
                                Text(
                                    text = app.observacoes,
                                    style = MaterialTheme.typography.bodyMedium,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
