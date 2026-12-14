package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.presenter.model.ControleChaveModel
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface GetMovChaveOpenList {
    suspend operator fun invoke(): Result<List<ControleChaveModel>>
}

class IGetMovChaveOpenList @Inject constructor(
    private val movChaveRepository: MovChaveRepository,
    private val colabRepository: ColabRepository,
    private val getDescrFullChave: GetDescrFullChave,
): GetMovChaveOpenList {

    override suspend fun invoke(): Result<List<ControleChaveModel>> =
        call(getClassAndMethod()) {
            movChaveRepository.listOpen().getOrThrow().map {
                val nomeColab = colabRepository.getNomeByMatric(it::matricColabMovChave.required()).getOrThrow()
                val descrFullChave = getDescrFullChave(it::idChaveMovChave.required()).getOrThrow()
                ControleChaveModel(
                    id = it::idMovChave.required(),
                    dthr = it.dthrMovChave.dateToString(),
                    tipoMov = when (it::tipoMovChave.required()) {
                        TypeMovKey.REMOVE -> "RETIRADA"
                        TypeMovKey.RECEIPT -> "DEVOLUÇÃO"
                    },
                    chave = descrFullChave,
                    colab = "${it::matricColabMovChave.required()} - $nomeColab"
                )
            }
        }

}
