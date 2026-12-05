package models

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure

class Name private constructor(val value: String) {

    val shortValue: String
        get() = buildShortValue()

    init {
        ensure(value.isNotBlank(), CommonErrorCode.REQUIRED_FIELD) { "Name cannot be empty" }
        ensure(value.length >= 3, CommonErrorCode.NAME_TOO_SHORT) { "Name must have at least 3 characters" }
        ensure(value.length <= 255, CommonErrorCode.NAME_TOO_LONG) { "Name cannot exceed 255 characters" }
    }

    private fun buildShortValue(): String {
        val parts = value.trim()
            .split("\\s+".toRegex())
            .filter { it.isNotBlank() }

        if (parts.size == 1) return parts.first()

        val firstName = parts.first()
        val middleNames = parts.drop(1).dropLast(1)
        val lastName = parts.last()

        val middleInitials = middleNames.joinToString(" ") {
            "${it.first().uppercaseChar()}."
        }

        val lastInitial = "${lastName.first().uppercaseChar()}."

        return when {
            middleNames.isEmpty() ->
                "$firstName $lastInitial"

            else ->
                "$firstName $middleInitials $lastInitial"
        }.replace("\\s+".toRegex(), " ").trim()
    }

    companion object {
        fun of(value: String): Name = Name(value)
    }

    override fun toString(): String = value
}
