package web

import exceptions.ErrorCode

/**
 * Erro serializado da API.
 *
 * - [code]: o [ErrorCode.code], chave de tradução no frontend.
 * - [message]: para o dev, nunca para a tela.
 * - [fields]: campo -> código do motivo, para o formulário marcar o input certo.
 */
data class ApiError(
    val code: String,
    val message: String,
    val fields: Map<String, String>? = null,
)
