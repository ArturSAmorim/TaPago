package com.example.tapago.ui.viewmodels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tapago.AppContainer
import com.example.tapago.data.model.Treino
import com.example.tapago.data.repository.SessaoRepository
import com.example.tapago.data.repository.TreinoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExecucaoViewModel(private val repoTreino: TreinoRepository, treinoId:Int,private val repoSessao: SessaoRepository):
    ViewModel() {

    private val _estado= MutableStateFlow<ExecucaoUI?>(null)
    val estado: StateFlow<ExecucaoUI?> =_estado.asStateFlow()

    init{
        viewModelScope.launch {
            val treino= repoTreino.buscar(treinoId)
            _estado.value= treino?.let { montarExecucao(it)}
        }
    }
    private fun montarExecucao (treino: Treino): ExecucaoUI{


        val treinoUi= treino.exercicios.map{exercicio ->
            ExercicioExecucao(nome=exercicio.nome, tempoDescanso = exercicio.tempoDescanso, series = (1..exercicio.series).map{numero->
            SerieUI(
                numero=numero,
                repeticoes = exercicio.repeticoes,
                carga= exercicio.carga,
            )
        })
        }

        return ExecucaoUI(
            treino.nome,
            exercicios = treinoUi
        )
    }
    companion object{
        fun fabrica (container: AppContainer, treinoId:Int)= viewModelFactory {
            initializer { ExecucaoViewModel(container.treinoRepository,treinoId,container.sessaoRepository) }
        }
    }

}