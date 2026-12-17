package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import java.util.Date
import javax.inject.Inject

interface StartOutputMovEquipResidencia {
    suspend operator fun invoke(id: Int): EmptyResult
}

class IStartOutputMovEquipResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
) : StartOutputMovEquipResidencia {

    override suspend fun invoke(id: Int): EmptyResult =
        call(getClassAndMethod()) {
            val movEquipResidencia = movEquipResidenciaRepository.getById(id).getOrThrow()
            movEquipResidencia.observMovEquipResidencia = null
            movEquipResidencia.tipoMovEquipResidencia = TypeMovEquip.OUTPUT
            movEquipResidencia.dthrMovEquipResidencia = Date()
            movEquipResidencia.statusMovEquipForeignerResidencia = StatusForeigner.OUTSIDE
            movEquipResidenciaRepository.start(movEquipResidencia).getOrThrow()
        }

}
