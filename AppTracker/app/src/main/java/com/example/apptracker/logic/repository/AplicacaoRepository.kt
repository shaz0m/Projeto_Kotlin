package com.example.apptracker.logic.repository

import com.example.apptracker.logic.exceptions.NomeVazioException
import com.example.apptracker.logic.exceptions.ProgressoInvalidoException
import com.example.apptracker.logic.model.Aplicacao
import com.example.apptracker.persistence.dao.AplicacaoDao
import kotlinx.coroutines.flow.Flow

// O repositorio e a camada de negocio. O ViewModel fala com o repositorio,
// e o repositorio fala com o DAO. Assim a logica de validacao fica separada da UI.
class AplicacaoRepository(private val dao: AplicacaoDao) {

    val todas: Flow<List<Aplicacao>> = dao.listarTodas()
    val emDesenvolvimento: Flow<List<Aplicacao>> = dao.listarEmDesenvolvimento()
    val concluidas: Flow<List<Aplicacao>> = dao.listarConcluidas()

    suspend fun registar(nome: String, observacoes: String, icone: String) {
        // Verificamos o comprimento do nome depois de retirar espacos manualmente
        var inicio = 0
        var fim = nome.length - 1

        while (inicio <= fim && nome[inicio] == ' ') {
            inicio++
        }
        while (fim >= inicio && nome[fim] == ' ') {
            fim--
        }

        val nomeLimpo = nome.substring(inicio, fim + 1)

        // Se o comprimento for zero, o nome estava vazio ou so tinha espacos
        if (nomeLimpo.length == 0) {
            val erro = NomeVazioException()
            throw erro
        }

        // Fazemos o mesmo para as observacoes
        var inicioObs = 0
        var fimObs = observacoes.length - 1

        while (inicioObs <= fimObs && observacoes[inicioObs] == ' ') {
            inicioObs++
        }
        while (fimObs >= inicioObs && observacoes[fimObs] == ' ') {
            fimObs--
        }

        val obsLimpas = if (observacoes.length == 0) "" else observacoes.substring(inicioObs, fimObs + 1)

        val nova = Aplicacao(
            nome = nomeLimpo,
            icone = icone,
            observacoes = obsLimpas
        )
        dao.inserir(nova)
    }

    suspend fun atualizarProgresso(aplicacao: Aplicacao, novoProgresso: Int, novasObservacoes: String) {
        // Verificamos se o progresso esta dentro do intervalo valido com indexOf nao faz sentido aqui,
        // mas usamos a comparacao direta que qualquer iniciante entende
        val progressoValido = novoProgresso >= 0 && novoProgresso <= 100

        if (progressoValido == false) {
            val erro = ProgressoInvalidoException()
            throw erro
        }

        // Se chegou a 100%, muda o estado para concluida automaticamente
        val novoEstado = if (novoProgresso == 100) "concluida" else "em desenvolvimento"

        // Limpeza manual das observacoes
        var inicioObs = 0
        var fimObs = novasObservacoes.length - 1

        while (inicioObs <= fimObs && novasObservacoes[inicioObs] == ' ') {
            inicioObs++
        }
        while (fimObs >= inicioObs && novasObservacoes[fimObs] == ' ') {
            fimObs--
        }

        val obsLimpas = if (novasObservacoes.length == 0) "" else novasObservacoes.substring(inicioObs, fimObs + 1)

        val atualizada = aplicacao.copy(
            progresso = novoProgresso,
            observacoes = obsLimpas,
            estado = novoEstado
        )
        dao.atualizar(atualizada)
    }

    suspend fun apagar(aplicacao: Aplicacao) {
        dao.apagar(aplicacao)
    }
}
