package web

import exceptions.CommonErrorCode
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ResponseTest {

    @Test
    fun `success carries data and no error`() {
        val ok = Response.ok("x")
        assertTrue(ok.success)
        assertEquals(200, ok.status)
        assertEquals("x", ok.data)
        assertNull(ok.error)

        assertEquals(201, Response.created(1).status)
        assertNull(Response.empty().data)
    }

    @Test
    fun `failure carries code, status and fields but no data`() {
        val failure = Response.failure(CommonErrorCode.VALIDATION_ERROR, "Invalid fields: email", mapOf("email" to "INVALID_EMAIL"))
        assertFalse(failure.success)
        assertEquals(400, failure.status)
        assertNull(failure.data)
        assertEquals(ApiError("VALIDATION_ERROR", "Invalid fields: email", mapOf("email" to "INVALID_EMAIL")), failure.error)
    }
}
