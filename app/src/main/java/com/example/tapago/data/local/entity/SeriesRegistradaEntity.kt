package com.example.tapago.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "series_registradas",
    foreignKeys = [
        ForeignKey(
            entity = SessaoEntity::class,
            parentColumns = ["id"],
            childColumns = ["sessaoId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices=[Index("sessaoId")]
)


data class SeriesRegistradaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val sessaoId: Int,
    val exercicioNome: String,
    val numero: Int,
    val repeticoes:Int,
    val carga:Int
)

