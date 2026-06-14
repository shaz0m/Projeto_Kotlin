package com.example.apptracker.persistence.dao

import androidx.room.*
import com.example.apptracker.logic.model.Aplicacao
import kotlinx.coroutines.flow.Flow

// Interface que o Room usa para gerar as queries automaticamente
@Dao
interface AplicacaoDao {

    @Insert
    suspend fun inserir(aplicacao: Aplicacao)

    @Update
    suspend fun atualizar(aplicacao: Aplicacao)

    @Delete
    suspend fun apagar(aplicacao: Aplicacao)

    // Devolve todas as aplicacoes, ordenadas por id descendente
    @Query("SELECT * FROM aplicacoes ORDER BY id DESC")
    fun listarTodas(): Flow<List<Aplicacao>>

    // So as que estao em desenvolvimento
    @Query("SELECT * FROM aplicacoes WHERE estado = 'em desenvolvimento' ORDER BY id DESC")
    fun listarEmDesenvolvimento(): Flow<List<Aplicacao>>

    // So as que estao concluidas
    @Query("SELECT * FROM aplicacoes WHERE estado = 'concluida' ORDER BY id DESC")
    fun listarConcluidas(): Flow<List<Aplicacao>>

    // Buscar uma aplicacao pelo id, util para editar
    @Query("SELECT * FROM aplicacoes WHERE id = :id")
    suspend fun buscarPorId(id: Int): Aplicacao?
}
