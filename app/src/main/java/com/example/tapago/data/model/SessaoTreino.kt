package com.example.tapago.data.model


data class SessaoTreino(
    val id:Int=0,
    val treinoId:Int?,
    val treinoNome:String,
    val inicio:Long,
    val fim:Long,
    val series:List<SerieRegistrada>
)


data class SerieRegistrada(
    val exercicioNome:String,
    val numero: Int,
    val repeticoes: Int,
    val carga:Int
)
