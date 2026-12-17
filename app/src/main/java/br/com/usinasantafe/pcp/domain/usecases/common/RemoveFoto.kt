package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.FlowVeiculo
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface RemoveFoto {
    suspend operator fun invoke(url: String, flowVeiculo: FlowVeiculo, flowApp: FlowApp, id: Int): Result<Unit>
}

class IRemoveFoto @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
): RemoveFoto {

    override suspend fun invoke(url: String, flowVeiculo: FlowVeiculo, flowApp: FlowApp, id: Int): Result<Unit> =
        call(getClassAndMethod()) {
            when(flowVeiculo) {
                FlowVeiculo.PROPRIO -> movEquipProprioRepository.removeFoto(url, flowApp, id).getOrThrow()
                FlowVeiculo.VISITANTE_TERCEIRO -> movEquipVisitTercRepository.removeFoto(url, flowApp, id).getOrThrow()
                FlowVeiculo.RESIDENCIA -> movEquipResidenciaRepository.removeFoto(url, flowApp, id).getOrThrow()
            }
        }

}