package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.FlowVeiculo
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface ListFoto {
    suspend operator fun invoke(flowVeiculo: FlowVeiculo, flowApp: FlowApp, id: Int): Result<List<String>>
}

class IListFoto @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
): ListFoto {

    override suspend fun invoke(flowVeiculo: FlowVeiculo, flowApp: FlowApp, id: Int): Result<List<String>> =
        call(getClassAndMethod()) {
            when(flowVeiculo){
                FlowVeiculo.PROPRIO -> movEquipProprioRepository.listFoto(flowApp, id).getOrThrow()
                FlowVeiculo.VISITANTE_TERCEIRO -> movEquipVisitTercRepository.listFoto(flowApp, id).getOrThrow()
                FlowVeiculo.RESIDENCIA -> movEquipResidenciaRepository.listFoto(flowApp, id).getOrThrow()
            }
        }

}