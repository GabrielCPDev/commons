package exceptions

/**
 * Recurso não encontrado — a exceção comum a todas as entidades.
 *
 * Use direto quando o código genérico basta:
 * ```kotlin
 * throw ResourceNotFoundException("Credential", id)
 * ```
 * Quando o frontend precisa de uma mensagem própria para aquele recurso, o módulo estende
 * esta classe passando o código dele (ex.: `AUTH_CREDENTIAL_NOT_FOUND`) — e o handler
 * continua tratando todas como "não encontrado".
 *
 * @param resource nome do recurso (vai para a mensagem de log, não para a tela).
 * @param reference o que foi usado na busca (id, e-mail...).
 * @param code precisa ser um código de status 404.
 */
open class ResourceNotFoundException(
    resource: String,
    reference: Any,
    code: ErrorCode = CommonErrorCode.NOT_FOUND,
) : BaseException(code, "$resource not found: $reference") {
    init {
        require(code.httpStatus == 404) { "ResourceNotFoundException requires a 404 code, got ${code.code}" }
    }
}
