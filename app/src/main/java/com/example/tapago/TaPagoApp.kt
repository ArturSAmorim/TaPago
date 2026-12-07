package com.example.tapago

import android.app.Application
import android.content.Context
import com.example.tapago.data.local.TaPagoDatabase
import com.example.tapago.data.repository.TreinoRepository

class AppContainer(context: Context) {
    private val banco= TaPagoDatabase.criar(context)
    val treinoRepository= TreinoRepository(banco.treinoDao())
}



class TaPagoApp : Application(){
    lateinit var container: AppContainer
        private set


    override fun onCreate(){
        super.onCreate()
        container= AppContainer(this)
    }
}