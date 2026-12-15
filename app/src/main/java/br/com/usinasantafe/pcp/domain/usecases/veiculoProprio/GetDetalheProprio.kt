package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.presenter.model.DetalheProprioModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.INPUT
import br.com.usinasantafe.pcp.lib.OUTPUT
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

interface GetDetalheProprio {
    suspend operator fun invoke(
        id: Int
    ): Result<DetalheProprioModel>
}

class IGetDetalheProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository,
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository,
    private val equipRepository: EquipRepository,
    private val colabRepository: ColabRepository
) : GetDetalheProprio {

    override suspend fun invoke(
        id: Int
    ): Result<DetalheProprioModel> =
        call(getClassAndMethod()) {
            val mov = movEquipProprioRepository.getById(id).getOrThrow()
            val dthr = mov.dthrMovEquipProprio.dateToString()
            val tipoMov = if (mov.tipoMovEquipProprio!!.ordinal == 0) INPUT else OUTPUT
            val veiculo = equipRepository.getDescrById(mov.idEquipMovEquipProprio!!).getOrThrow()
            val equipSegList = movEquipProprioEquipSegRepository.list(FlowApp.CHANGE, mov.idMovEquipProprio!!).getOrThrow()
            var veicSeg = ""
            for (equipSeg in equipSegList) {
                val nroEquipSeg = equipRepository.getNroById(equipSeg.idEquip!!).getOrThrow()
                veicSeg += "$nroEquipSeg - "
            }
            val nome = colabRepository.getNomeByMatric(mov.matricColabMovEquipProprio!!).getOrThrow()
            val motorista = "${mov.matricColabMovEquipProprio!!} - $nome"
            val passagList = movEquipProprioPassagRepository.list(
                FlowApp.CHANGE,
                mov.idMovEquipProprio!!
            ).getOrThrow()
            var passageiro = ""
            for (passag in passagList) {
                val nomePassag = colabRepository.getNomeByMatric(passag.matricColab!!).getOrThrow()
                passageiro += "${passag.matricColab!!} - $nomePassag; "
            }

            val destino = "${mov.destinoMovEquipProprio}"
            val descrNotaFiscal =
                if (mov.notaFiscalMovEquipProprio == null) "" else mov.notaFiscalMovEquipProprio
            val notaFiscal = "$descrNotaFiscal"
            val observ =
                if (mov.observMovEquipProprio.isNullOrEmpty()) "" else mov.observMovEquipProprio
            DetalheProprioModel(
                dthr = dthr,
                tipoMov = tipoMov,
                veiculo = veiculo,
                veiculoSec = veicSeg,
                motorista = motorista,
                passageiro = passageiro,
                destino = destino,
                notaFiscal = notaFiscal,
                observ = observ
            )
        }

}
