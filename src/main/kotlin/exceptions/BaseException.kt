package exceptions

/**
 * Base de todas as exceções de domínio.
 *
 * Carrega o [ErrorCode], fonte única do código que chega ao frontend; o HTTP status sai do
 * próprio código. A `message` é para log e para o dev (em inglês) — o frontend escolhe o
 * texto da tela pelo código, no idioma do usuário.
 */
abstract class BaseException(
    val code: ErrorCode,
    message: String,
    cause: Throwable? = null,
) : RuntimeException(message, cause)
