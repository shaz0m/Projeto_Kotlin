package com.example.apptracker.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.apptracker.logic.model.Aplicacao
import com.example.apptracker.logic.repository.AplicacaoRepository
import com.example.apptracker.persistence.database.AppDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// O ViewModel vive entre a UI e o repositorio.
// Sobrevive a rotacoes de ecra e garante que a UI nunca acede diretamente a base de dados.
class AplicacaoViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio: AplicacaoRepository

    // Mensagem de erro que a UI pode mostrar ao utilizador
    private val _mensagemErro = MutableStateFlow<String?>(null)
    val mensagemErro: StateFlow<String?> = _mensagemErro

    init {
        val dao = AppDatabase.obterDatabase(application).aplicacaoDao()
        repositorio = AplicacaoRepository(dao)
    }

    val todas: Flow<List<Aplicacao>> = repositorio.todas
    val emDesenvolvimento: Flow<List<Aplicacao>> = repositorio.emDesenvolvimento
    val concluidas: Flow<List<Aplicacao>> = repositorio.concluidas

    fun registarAplicacao(nome: String, observacoes: String, icone: String) {
        viewModelScope.launch {
            try {
                repositorio.registar(nome, observacoes, icone)
            } catch (e: Exception) {
                // Qualquer excecao (nativa ou personalizada) e apanhada aqui
                _mensagemErro.value = e.message
            }
        }
    }

    fun atualizarProgresso(aplicacao: Aplicacao, progresso: Int, observacoes: String) {
        viewModelScope.launch {
            try {
                repositorio.atualizarProgresso(aplicacao, progresso, observacoes)
            } catch (e: Exception) {
                _mensagemErro.value = e.message
            }
        }
    }

    fun apagarAplicacao(aplicacao: Aplicacao) {
        viewModelScope.launch {
            try {
                repositorio.apagar(aplicacao)
            } catch (e: Exception) {
                _mensagemErro.value = e.message
            }
        }
    }

    // Chamado depois de mostrar o erro ao utilizador para limpar o estado
    fun limparErro() {
        _mensagemErro.value = null
    }
}
