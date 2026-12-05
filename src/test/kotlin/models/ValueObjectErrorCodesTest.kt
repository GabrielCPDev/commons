package models

import commons.Document
import exceptions.CommonErrorCode
import exceptions.ErrorCode
import exceptions.InvalidValueException
import models.address.Coordinates
import models.address.Country
import models.address.ZipCode
import models.hating.Stars
import models.money.Currency
import models.money.ExchangeRate
import models.money.Money
import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

/** Cada recusa de value object sai com o código do motivo, para o frontend traduzir. */
class ValueObjectErrorCodesTest {

    private fun assertCode(expected: ErrorCode, block: () -> Unit) {
        val ex = assertFailsWith<InvalidValueException> { block() }
        assertEquals(expected, ex.code)
    }

    @Test
    fun `email`() {
        assertCode(CommonErrorCode.REQUIRED_FIELD) { Email.of(" ") }
        assertCode(CommonErrorCode.INVALID_EMAIL) { Email.of("not-an-email") }
        assertEquals("ana@x.com", Email.of("ANA@x.com").value)
    }

    @Test
    fun `document`() {
        assertCode(CommonErrorCode.REQUIRED_FIELD) { Document.of("") }
        assertCode(CommonErrorCode.INVALID_DOCUMENT_LENGTH) { Document.of("123") }
        assertCode(CommonErrorCode.INVALID_CPF) { Document.of("111.111.111-11") }
        assertCode(CommonErrorCode.INVALID_CPF) { Document.of("529.982.247-26") }
        assertCode(CommonErrorCode.INVALID_CNPJ) { Document.of("11.222.333/0001-82") }
        assertEquals("52998224725", Document.of("529.982.247-25").value)
        assertEquals("11222333000181", Document.of("11.222.333/0001-81").value)
    }

    @Test
    fun `name`() {
        assertCode(CommonErrorCode.REQUIRED_FIELD) { Name.of("  ") }
        assertCode(CommonErrorCode.NAME_TOO_SHORT) { Name.of("Al") }
        assertCode(CommonErrorCode.NAME_TOO_LONG) { Name.of("a".repeat(256)) }
    }

    @Test
    fun `password`() {
        assertCode(CommonErrorCode.PASSWORD_TOO_SHORT) { Password.of("Ab1!") }
        assertCode(CommonErrorCode.PASSWORD_MISSING_UPPERCASE) { Password.of("abcdef1!") }
        assertCode(CommonErrorCode.PASSWORD_MISSING_LOWERCASE) { Password.of("ABCDEF1!") }
        assertCode(CommonErrorCode.PASSWORD_MISSING_DIGIT) { Password.of("Abcdefg!") }
        assertCode(CommonErrorCode.PASSWORD_MISSING_SPECIAL_CHARACTER) { Password.of("Abcdefg1") }
    }

    @Test
    fun `id`() {
        assertCode(CommonErrorCode.REQUIRED_FIELD) { ID.from("") }
        assertCode(CommonErrorCode.INVALID_ID) { ID.from("not-a-uuid") }
    }

    @Test
    fun `numbers and money`() {
        assertCode(CommonErrorCode.PERCENT_OUT_OF_RANGE) { Percent.of(BigDecimal("100.01")) }
        assertCode(CommonErrorCode.PERCENT_OUT_OF_RANGE) { Percent.of(BigDecimal("-1")) }
        assertCode(CommonErrorCode.NEGATIVE_QUANTITY) { Quantity.of("-1") }
        assertCode(CommonErrorCode.CURRENCY_MISMATCH) { Money.zero(Currency.BRL) + Money.zero(Currency.USD) }
        assertCode(CommonErrorCode.INVALID_EXCHANGE_RATE) { ExchangeRate(Currency.BRL, Currency.USD, BigDecimal.ZERO) }
        assertCode(CommonErrorCode.INVALID_EXCHANGE_RATE) { ExchangeRate(Currency.BRL, Currency.BRL, BigDecimal.ONE) }
        assertCode(CommonErrorCode.INVALID_STARS) { Stars.of(6) }
    }

    @Test
    fun `address`() {
        assertCode(CommonErrorCode.INVALID_LATITUDE) { Coordinates(91.0, 0.0) }
        assertCode(CommonErrorCode.INVALID_LONGITUDE) { Coordinates(0.0, 181.0) }
        assertCode(CommonErrorCode.INVALID_COUNTRY_ISO_CODE) { Country(Name.of("Brasil"), "br", "55") }
        assertCode(CommonErrorCode.INVALID_COUNTRY_PREFIX) { Country(Name.of("Brasil"), "BR", "") }
        assertCode(CommonErrorCode.REQUIRED_FIELD) { ZipCode(" ") }
    }

    @Test
    fun `time zone`() {
        assertCode(CommonErrorCode.REQUIRED_FIELD) { TimeZone.of("") }
        assertCode(CommonErrorCode.INVALID_TIME_ZONE) { TimeZone.of("Mars/Olympus") }
        assertCode(CommonErrorCode.INVALID_TIME_ZONE) { TimeZone.of("-03:00") }

        val saoPaulo = TimeZone.of("America/Sao_Paulo")
        val instant = Instant.parse("2026-12-06T01:30:00Z")
        assertEquals(LocalDate.parse("2026-12-05"), saoPaulo.dateOf(instant))
        assertEquals(LocalDate.parse("2026-12-06"), TimeZone.UTC.dateOf(instant))
        assertEquals(Instant.parse("2026-12-05T03:00:00Z"), saoPaulo.startOf(LocalDate.parse("2026-12-05")))
    }
}
