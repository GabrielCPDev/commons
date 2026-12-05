package models.useCases

import java.time.Clock

/**
 * Use case com entrada e saída.
 *
 * O [clock] é OBRIGATÓRIO em todo use case: é a única fonte de "agora" do domínio (datas da
 * entidade, expiração, revogação). Em produção é o relógio do sistema em UTC; no teste, um
 * relógio fixo.
 *
 * O clock NÃO carrega o fuso de quem pediu: o use case é criado uma vez, na subida. O fuso
 * vem por requisição, no comando ([models.TimeZone]), e só onde a regra depende de data local
 * ("fim do dia", "hoje", dia da semana).
 */
abstract class UseCase<IN, OUT>(protected val clock: Clock) {

    abstract suspend fun execute(input: IN): OUT
}
