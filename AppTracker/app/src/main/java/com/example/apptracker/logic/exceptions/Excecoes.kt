package com.example.apptracker.logic.exceptions

// Lancada quando o nome da aplicacao e enviado vazio
class NomeVazioException(mensagem: String = "O nome da aplicação não pode estar vazio") : Exception(mensagem)

// Lancada quando o progresso fica fora do intervalo valido
class ProgressoInvalidoException(mensagem: String = "O progresso tem de ser um valor entre 0 e 100") : Exception(mensagem)
