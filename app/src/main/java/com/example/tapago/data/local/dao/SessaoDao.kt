package com.example.tapago.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Transaction
import com.example.tapago.data.local.entity.SeriesRegistradaEntity
import com.example.tapago.data.local.entity.SessaoEntity

@Dao
abstract class SessaoDao {
    @Insert
    abstract suspend fun inserirSessao(sessao: SessaoEntity): Long

    @Insert
    abstract suspend fun inserirSeries(series:List<SeriesRegistradaEntity>)

    @Transaction
    open suspend fun salvar(sessao: SessaoEntity, series: List<SeriesRegistradaEntity>): Int{
        val id=inserirSessao(sessao).toInt()
        inserirSeries(series.map{it.copy(sessaoId = id)})
        return id
    }
}