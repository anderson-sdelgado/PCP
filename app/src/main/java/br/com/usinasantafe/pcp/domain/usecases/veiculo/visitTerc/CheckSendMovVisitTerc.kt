package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckSendMovVisitTerc {
    suspend operator fun invoke(): Result<Boolean>
}

class ICheckSendMovVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository
): CheckSendMovVisitTerc {

    override suspend fun invoke(): Result<Boolean> =
        call(getClassAndMethod()) {
            movEquipVisitTercRepository.hasSend().getOrThrow()
        }

}
