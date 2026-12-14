package com.example.tapago.data.local

import com.example.tapago.data.local.entity.ExercicioEntity
import com.example.tapago.data.local.entity.SeriesRegistradaEntity
import com.example.tapago.data.local.entity.SessaoComSeries
import com.example.tapago.data.local.entity.SessaoEntity
import com.example.tapago.data.local.entity.TreinoComExercicios
import com.example.tapago.data.local.entity.TreinoEntity
import com.example.tapago.data.model.Exercicio
import com.example.tapago.data.model.SerieRegistrada
import com.example.tapago.data.model.SessaoTreino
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

fun SessaoComSeries.toDomain()= SessaoTreino(
    id = sessao.id,
    treinoId = sessao.treinoId,
    treinoNome = sessao.treinoNome,
    inicio = sessao.inicio,
    fim = sessao.fim,
    series = series.sortedBy { it.id }.map { it.toDomain() }
)

fun SeriesRegistradaEntity.toDomain()= SerieRegistrada(
    exercicioNome=exercicioNome,
    numero=numero,
    repeticoes=repeticoes,
    carga=carga
)

fun SerieRegistrada.toEntity()= SeriesRegistradaEntity(
    sessaoId = 0,
    exercicioNome = exercicioNome,
    numero = numero,
    repeticoes = repeticoes,
    carga = carga,

)

fun SessaoTreino.toEntity()= SessaoEntity(
    id=id,
    treinoId=treinoId,
    treinoNome=treinoNome,
    inicio=inicio,
    fim=fim

)