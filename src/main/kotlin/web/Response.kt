package web

import exceptions.ErrorCode

/**
 * Envelope único da camada de API: sucesso (`data`) OU erro (`error`), nunca os dois.
 * `status` ecoa o HTTP status no corpo, por conveniência do cliente.
 */
data class Response<out T>(
    val success: Boolean,
    val status: Int,
    val data: T? = null,
    val error: ApiError? = null,
) {
    companion object {
        fun <T> ok(data: T, status: Int = 200): Response<T> =
            Response(success = true, status = status, data = data)

        fun <T> created(data: T): Response<T> =
            Response(success = true, status = 201, data = data)

        /** Sucesso sem corpo (delete/ação). Mantém 200 para poder trafegar o envelope. */
        fun empty(status: Int = 200): Response<Unit> =
            Response(success = true, status = status, data = null)

        fun failure(code: ErrorCode, message: String, fields: Map<String, String>? = null): Response<Nothing> =
            Response(success = false, status = code.httpStatus, error = ApiError(code.code, message, fields))
    }
}
