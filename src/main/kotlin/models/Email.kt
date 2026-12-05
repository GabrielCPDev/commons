package models

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure

@JvmInline
value class Email private constructor(val value: String) {
    init {
        ensure(value.isNotBlank(), CommonErrorCode.REQUIRED_FIELD) { "Email cannot be blank" }
        ensure(Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$").matches(value), CommonErrorCode.INVALID_EMAIL) { "Invalid email format" }
    }

    companion object {
        fun of(value: String): Email = Email(value.lowercase())
    }

    override fun toString(): String = value
}
