package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.INPUT
import br.com.usinasantafe.pcp.lib.OUTPUT
import br.com.usinasantafe.pcp.presenter.model.DetalheResidenciaModel
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

interface GetDetalheResidencia {
    suspend operator fun invoke(
        id: Int
    ): Result<DetalheResidenciaModel>
}

class IGetDetalheResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
) : GetDetalheResidencia {

    override suspend fun invoke(
        id: Int
    ): Result<DetalheResidenciaModel> =
        call(getClassAndMethod()) {
            val mov = movEquipResidenciaRepository.getById(id).getOrThrow()
            val dthr = mov.dthrMovEquipResidencia.dateToString()
            val tipoMov = if (mov.tipoMovEquipResidencia!!.ordinal == 0) INPUT else OUTPUT
            DetalheResidenciaModel(
                id = id,
                dthr = dthr,
                tipoMov = tipoMov,
                veiculo = mov.veiculoMovEquipResidencia!!,
                placa = mov.placaMovEquipResidencia!!,
                motorista = mov.motoristaMovEquipResidencia!!,
                observ = mov.observMovEquipResidencia
            )
        }

}
