package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.presenter.model.ControleChaveModel
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

interface GetMovChaveInsideList {
    suspend operator fun invoke(): Result<List<ControleChaveModel>>
}

class IGetMovChaveInsideList @Inject constructor(
    private val movChaveRepository: MovChaveRepository,
    private val colabRepository: ColabRepository,
    private val getDescrFullChave: GetDescrFullChave,
) : GetMovChaveInsideList {

    override suspend fun invoke(): Result<List<ControleChaveModel>> =
        call(getClassAndMethod()) {
            movChaveRepository.listInside().getOrThrow().map {
                val nomeColab = colabRepository.getNomeByMatric(it::matricColabMovChave.required()).getOrThrow()
                val descrFullChave = getDescrFullChave(it::idChaveMovChave.required()).getOrThrow()
                ControleChaveModel(
                    id = it::idMovChave.required(),
                    dthr = it.dthrMovChave.dateToString(),
                    chave = descrFullChave,
                    colab = "${it::matricColabMovChave.required()} - $nomeColab"
                )
            }

    }

}