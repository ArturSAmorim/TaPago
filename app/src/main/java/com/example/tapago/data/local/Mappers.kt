package com.example.tapago.data.local

import com.example.tapago.data.local.entity.ExercicioEntity
import com.example.tapago.data.local.entity.TreinoComExercicios
import com.example.tapago.data.local.entity.TreinoEntity
import com.example.tapago.data.model.Exercicio
import com.example.tapago.data.model.Treino

fun ExercicioEntity.toDomain()= Exercicio(
    id = id,
    nome = nome,
    series = series,
    repeticoes = repeticoes,
    carga = carga,
    tempoExecucao = tempoExecucao,
    tempoDescanso = tempoDescanso,
)

fun TreinoComExercicios.toDomain()= Treino(
    id = treino.id,
    nome = treino.nome,
    foco = treino.foco,
    dificuldade = treino.dificuldade,
    descricao = treino.descricao,
    exercicios = exercicios.sortedBy { it.ordem }.map { it.toDomain() }
)
