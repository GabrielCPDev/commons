package exceptions

/**
 * Códigos genéricos, que não pertencem a módulo nenhum, e os motivos de recusa dos value
 * objects da commons.
 *
 * Código de módulo NÃO entra aqui: ele vai no enum do próprio módulo, que implementa [ErrorCode].
 */
enum class CommonErrorCode(override val httpStatus: Int) : ErrorCode {
    VALIDATION_ERROR(400),
    REQUIRED_FIELD(400),
    INVALID_FIELD(400),
    UNAUTHORIZED(401),
    FORBIDDEN(403),
    NOT_FOUND(404),
    METHOD_NOT_ALLOWED(405),
    CONFLICT(409),
    UNSUPPORTED_MEDIA_TYPE(415),
    TOO_MANY_REQUESTS(429),
    INTERNAL_ERROR(500),

    // Motivos da recusa de um value object (InvalidValueException). Vão por campo, em
    // `error.fields`; valor em branco é o REQUIRED_FIELD.

    /** Texto fora do formato de UUID. */
    INVALID_ID(400),
    /** E-mail fora do formato `nome@dominio`. */
    INVALID_EMAIL(400),
    /** Documento sem 11 (CPF) nem 14 (CNPJ) dígitos. */
    INVALID_DOCUMENT_LENGTH(400),
    /** CPF com 11 dígitos, mas com os dígitos verificadores errados (ou todos iguais). */
    INVALID_CPF(400),
    /** CNPJ com 14 dígitos, mas com os dígitos verificadores errados (ou todos iguais). */
    INVALID_CNPJ(400),
    /** Nome com menos de 3 caracteres. */
    NAME_TOO_SHORT(400),
    /** Nome com mais de 255 caracteres. */
    NAME_TOO_LONG(400),
    PASSWORD_TOO_SHORT(400),
    PASSWORD_MISSING_UPPERCASE(400),
    PASSWORD_MISSING_LOWERCASE(400),
    PASSWORD_MISSING_DIGIT(400),
    PASSWORD_MISSING_SPECIAL_CHARACTER(400),
    /** Percentual fora de 0 a 100. */
    PERCENT_OUT_OF_RANGE(400),
    /** Percentual com mais de 2 casas decimais. */
    PERCENT_TOO_MANY_DECIMALS(400),
    NEGATIVE_QUANTITY(400),
    /** Valor com mais casas decimais do que a moeda aceita. */
    MONEY_TOO_MANY_DECIMALS(400),
    /** Operação entre valores de moedas diferentes. */
    CURRENCY_MISMATCH(400),
    /** Taxa de câmbio zero ou negativa, ou entre a mesma moeda. */
    INVALID_EXCHANGE_RATE(400),
    INVALID_LATITUDE(400),
    INVALID_LONGITUDE(400),
    /** Código de país fora do ISO 3166-1 alfa-2 em maiúsculas. */
    INVALID_COUNTRY_ISO_CODE(400),
    /** DDI vazio ou com mais de 4 caracteres. */
    INVALID_COUNTRY_PREFIX(400),
    /** Estrelas fora de 1 a 5. */
    INVALID_STARS(400),
    INVALID_RATING(400),
    /** Fuso horário que não é um id IANA conhecido (ex.: `America/Sao_Paulo`). */
    INVALID_TIME_ZONE(400);

    override val code: String get() = name
}
