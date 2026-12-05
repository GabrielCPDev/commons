package models.address

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure

@JvmInline
value class ZipCode(val value: String) {
    init {
        ensure(value.isNotBlank(), CommonErrorCode.REQUIRED_FIELD) { "Zip code cannot be empty" }
    }

    fun normalized() = value.replace(Regex("[^A-Za-z0-9]"), "")
}
