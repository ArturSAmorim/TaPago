package com.example.tapago.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tapago.AppContainer
import com.example.tapago.data.model.Treino
import com.example.tapago.data.repository.TreinoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class DetalheTreinoViewModel(treinoId: Int, repo: TreinoRepository) : ViewModel() {

    val treino : StateFlow<Treino?> = repo.observar(treinoId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000),null)


    companion object{
        fun fabrica (container: AppContainer, treinoId: Int)= viewModelFactory {
            initializer { DetalheTreinoViewModel(treinoId,container.treinoRepository) }
        }
    }

}
