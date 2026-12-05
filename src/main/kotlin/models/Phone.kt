package models

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure

@JvmInline
value class Phone private constructor(val value: String) {

    init {
        ensure(value.isNotBlank(), CommonErrorCode.REQUIRED_FIELD) { "Phone cannot be blank" }
    }

    companion object {
        fun of(raw: String): Phone {
            val normalized = raw.trim()
            return Phone(normalized)
        }
    }

    override fun toString(): String = value
}
