package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.lib.INPUT
import br.com.usinasantafe.pcp.lib.OUTPUT
import br.com.usinasantafe.pcp.presenter.model.MovEquipProprioModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

interface GetMovEquipProprioOpenList {
    suspend operator fun invoke(): Result<List<MovEquipProprioModel>>
}

class IGetMovEquipProprioOpenList @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val equipRepository: EquipRepository,
    private val colabRepository: ColabRepository
): GetMovEquipProprioOpenList {

    override suspend fun invoke(): Result<List<MovEquipProprioModel>> =
        call(getClassAndMethod()) {
            val list = movEquipProprioRepository.listOpen().getOrThrow()
            list.map {
                val descrEquip = equipRepository.getDescrById(it.idEquipMovEquipProprio!!).getOrThrow()
                val nomeColab = colabRepository.getNomeByMatric(it.matricColabMovEquipProprio!!).getOrThrow()
                MovEquipProprioModel(
                    id = it.idMovEquipProprio!!,
                    dthr = it.dthrMovEquipProprio.dateToString(),
                    typeMov = if (it.tipoMovEquipProprio == TypeMovEquip.INPUT) INPUT else OUTPUT,
                    equip = descrEquip,
                    colab = "${it.matricColabMovEquipProprio!!} - $nomeColab"
                )
            }
        }

}
