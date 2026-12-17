package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckSendMovProprio {
    suspend operator fun invoke(): Result<Boolean>
}

class ICheckSendMovProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository
): CheckSendMovProprio {

    override suspend fun invoke(): Result<Boolean> =
        call(getClassAndMethod()) {
            movEquipProprioRepository.hasSend().getOrThrow()
        }

}
