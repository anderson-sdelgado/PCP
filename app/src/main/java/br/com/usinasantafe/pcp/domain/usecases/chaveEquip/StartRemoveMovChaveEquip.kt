package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import java.util.Date
import javax.inject.Inject

interface StartRemoveMovChaveEquip {
    suspend operator fun invoke(id: Int): EmptyResult
}

class IStartRemoveMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository
): StartRemoveMovChaveEquip {

    override suspend fun invoke(id: Int): EmptyResult =
        call(getClassAndMethod()) {
            val movChaveEquip = movChaveEquipRepository.getById(id).getOrThrow()
            movChaveEquip.observMovChaveEquip = null
            movChaveEquip.tipoMovChaveEquip = TypeMovKey.REMOVE
            movChaveEquip.dthrMovChaveEquip = Date()
            movChaveEquip.statusForeignerMovChaveEquip = StatusForeigner.OUTSIDE
            movChaveEquipRepository.start(movChaveEquip).getOrThrow()
        }

}
