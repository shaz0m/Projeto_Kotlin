package com.example.apptracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apptracker.logic.model.ListaDeIcones
import com.example.apptracker.ui.viewmodel.AplicacaoViewModel

// Ecra para registar uma nova aplicacao
@Composable
fun EcraRegisto(
    viewModel: AplicacaoViewModel,
    aoGuardar: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var observacoes by remember { mutableStateOf("") }

    // O icone comeca como o primeiro da lista
    var icone by remember { mutableStateOf(ListaDeIcones.icones[0]) }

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
            Text("Registar nova aplicação", style = MaterialTheme.typography.headlineSmall)

            // Linha onde o utilizador escolhe o pequeno icone da aplicacao
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Ícone:", style = MaterialTheme.typography.bodyMedium)
                Text(icone, style = MaterialTheme.typography.headlineMedium)
                OutlinedButton(
                    onClick = {
                        // Ao clicar, passa para o icone seguinte da lista
                        icone = ListaDeIcones.proximoIcone(icone)
                    }
                ) {
                    Text("Trocar ícone")
                }
            }

            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome da aplicação") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = observacoes,
                onValueChange = { observacoes = it },
                label = { Text("Observações iniciais (opcional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Button(
                onClick = {
                    // O viewModel trata das validacoes e erros
                    viewModel.registarAplicacao(nome, observacoes, icone)
                    // Se nao houver erro (avaliado depois do launch), volta para a listagem
                    // Usamos o aoGuardar so apos garantir que nao houve lancamento imediato
                    aoGuardar()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}
