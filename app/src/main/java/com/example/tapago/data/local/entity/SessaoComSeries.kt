package com.example.tapago.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class SessaoComSeries (

    @Embedded  val sessao: SessaoEntity,
    @Relation(parentColumn = "id", entityColumn = "sessaoId")
    val series: List<SeriesRegistradaEntity>

)
