package models

import exceptions.CommonErrorCode
import exceptions.InvalidValueException
import exceptions.InvalidValueException.Companion.ensure
import java.util.UUID

data class ID(val value: UUID) {

    constructor(value: String) : this(parse(value))

    override fun toString(): String {
        return value.toString()
    }
    companion object {
        private fun parse(value: String): UUID {
            ensure(value.isNotBlank(), CommonErrorCode.REQUIRED_FIELD) { "ID cannot be blank" }
            return try {
                UUID.fromString(value)
            } catch (e: IllegalArgumentException) {
                throw InvalidValueException(CommonErrorCode.INVALID_ID, "Invalid ID: $value")
            }
        }

        fun generate(): ID = ID(UUID.randomUUID())
        fun from(id: String): ID = ID(id)
        fun from(id: UUID): ID = ID(id)
    }
}
