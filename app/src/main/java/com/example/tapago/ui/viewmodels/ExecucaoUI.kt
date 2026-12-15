package com.example.tapago.ui.viewmodels

data class SerieUI(
    val numero:Int,
    val repeticoes:Int,
    val carga:Int,
    val feita: Boolean=false
)


data class ExercicioExecucao(
    val nome:String,
    val tempoDescanso:Int,
    val series:List<SerieUI>
)


data class ExecucaoUI(
    val treinoNome: String,
    val exercicios: List<ExercicioExecucao>,
){
    val totalSeries:Int
        get()= exercicios.sumOf {it.series.size}
    val seriesFeitas:Int
        get()= exercicios.sumOf {t->t.series.count{it.feita}}

}
