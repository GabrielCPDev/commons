package models

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure
import java.math.BigDecimal
import java.math.RoundingMode

@JvmInline
value class Percent private constructor(
    val value: BigDecimal
) {

    init {
        ensure(value >= BigDecimal.ZERO, CommonErrorCode.PERCENT_OUT_OF_RANGE) {
            "Percent cannot be negative"
        }
        ensure(value <= ONE_HUNDRED, CommonErrorCode.PERCENT_OUT_OF_RANGE) {
            "Percent cannot exceed 100"
        }
        ensure(value.scale() <= 2, CommonErrorCode.PERCENT_TOO_MANY_DECIMALS) {
            "Percent supports up to 2 decimal places"
        }
    }

    fun toFraction(): BigDecimal =
        value.divide(ONE_HUNDRED)

    fun isZero(): Boolean =
        value.compareTo(BigDecimal.ZERO) == 0

    fun isHundred(): Boolean =
        value.compareTo(ONE_HUNDRED) == 0

    override fun toString(): String =
        "${value.toPlainString()}%"

    companion object {

        private val ONE_HUNDRED = BigDecimal("100")

        fun of(value: BigDecimal): Percent =
            Percent(value.setScale(2, RoundingMode.HALF_UP))

        fun zero(): Percent =
            Percent(BigDecimal.ZERO.setScale(2))

        fun hundred(): Percent =
            Percent(ONE_HUNDRED.setScale(2))
    }
}
