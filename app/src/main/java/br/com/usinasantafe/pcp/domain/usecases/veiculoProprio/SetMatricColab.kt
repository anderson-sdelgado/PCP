package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeOcupante
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetMatricColab {
    suspend operator fun invoke(
        matricColab: String,
        flowApp: FlowApp,
        typeOcupante: TypeOcupante,
        id: Int
    ): EmptyResult
}

class ISetMatricColab @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository,
    private val startProcessSendData: StartProcessSendData
) : SetMatricColab {

    override suspend fun invoke(
        matricColab: String,
        flowApp: FlowApp,
        typeOcupante: TypeOcupante,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            when (typeOcupante) {
                TypeOcupante.MOTORISTA -> {
                    movEquipProprioRepository.setMatricColab(
                        matricColab = matricColab.toInt(),
                        flowApp = flowApp,
                        id = id
                    ).getOrThrow()
                }

                TypeOcupante.PASSAGEIRO -> {
                    movEquipProprioPassagRepository.add(
                        matricColab = matricColab.toInt(),
                        flowApp = flowApp,
                        id = id
                    ).getOrThrow()
                    if (flowApp == FlowApp.CHANGE) {
                        movEquipProprioRepository.setSend(id).getOrThrow()
                    }
                }
            }
            if (flowApp == FlowApp.CHANGE) {
                startProcessSendData()
            }
        }

}
