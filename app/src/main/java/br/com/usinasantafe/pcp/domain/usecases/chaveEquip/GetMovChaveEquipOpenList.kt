package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.lib.RECEIPT
import br.com.usinasantafe.pcp.lib.REMOVE
import br.com.usinasantafe.pcp.presenter.model.ControleChaveEquipModel
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.required
import java.util.Locale
import javax.inject.Inject

interface GetMovChaveEquipOpenList {
    suspend operator fun invoke(): Result<List<ControleChaveEquipModel>>
}

class IGetMovChaveEquipOpenList @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository,
    private val colabRepository: ColabRepository,
    private val equipRepository: EquipRepository
): GetMovChaveEquipOpenList {

    override suspend fun invoke(): Result<List<ControleChaveEquipModel>> =
        call(getClassAndMethod()) {
            movChaveEquipRepository.listOpen().getOrThrow().map {
                val nomeColab = colabRepository.getNomeByMatric(it::matricColabMovChaveEquip.required()).getOrThrow()
                val descrEquip = equipRepository.getDescrById(it::idEquipMovChaveEquip.required()).getOrThrow()
                ControleChaveEquipModel(
                    id = it::idMovChaveEquip.required(),
                    dthr = it.dthrMovChaveEquip.dateToString(),
                    tipoMov = when (it::tipoMovChaveEquip.required()) {
                        TypeMovKey.REMOVE -> REMOVE
                        TypeMovKey.RECEIPT -> RECEIPT
                    },
                    equip = descrEquip,
                    colab = "${it::matricColabMovChaveEquip.required()} - $nomeColab"
                )
            }
        }

}
