package models

import exceptions.CommonErrorCode
import exceptions.InvalidValueException
import exceptions.InvalidValueException.Companion.ensure
import java.time.DateTimeException
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZonedDateTime

/**
 * Fuso horário de quem fez o pedido, mandado pelo frontend (id IANA, ex.: `America/Sao_Paulo`).
 *
 * Só serve onde a regra depende de data local — "fim do dia", "hoje", dia da semana. O
 * "agora" continua vindo do `Clock` do use case, que é UTC: um [Instant] não tem fuso.
 */
@JvmInline
value class TimeZone private constructor(val zone: ZoneId) {

    val id: String get() = zone.id

    /** A data local, neste fuso, de um instante. */
    fun dateOf(instant: Instant): LocalDate = instant.atZone(zone).toLocalDate()

    fun at(instant: Instant): ZonedDateTime = instant.atZone(zone)

    /** O primeiro instante de [date] neste fuso. */
    fun startOf(date: LocalDate): Instant = date.atStartOfDay(zone).toInstant()

    override fun toString(): String = zone.id

    companion object {
        val UTC: TimeZone = TimeZone(ZoneId.of("UTC"))

        fun of(id: String): TimeZone {
            ensure(id.isNotBlank(), CommonErrorCode.REQUIRED_FIELD) { "Time zone cannot be blank" }
            // Offset fixo ("-03:00") não acompanha horário de verão: só id de região ou UTC.
            ensure(id.contains('/') || id == "UTC", CommonErrorCode.INVALID_TIME_ZONE) { "Time zone must be an IANA region id: $id" }
            val zone = try {
                ZoneId.of(id)
            } catch (e: DateTimeException) {
                throw InvalidValueException(CommonErrorCode.INVALID_TIME_ZONE, "Unknown time zone: $id")
            }
            return TimeZone(zone)
        }
    }
}
