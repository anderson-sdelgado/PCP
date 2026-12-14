package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.lib.RECEIPT
import br.com.usinasantafe.pcp.lib.REMOVE
import br.com.usinasantafe.pcp.presenter.model.DetalheChaveModel
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import br.com.usinasantafe.pcp.utils.resultFailure
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

interface GetDetalheMovChave {
    suspend operator fun invoke(id: Int): Result<DetalheChaveModel>
}

class IGetDetalheMovChave @Inject constructor(
    private val movChaveRepository: MovChaveRepository,
    private val colabRepository: ColabRepository,
    private val getDescrFullChave: GetDescrFullChave
): GetDetalheMovChave {

    override suspend fun invoke(id: Int): Result<DetalheChaveModel> =
        call(getClassAndMethod()) {
            val entity = movChaveRepository.getById(id).getOrThrow()
            val nomeColab = colabRepository.getNomeByMatric(entity::matricColabMovChave.required()).getOrThrow()
            val descrFullChave = getDescrFullChave(entity::idChaveMovChave.required()).getOrThrow()
            DetalheChaveModel(
                dthr = entity.dthrMovChave.dateToString(),
                tipoMov = when (entity::tipoMovChave.required()) {
                    TypeMovKey.REMOVE -> REMOVE
                    TypeMovKey.RECEIPT -> RECEIPT
                },
                chave = descrFullChave,
                colab = "${entity.matricColabMovChave} - $nomeColab",
                observ = entity.observMovChave
            )
        }

}