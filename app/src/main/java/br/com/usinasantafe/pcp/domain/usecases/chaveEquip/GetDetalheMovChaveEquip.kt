package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.lib.RECEIPT
import br.com.usinasantafe.pcp.lib.REMOVE
import br.com.usinasantafe.pcp.presenter.model.DetalheChaveEquipModel
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

interface GetDetalheMovChaveEquip {
    suspend operator fun invoke(id: Int): Result<DetalheChaveEquipModel>
}

class IGetDetalheMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository,
    private val colabRepository: ColabRepository,
    private val equipRepository: EquipRepository
): GetDetalheMovChaveEquip {

    override suspend fun invoke(id: Int): Result<DetalheChaveEquipModel> =
        call(getClassAndMethod()) {
            val entity = movChaveEquipRepository.getById(id).getOrThrow()
            val nomeColab = colabRepository.getNomeByMatric(entity::matricColabMovChaveEquip.required()).getOrThrow()
            val descrEquip = equipRepository.getDescrById(entity::idEquipMovChaveEquip.required()).getOrThrow()
            DetalheChaveEquipModel(
                dthr = entity.dthrMovChaveEquip.dateToString(),
                tipoMov = when (entity::tipoMovChaveEquip.required()) {
                    TypeMovKey.REMOVE -> REMOVE
                    TypeMovKey.RECEIPT -> RECEIPT
                },
                equip = descrEquip,
                colab = "${entity::matricColabMovChaveEquip.required()} - $nomeColab",
                observ = entity.observMovChaveEquip
            )
        }

}
