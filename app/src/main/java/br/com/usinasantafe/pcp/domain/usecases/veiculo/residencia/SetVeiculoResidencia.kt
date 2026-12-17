package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetVeiculoResidencia {
    suspend operator fun invoke(
        veiculo: String,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class ISetVeiculoResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
    private val startProcessSendData: StartProcessSendData
) : SetVeiculoResidencia {

    override suspend fun invoke(
        veiculo: String,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            movEquipResidenciaRepository.setVeiculo(
                veiculo = veiculo,
                flowApp = flowApp,
                id = id
            ).getOrThrow()
            if (flowApp == FlowApp.CHANGE)
                startProcessSendData()
        }

}
