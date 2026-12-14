package com.example.tapago.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.tapago.data.local.dao.TreinoDao
import com.example.tapago.data.local.entity.ExercicioEntity
import com.example.tapago.data.local.entity.TreinoEntity
import com.example.tapago.data.model.ListTreinotest
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.tapago.data.local.dao.SessaoDao
import com.example.tapago.data.local.entity.SeriesRegistradaEntity
import com.example.tapago.data.local.entity.SessaoEntity

@Database(
    entities = [TreinoEntity::class, ExercicioEntity::class, SessaoEntity::class, SeriesRegistradaEntity::class],
    version = 2,
    exportSchema = false
)
abstract class TaPagoDatabase : RoomDatabase(){

    abstract fun treinoDao(): TreinoDao
    abstract fun sessaoDao(): SessaoDao
    companion object{
        fun criar(context: Context): TaPagoDatabase= Room.databaseBuilder(context, TaPagoDatabase::class.java,"tapago.db")
            .addCallback(CargaInicial)
            .build()
    }
    private object CargaInicial: RoomDatabase.Callback(){
        override fun onCreate(db: SupportSQLiteDatabase){
            ListTreinotest.ListaDeTreino1.forEachIndexed { indice, treino ->
                db.execSQL(
                    "INSERT INTO treinos (nome, foco, dificuldade, descricao) VALUES (?, ?, ?, ?)",
                    arrayOf<Any?>(treino.nome, treino.foco, treino.dificuldade, treino.descricao)
                )

                val treinoId = indice + 1

                treino.exercicios.forEachIndexed { ordem, exercicio ->
                    db.execSQL(
                        "INSERT INTO exercicios (treinoId, nome, series, repeticoes, carga, tempoExecucao, tempoDescanso, ordem) VALUES (?, ?, ?, ?, ?, ?, ?, ?)",
                        arrayOf<Any?>(treinoId, exercicio.nome, exercicio.series, exercicio.repeticoes, exercicio.carga, exercicio.tempoExecucao, exercicio.tempoDescanso, ordem)
                    )
            } }
        }
    }
}

