package com.example.apptracker.persistence.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.apptracker.logic.model.Aplicacao
import com.example.apptracker.persistence.dao.AplicacaoDao

// Ponto central de acesso a base de dados, segue o padrao Singleton
@Database(
    entities = [Aplicacao::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun aplicacaoDao(): AplicacaoDao

    companion object {
        // @Volatile garante que a instancia fica visivel a todas as threads de imediato
        @Volatile
        private var instancia: AppDatabase? = null

        fun obterDatabase(context: Context): AppDatabase {
            // Se ja existe, devolve. Se nao, cria dentro de um bloco sincronizado
            return instancia ?: synchronized(this) {
                val nova = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_tracker_db"
                )
                    // Como mudamos a estrutura da tabela (novo campo icone),
                    // pedimos ao Room para recriar a base de dados se a versao mudar
                    .fallbackToDestructiveMigration()
                    .build()
                instancia = nova
                nova
            }
        }
    }
}
