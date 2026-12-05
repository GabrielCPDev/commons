package models.hating

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure

@JvmInline
value class Stars private constructor(
    val value: Int
) {
    init {
        ensure(value in 1..5, CommonErrorCode.INVALID_STARS) {
            "Rating stars must be between 1 and 5"
        }
    }

    companion object {
        fun of(value: Int): Stars = Stars(value)
    }
}
