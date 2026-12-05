package models.useCases

import kotlinx.coroutines.test.runTest
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import kotlin.test.Test
import kotlin.test.assertEquals

class UseCaseClockTest {

    private val fixed = Clock.fixed(Instant.parse("2026-12-05T12:00:00Z"), ZoneOffset.UTC)

    private class Now(clock: Clock) : OutputUseCase<Instant>(clock) {
        override suspend fun execute(): Instant = clock.instant()
    }

    private class AddDays(clock: Clock) : UseCase<Long, Instant>(clock) {
        override suspend fun execute(input: Long): Instant = clock.instant().plusSeconds(input * 86_400)
    }

    @Test
    fun `use cases read now from the injected clock`() = runTest {
        assertEquals(Instant.parse("2026-12-05T12:00:00Z"), Now(fixed).execute())
        assertEquals(Instant.parse("2026-12-07T12:00:00Z"), AddDays(fixed).execute(2))
    }
}
