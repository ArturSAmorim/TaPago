package com.example.tapago.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.tapago.data.local.dao.TreinoDao
import com.example.tapago.data.local.entity.ExercicioEntity
import com.example.tapago.data.local.entity.TreinoEntity

@Database(
    entities = [TreinoEntity::class, ExercicioEntity::class],
    version = 1,
    exportSchema = false
)
abstract class TaPagoDatabase : RoomDatabase(){

    abstract fun treinoDao(): TreinoDao

    companion object{
        fun criar(context: Context): TaPagoDatabase= Room.databaseBuilder(context, TaPagoDatabase::class.java,"tapago.db").build()
    }
}

