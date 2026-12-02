package com.example.tapago.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "exercicios",
        foreignKeys = [
            ForeignKey(
                entity = TreinoEntity::class,
                parentColumns = ["id"],
                childColumns = ["treinoId"],
                onDelete = ForeignKey.CASCADE
            )
        ],
    indices = [Index("treinoId")])
data class ExercicioEntity(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val treinoId: Int,
    val nome: String,
    val series : Int,
    val repeticoes:Int,
    val carga: Int,
    val tempoExecucao: Int,
    val tempoDescanso:Int,
    val ordem:Int
)