package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface CloseAllMov {
    suspend operator fun invoke(): EmptyResult
}

class ICloseAllMov @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
    private val movChaveRepository: MovChaveRepository,
    private val movChaveEquipRepository: MovChaveEquipRepository
): CloseAllMov {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val movEquipProprioList = movEquipProprioRepository.listOpen().getOrThrow()
            for(movEquipProprio in movEquipProprioList){
                movEquipProprioRepository.setClose(movEquipProprio::idMovEquipProprio.required()).getOrThrow()
            }
            val movEquipVisitTercList = movEquipVisitTercRepository.listOpen().getOrThrow()
            for(movEquipVisitTerc in movEquipVisitTercList){
                movEquipVisitTercRepository.setClose(movEquipVisitTerc::idMovEquipVisitTerc.required()).getOrThrow()
            }
            val movEquipResidenciaList = movEquipResidenciaRepository.listOpen().getOrThrow()
            for(movEquipResidencia in movEquipResidenciaList){
                movEquipResidenciaRepository.setClose(movEquipResidencia::idMovEquipResidencia.required()).getOrThrow()
            }
            val movChaveList = movChaveRepository.listOpen().getOrThrow()
            for(movChave in movChaveList){
                movChaveRepository.setClose(movChave::idMovChave.required()).getOrThrow()
            }
            val movChaveEquipList = movChaveEquipRepository.listOpen().getOrThrow()
            for(movChaveEquip in movChaveEquipList){
                movChaveEquipRepository.setClose(movChaveEquip::idMovChaveEquip.required()).getOrThrow()
            }
        }

}
