package com.example.apptracker.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.apptracker.logic.model.Aplicacao
import com.example.apptracker.ui.viewmodel.AplicacaoViewModel

// Rotas de navegacao definidas como constantes para evitar erros de escrita
object Rotas {
    const val LISTAGEM = "listagem"
    const val REGISTO = "registo"
    const val EDICAO = "edicao/{aplicacaoId}"
    const val CONCLUIDAS = "concluidas"

    fun edicaoComId(id: Int) = "edicao/$id"
}

// Composable raiz que gere toda a navegacao da app
@Composable
fun NavegacaoPrincipal(viewModel: AplicacaoViewModel = viewModel()) {
    val navController = rememberNavController()
    val rotaAtual by navController.currentBackStackEntryAsState()

    // Rotas onde a bottom bar aparece
    val rotasComBar = listOf(Rotas.LISTAGEM, Rotas.CONCLUIDAS)
    val mostrarBar = rotaAtual?.destination?.route in rotasComBar

    Scaffold(
        bottomBar = {
            if (mostrarBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = rotaAtual?.destination?.route == Rotas.LISTAGEM,
                        onClick = { navController.navigate(Rotas.LISTAGEM) {
                            popUpTo(Rotas.LISTAGEM) { inclusive = true }
                        }},
                        icon = { Icon(Icons.Default.List, contentDescription = "Todas") },
                        label = { Text("Todas") }
                    )
                    NavigationBarItem(
                        selected = rotaAtual?.destination?.route == Rotas.CONCLUIDAS,
                        onClick = { navController.navigate(Rotas.CONCLUIDAS) },
                        icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Concluidas") },
                        label = { Text("Concluídas") }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Rotas.LISTAGEM,
            modifier = Modifier.padding(padding)
        ) {
            composable(Rotas.LISTAGEM) {
                EcraListagem(
                    viewModel = viewModel,
                    aoClicarEditar = { app ->
                        // Se e nova (id 0) vai para registo, se ja existe vai para edicao
                        if (app.id == 0) {
                            navController.navigate(Rotas.REGISTO)
                        } else {
                            navController.navigate(Rotas.edicaoComId(app.id))
                        }
                    }
                )
            }

            composable(Rotas.REGISTO) {
                EcraRegisto(
                    viewModel = viewModel,
                    aoGuardar = { navController.popBackStack() }
                )
            }

            composable(
                route = Rotas.EDICAO,
                arguments = listOf(navArgument("aplicacaoId") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("aplicacaoId") ?: return@composable

                // Procura a aplicacao na lista para passar ao ecra de edicao
                val todas by viewModel.todas.collectAsState(initial = emptyList())

                // Procuramos manualmente percorrendo a lista, posicao a posicao
                var aplicacao: Aplicacao? = null
                var posicao = 0
                while (posicao < todas.size) {
                    if (todas[posicao].id == id) {
                        aplicacao = todas[posicao]
                    }
                    posicao++
                }

                if (aplicacao != null) {
                    EcraEdicao(
                        aplicacao = aplicacao,
                        viewModel = viewModel,
                        aoGuardar = { navController.popBackStack() }
                    )
                }
            }

            composable(Rotas.CONCLUIDAS) {
                EcraConcluidas(viewModel = viewModel)
            }
        }
    }
}
