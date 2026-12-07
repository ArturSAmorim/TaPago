package com.example.tapago.data.repository

import com.example.tapago.data.local.dao.TreinoDao
import com.example.tapago.data.local.toDomain
import com.example.tapago.data.model.Treino
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TreinoRepository(private val dao: TreinoDao){


    val treinos: Flow<List<Treino>> =
            dao.observarTodos().map { lista->lista.map { it.toDomain() } }
    fun observar(id: Int): Flow<Treino?> =
        dao.observarPorId(id).map { it?.toDomain() }

    suspend fun buscar(id: Int): Treino? =
        dao.buscarPorId(id)?.toDomain()
}