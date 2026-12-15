package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.INPUT
import br.com.usinasantafe.pcp.lib.OUTPUT
import br.com.usinasantafe.pcp.presenter.model.MovEquipResidenciaModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

interface GetMovEquipResidenciaOpenList {
    suspend operator fun invoke(): Result<List<MovEquipResidenciaModel>>
}

class IGetMovEquipResidenciaOpenList @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
): GetMovEquipResidenciaOpenList {

    override suspend fun invoke(): Result<List<MovEquipResidenciaModel>> =
        call(getClassAndMethod()) {
            val list = movEquipResidenciaRepository.listOpen().getOrThrow()
            list.map {
                MovEquipResidenciaModel(
                    id = it.idMovEquipResidencia!!,
                    dthr = it.dthrMovEquipResidencia.dateToString(),
                    veiculo = it.veiculoMovEquipResidencia!!,
                    placa = it.placaMovEquipResidencia!!,
                    motorista = it.motoristaMovEquipResidencia!!,
                    tipoMov = if (it.tipoMovEquipResidencia == TypeMovEquip.INPUT) INPUT else OUTPUT,
                )
            }
        }

}
