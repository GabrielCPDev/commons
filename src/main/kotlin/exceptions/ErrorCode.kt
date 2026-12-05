package exceptions

/**
 * Contrato de um código de erro da API.
 *
 * É uma INTERFACE (e não um enum central) para que cada módulo declare o próprio enum de
 * códigos sem editar a commons. Enum em Kotlin não estende classe, só implementa interface.
 *
 * Regras:
 * - [code] é o que trafega na API e a chave de tradução no frontend. **Nunca renomear** um
 *   código existente; só acrescentar.
 * - Código de módulo leva o **prefixo do módulo** (`AUTH_INVALID_INVITE`), para não colidir
 *   com o de outro módulo.
 * - Genéricos ficam em [CommonErrorCode].
 */
interface ErrorCode {
    val code: String
    val httpStatus: Int
}
