package models.useCases

import java.time.Clock

/** Use case sem entrada nem saída. O [clock] segue a mesma regra do [UseCase]. */
abstract class DefaultUseCase(protected val clock: Clock) {

    abstract suspend fun execute()
}
