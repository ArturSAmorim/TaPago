package com.example.tapago.data.repository

import com.example.tapago.data.local.dao.SessaoDao
import com.example.tapago.data.local.toEntity
import com.example.tapago.data.model.SessaoTreino
import kotlinx.coroutines.flow.Flow


class SessaoRepository(private val dao: SessaoDao) {

    val ultimoTreinoId: Flow<Int?> = dao.observarUltimaTreinoId()

    suspend fun registrar(sessao: SessaoTreino):Int =
        dao.salvar(sessao.toEntity(),sessao.series.map { it.toEntity() })

}