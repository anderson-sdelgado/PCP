package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetPlacaResidencia {
    suspend operator fun invoke(
        placa: String,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class ISetPlacaResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
    private val startProcessSendData: StartProcessSendData
) : SetPlacaResidencia {

    override suspend fun invoke(
        placa: String,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            movEquipResidenciaRepository.setPlaca(
                placa = placa,
                flowApp = flowApp,
                id = id
            ).getOrThrow()
            if (flowApp == FlowApp.CHANGE)
                startProcessSendData()
        }

}
