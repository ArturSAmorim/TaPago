package com.example.tapago.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "treinos")
data class TreinoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val nome: String,
    val foco:String,
    val dificuldade:String,
    val descricao:String
)