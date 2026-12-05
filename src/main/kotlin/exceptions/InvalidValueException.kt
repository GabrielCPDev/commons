package exceptions

/**
 * Valor recusado por um value object, com o MOTIVO em [code] (ex.: CNPJ com dígito errado,
 * nome curto demais). O frontend traduz o código, então o usuário lê o motivo, não só
 * "valor inválido".
 *
 * Estende `IllegalArgumentException` de propósito: quem já trata a falha de um `require`
 * continua funcionando. O [FieldErrors.validate] usa o [code] no erro do campo.
 */
class InvalidValueException(val code: ErrorCode, message: String) : IllegalArgumentException(message) {

    companion object {
        /** O `require` dos value objects, com o código do motivo. */
        inline fun ensure(condition: Boolean, code: ErrorCode, lazyMessage: () -> String) {
            if (!condition) throw InvalidValueException(code, lazyMessage())
        }

        /** O código de uma falha de validação: o motivo, se ela tiver um; senão, [fallback]. */
        fun codeOf(failure: IllegalArgumentException, fallback: ErrorCode): ErrorCode =
            (failure as? InvalidValueException)?.code ?: fallback
    }
}
