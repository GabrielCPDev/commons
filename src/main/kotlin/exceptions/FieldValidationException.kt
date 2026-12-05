package exceptions

/**
 * Erros de validação POR CAMPO.
 *
 * [fields] mapeia nome do campo -> [ErrorCode]: trafega CÓDIGO, nunca texto, e quem traduz é
 * o frontend. O código do topo é [CommonErrorCode.VALIDATION_ERROR], então quem só quer um
 * aviso genérico continua funcionando.
 */
class FieldValidationException(
    val fields: Map<String, ErrorCode>,
) : BaseException(CommonErrorCode.VALIDATION_ERROR, "Invalid fields: ${fields.keys.joinToString(", ")}") {
    init {
        require(fields.isNotEmpty()) { "FieldValidationException requires at least one field" }
    }

    companion object {
        /** Atalho para o caso de um campo só. */
        fun of(field: String, code: ErrorCode): FieldValidationException =
            FieldValidationException(mapOf(field to code))
    }
}
