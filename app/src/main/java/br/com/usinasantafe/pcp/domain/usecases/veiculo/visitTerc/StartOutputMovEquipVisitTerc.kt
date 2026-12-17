package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import java.util.Date
import javax.inject.Inject

interface StartOutputMovEquipVisitTerc {
    suspend operator fun invoke(id: Int): EmptyResult
}

class IStartOutputMovEquipVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
) : StartOutputMovEquipVisitTerc {

    override suspend fun invoke(id: Int): EmptyResult =
        call(getClassAndMethod()) {
            val movEquipVisitTerc = movEquipVisitTercRepository.getById(id).getOrThrow()
            movEquipVisitTerc.observMovEquipVisitTerc = null
            movEquipVisitTerc.tipoMovEquipVisitTerc = TypeMovEquip.OUTPUT
            movEquipVisitTerc.dthrMovEquipVisitTerc = Date()
            movEquipVisitTerc.destinoMovEquipVisitTerc = null
            movEquipVisitTerc.statusMovEquipForeignerVisitTerc = StatusForeigner.OUTSIDE
            movEquipVisitTercRepository.start(movEquipVisitTerc).getOrThrow()
            val passagList = movEquipVisitTercPassagRepository.list(FlowApp.CHANGE, id).getOrThrow()
            for (passag in passagList) {
                movEquipVisitTercPassagRepository.add(passag::idVisitTerc.required(), FlowApp.ADD).getOrThrow()
            }
        }

}
