package models

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure
import java.security.SecureRandom
import java.util.regex.Pattern

@JvmInline
value class Password private constructor(val value: String) {

    companion object {
        private const val MIN_LENGTH = 8
        private val UPPERCASE = Pattern.compile("[A-Z]")
        private val LOWERCASE = Pattern.compile("[a-z]")
        private val DIGIT = Pattern.compile("[0-9]")
        private val SPECIAL = Pattern.compile("[^a-zA-Z0-9]")

        private const val CHAR_UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
        private const val CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz"
        private const val CHAR_DIGIT = "0123456789"
        private const val CHAR_SPECIAL = "!@#$%^&*()-_"

        fun of(password: String): Password {
            validate(password)
            return Password(password)
        }

        private fun validate(password: String) {
            ensure(password.length >= MIN_LENGTH, CommonErrorCode.PASSWORD_TOO_SHORT) { "Password must have at least $MIN_LENGTH characters" }
            ensure(UPPERCASE.matcher(password).find(), CommonErrorCode.PASSWORD_MISSING_UPPERCASE) { "Password must contain at least one uppercase letter" }
            ensure(LOWERCASE.matcher(password).find(), CommonErrorCode.PASSWORD_MISSING_LOWERCASE) { "Password must contain at least one lowercase letter" }
            ensure(DIGIT.matcher(password).find(), CommonErrorCode.PASSWORD_MISSING_DIGIT) { "Password must contain at least one digit" }
            ensure(SPECIAL.matcher(password).find(), CommonErrorCode.PASSWORD_MISSING_SPECIAL_CHARACTER) { "Password must contain at least one special character" }
        }

        fun fromHash(hash: String): Password = Password(hash)

        fun generate(length: Int = MIN_LENGTH): Password {
            val random = SecureRandom()

            val passwordChars = mutableListOf(
                CHAR_UPPER[random.nextInt(CHAR_UPPER.length)],
                CHAR_LOWER[random.nextInt(CHAR_LOWER.length)],
                CHAR_DIGIT[random.nextInt(CHAR_DIGIT.length)],
                CHAR_SPECIAL[random.nextInt(CHAR_SPECIAL.length)]
            )

            val allChars = CHAR_UPPER + CHAR_LOWER + CHAR_DIGIT + CHAR_SPECIAL
            repeat(length - 4) {
                passwordChars.add(allChars[random.nextInt(allChars.length)])
            }

            passwordChars.shuffle(random)

            return Password(passwordChars.joinToString(""))
        }
    }

    override fun toString(): String = "********"
}
