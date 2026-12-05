package models.useCases

import java.time.Clock

/** Use case só com entrada. O [clock] segue a mesma regra do [UseCase]. */
abstract class InputUseCase<IN>(protected val clock: Clock) {

    abstract suspend fun execute(input: IN)
}
