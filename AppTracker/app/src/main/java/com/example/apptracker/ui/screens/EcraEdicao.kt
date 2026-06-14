package com.example.apptracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apptracker.logic.model.Aplicacao
import com.example.apptracker.ui.viewmodel.AplicacaoViewModel

// Ecra para atualizar o progresso de uma aplicacao em desenvolvimento
@Composable
fun EcraEdicao(
    aplicacao: Aplicacao,
    viewModel: AplicacaoViewModel,
    aoGuardar: () -> Unit
) {
    // Os campos comecam com os valores atuais da aplicacao
    var progresso by remember { mutableIntStateOf(aplicacao.progresso) }
    var observacoes by remember { mutableStateOf(aplicacao.observacoes) }

    val erro by viewModel.mensagemErro.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(erro) {
        if (erro != null) {
            snackbarHostState.showSnackbar(message = erro!!)
            viewModel.limparErro()
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Atualizar aplicação", style = MaterialTheme.typography.headlineSmall)

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(aplicacao.icone, style = MaterialTheme.typography.headlineMedium)
                Text(aplicacao.nome, style = MaterialTheme.typography.titleLarge)
            }

            Text("Progresso atual: $progresso%")

            // Slider de 0 a 100 em passos de 5
            Slider(
                value = progresso.toFloat(),
                onValueChange = { progresso = it.toInt() },
                valueRange = 0f..100f,
                steps = 19,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = observacoes,
                onValueChange = { observacoes = it },
                label = { Text("Observações sobre o estado atual") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            // Info ao utilizador: se chegar a 100%, muda automaticamente para concluida
            if (progresso == 100) {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                    Text(
                        text = "Ao guardar com 100% a aplicação ficará marcada como concluída.",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Button(
                onClick = {
                    viewModel.atualizarProgresso(aplicacao, progresso, observacoes)
                    aoGuardar()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar progresso")
            }
        }
    }
}
