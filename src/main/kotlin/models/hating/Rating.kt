package models.hating

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure
import java.math.BigDecimal
import java.math.RoundingMode

@ConsistentCopyVisibility
data class Rating private constructor(
    val totalReviews: Int,
    val totalStars: Int
) {

    init {
        ensure(totalReviews >= 0, CommonErrorCode.INVALID_RATING) { "Total reviews cannot be negative" }
        ensure(totalStars >= 0, CommonErrorCode.INVALID_RATING) { "Total stars cannot be negative" }
        ensure(totalReviews == 0 || totalStars >= totalReviews, CommonErrorCode.INVALID_RATING) { "Invalid rating state" }
    }

    fun add(stars: Stars): Rating =
        Rating(
            totalReviews = totalReviews + 1,
            totalStars = totalStars + stars.value
        )

    fun average(): BigDecimal =
        if (totalReviews == 0)
            BigDecimal.ZERO
        else
            BigDecimal(totalStars)
                .divide(BigDecimal(totalReviews), 2, RoundingMode.HALF_UP)

    companion object {
        fun initial(): Rating =
            Rating(
                totalReviews = 0,
                totalStars = 0
            )

        fun reconstruct(
            totalReviews: Int,
            totalStars: Int
        ): Rating =
            Rating(totalReviews, totalStars)
    }
}
