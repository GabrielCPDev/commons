package exceptions

/**
 * Acumulador de erros de validação.
 *
 * Existe para o usuário ver TODOS os problemas do formulário de uma vez, em vez de corrigir
 * um campo, reenviar e descobrir o próximo. Só o primeiro erro de cada campo é mantido — é o
 * que o formulário consegue mostrar embaixo do input.
 */
class FieldErrors {
    private val errors = LinkedHashMap<String, ErrorCode>()

    val isEmpty: Boolean get() = errors.isEmpty()

    fun add(field: String, code: ErrorCode) {
        if (field !in errors) errors[field] = code
    }

    /** Marca o campo como obrigatório quando vier nulo, vazio ou só espaços. */
    fun requireFilled(field: String, value: String?) {
        if (value.isNullOrBlank()) add(field, CommonErrorCode.REQUIRED_FIELD)
    }

    /**
     * Roda uma validação que sinaliza falha por exceção (os value objects de `models`) e a
     * converte em erro daquele campo.
     *
     * Com o [code] padrão (`INVALID_FIELD`), uma [InvalidValueException] leva o MOTIVO dela
     * (ex.: `INVALID_CNPJ`); um [code] escolhido por quem chama vale sempre.
     */
    inline fun validate(field: String, code: ErrorCode = CommonErrorCode.INVALID_FIELD, block: () -> Unit) {
        try {
            block()
        } catch (failure: IllegalArgumentException) {
            add(field, if (code == CommonErrorCode.INVALID_FIELD) InvalidValueException.codeOf(failure, code) else code)
        }
    }

    /** Lança tudo de uma vez; não faz nada se não houver erro. */
    fun throwIfAny() {
        if (errors.isNotEmpty()) throw FieldValidationException(errors.toMap())
    }
}
