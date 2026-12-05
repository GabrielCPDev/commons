package exceptions

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class ExceptionsTest {

    private enum class SampleErrorCode(override val httpStatus: Int) : ErrorCode {
        SAMPLE_NOT_FOUND(404),
        SAMPLE_CONFLICT(409);

        override val code: String get() = name
    }

    private class SampleConflictException : BaseException(SampleErrorCode.SAMPLE_CONFLICT, "Sample conflict")

    @Test
    fun `domain exception carries code and status`() {
        val ex = SampleConflictException()
        assertEquals("SAMPLE_CONFLICT", ex.code.code)
        assertEquals(409, ex.code.httpStatus)
        assertEquals("Sample conflict", ex.message)
    }

    @Test
    fun `not found accepts a module code only when it is 404`() {
        assertEquals(CommonErrorCode.NOT_FOUND, ResourceNotFoundException("Credential", "42").code)
        assertEquals(SampleErrorCode.SAMPLE_NOT_FOUND, ResourceNotFoundException("Sample", 1, SampleErrorCode.SAMPLE_NOT_FOUND).code)
        assertFailsWith<IllegalArgumentException> { ResourceNotFoundException("Sample", 1, SampleErrorCode.SAMPLE_CONFLICT) }
    }

    @Test
    fun `field errors keep the first error per field and throw all at once`() {
        val errors = FieldErrors()
        errors.requireFilled("name", " ")
        errors.add("name", CommonErrorCode.NAME_TOO_SHORT)
        errors.validate("email") { throw InvalidValueException(CommonErrorCode.INVALID_EMAIL, "bad") }
        errors.validate("age") { require(false) { "plain require" } }
        errors.validate("other", SampleErrorCode.SAMPLE_CONFLICT) { throw InvalidValueException(CommonErrorCode.INVALID_EMAIL, "bad") }

        val ex = assertFailsWith<FieldValidationException> { errors.throwIfAny() }
        assertEquals(CommonErrorCode.VALIDATION_ERROR, ex.code)
        assertEquals(
            mapOf(
                "name" to CommonErrorCode.REQUIRED_FIELD,
                "email" to CommonErrorCode.INVALID_EMAIL,
                "age" to CommonErrorCode.INVALID_FIELD,
                "other" to SampleErrorCode.SAMPLE_CONFLICT,
            ),
            ex.fields,
        )
    }

    @Test
    fun `no errors means nothing is thrown`() {
        val errors = FieldErrors()
        errors.requireFilled("name", "Ana")
        assertTrue(errors.isEmpty)
        errors.throwIfAny()
    }

    @Test
    fun `invalid value is still an IllegalArgumentException`() {
        val ex: IllegalArgumentException = InvalidValueException(CommonErrorCode.INVALID_EMAIL, "bad")
        assertEquals(CommonErrorCode.INVALID_EMAIL, InvalidValueException.codeOf(ex, CommonErrorCode.INVALID_FIELD))
        assertEquals(CommonErrorCode.INVALID_FIELD, InvalidValueException.codeOf(IllegalArgumentException("x"), CommonErrorCode.INVALID_FIELD))
    }

    @Test
    fun `common codes are unique and have error statuses`() {
        val codes = CommonErrorCode.entries.map { it.code }
        assertEquals(codes.size, codes.toSet().size)
        CommonErrorCode.entries.forEach { assertTrue(it.httpStatus in 400..599, "${it.code}: ${it.httpStatus}") }
    }
}
