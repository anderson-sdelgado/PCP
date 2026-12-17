package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeEquip
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetIdEquipProprio {
    suspend operator fun invoke(
        nroEquip: String,
        flowApp: FlowApp,
        typeEquip: TypeEquip,
        id: Int
    ): EmptyResult
}

class ISetIdEquipProprio @Inject constructor(
    private val equipRepository: EquipRepository,
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository,
    private val startProcessSendData: StartProcessSendData
) : SetIdEquipProprio {

    override suspend fun invoke(
        nroEquip: String,
        flowApp: FlowApp,
        typeEquip: TypeEquip,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            val idEquip = equipRepository.getIdByNro(
                nroEquip.toLong()
            ).getOrThrow()
            when (typeEquip) {
                TypeEquip.VEICULO -> {
                    movEquipProprioRepository.setIdEquip(
                        idEquip = idEquip,
                        flowApp = flowApp,
                        id = id
                    ).getOrThrow()
                }

                TypeEquip.VEICULOSEG -> {
                    movEquipProprioEquipSegRepository.add(
                        idEquip = idEquip,
                        flowApp = flowApp,
                        id = id
                    ).getOrThrow()
                    if(flowApp == FlowApp.CHANGE) {
                        movEquipProprioRepository.setSend(id).getOrThrow()
                    }
                }
            }
            if(flowApp == FlowApp.CHANGE){
                startProcessSendData()
            }
        }

}
