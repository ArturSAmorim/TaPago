package com.example.tapago.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import com.example.tapago.data.local.entity.TreinoComExercicios
import kotlinx.coroutines.flow.Flow

@Dao
abstract class TreinoDao{
    @Transaction
    @Query("SELECT * FROM treinos ORDER BY id")
    abstract fun observarTodos(): Flow<List<TreinoComExercicios>>

    @Transaction
    @Query("SELECT * FROM treinos WHERE id=:id")
    abstract suspend fun buscarPorId(id: Int): TreinoComExercicios?

    @Transaction
    @Query("SELECT * FROM treinos WHERE id=:id")
    abstract fun observarPorId(id: Int): Flow<TreinoComExercicios?>


}