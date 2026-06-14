package com.example.apptracker.logic.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Representa uma aplicacao em desenvolvimento no sistema
@Entity(tableName = "aplicacoes")
data class Aplicacao(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nome: String,

    // Pequeno icone (emoji) escolhido pelo utilizador para identificar a aplicacao
    val icone: String = "📱",

    // Percentagem de conclusao, de 0 a 100
    val progresso: Int = 0,

    // Texto livre com notas sobre o estado atual
    val observacoes: String = "",

    // "em desenvolvimento" ou "concluida"
    val estado: String = "em desenvolvimento"
)

// Lista de pequenos icones que o utilizador pode escolher para a aplicacao
object ListaDeIcones {
    val icones = listOf("📱", "🎮", "🛒", "📚", "🎵", "📷", "🗒️", "💬")

    // Devolve a posicao do icone na lista, usando indexOf
    fun posicaoDoIcone(icone: String): Int {
        return icones.indexOf(icone)
    }

    // Devolve o icone seguinte da lista, usado para o botao "trocar icone"
    fun proximoIcone(iconeAtual: String): String {
        val posicaoAtual = icones.indexOf(iconeAtual)

        // Se o icone nao for encontrado na lista, comecamos do primeiro
        if (posicaoAtual == -1) {
            return icones[0]
        }

        val proximaPosicao = (posicaoAtual + 1) % icones.size
        return icones[proximaPosicao]
    }
}
