package com.example.tapago.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "sessoes",
    foreignKeys = [
        ForeignKey(
            entity = TreinoEntity::class,
            parentColumns = ["id"],
            childColumns = ["treinoId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices=[Index("treinoId")]


)
data class SessaoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val treinoId: Int?,
    val treinoNome: String,
    val inicio: Long,
    val fim: Long
)