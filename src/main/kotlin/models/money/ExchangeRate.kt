package models.money

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure
import java.math.BigDecimal

data class ExchangeRate(
    val from: Currency,
    val to: Currency,
    val rate: BigDecimal
) {
    init {
        ensure(rate > BigDecimal.ZERO, CommonErrorCode.INVALID_EXCHANGE_RATE) { "Exchange rate must be positive" }
        ensure(from != to, CommonErrorCode.INVALID_EXCHANGE_RATE) { "Exchange rate currencies must be different" }
    }
}
