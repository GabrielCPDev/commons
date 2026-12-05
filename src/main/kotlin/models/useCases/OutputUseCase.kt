package models.useCases

import java.time.Clock

/** Use case só com saída. O [clock] segue a mesma regra do [UseCase]. */
abstract class OutputUseCase<OUT>(protected val clock: Clock) {

    abstract suspend fun execute(): OUT
}
