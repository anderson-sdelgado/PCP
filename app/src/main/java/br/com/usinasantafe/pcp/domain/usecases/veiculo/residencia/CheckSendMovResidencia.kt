package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckSendMovResidencia {
    suspend operator fun invoke(): Result<Boolean>
}

class ICheckSendMovResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
): CheckSendMovResidencia {

    override suspend fun invoke(): Result<Boolean> =
        call(getClassAndMethod()) {
            movEquipResidenciaRepository.hasSend().getOrThrow()
        }

}
