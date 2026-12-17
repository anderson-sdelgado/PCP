package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.FlowVeiculo
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface AddFoto {
    suspend operator fun invoke(url: String, flowVeiculo: FlowVeiculo, flowApp: FlowApp, id: Int): Result<Unit>
}

class IAddFoto @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
): AddFoto {

    override suspend fun invoke(url: String, flowVeiculo: FlowVeiculo, flowApp: FlowApp, id: Int): Result<Unit> =
        call(getClassAndMethod()) {
            when(flowVeiculo) {
                FlowVeiculo.PROPRIO -> movEquipProprioRepository.addFoto(url, flowApp, id).getOrThrow()
                FlowVeiculo.VISITANTE_TERCEIRO -> movEquipVisitTercRepository.addFoto(url, flowApp, id).getOrThrow()
                FlowVeiculo.RESIDENCIA -> movEquipResidenciaRepository.addFoto(url, flowApp, id).getOrThrow()
            }
        }

}