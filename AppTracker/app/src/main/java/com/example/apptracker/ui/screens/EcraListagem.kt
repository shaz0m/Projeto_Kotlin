package com.example.apptracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apptracker.logic.model.Aplicacao
import com.example.apptracker.ui.viewmodel.AplicacaoViewModel

// Ecra principal que lista todas as aplicacoes registadas
@Composable
fun EcraListagem(
    viewModel: AplicacaoViewModel,
    aoClicarEditar: (Aplicacao) -> Unit
) {
    val aplicacoes by viewModel.todas.collectAsState(initial = emptyList())
    val erro by viewModel.mensagemErro.collectAsState()

    // Quando ha erro, o SnackBar aparece automaticamente
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(erro) {
        if (erro != null) {
            snackbarHostState.showSnackbar(message = erro!!)
            viewModel.limparErro()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            // O botao de adicionar leva para o ecra de registo (tratado pelo NavController acima)
            FloatingActionButton(onClick = { aoClicarEditar(Aplicacao(nome = "")) }) {
                Icon(Icons.Default.Add, contentDescription = "Registar nova aplicacao")
            }
        }
    ) { padding ->
        if (aplicacoes.size == 0) {
            Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Ainda nao ha aplicacoes registadas.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(aplicacoes) { app ->
                    CartaoAplicacao(
                        aplicacao = app,
                        aoClicarEditar = aoClicarEditar,
                        aoClicarApagar = { viewModel.apagarAplicacao(app) }
                    )
                }
            }
        }
    }
}

@Composable
fun CartaoAplicacao(
    aplicacao: Aplicacao,
    aoClicarEditar: (Aplicacao) -> Unit,
    aoClicarApagar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { aoClicarEditar(aplicacao) }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Pequeno icone que identifica a aplicacao
            Text(
                text = aplicacao.icone,
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(end = 12.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = aplicacao.nome,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Estado: ${aplicacao.estado}",
                    style = MaterialTheme.typography.bodySmall
                )
                // Barra de progresso visual
                LinearProgressIndicator(
                    progress = { aplicacao.progresso / 100f },
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                )
                Text(
                    text = "${aplicacao.progresso}%",
                    style = MaterialTheme.typography.labelSmall
                )
            }
            IconButton(onClick = aoClicarApagar) {
                Icon(Icons.Default.Delete, contentDescription = "Apagar aplicacao")
            }
        }
    }
}
