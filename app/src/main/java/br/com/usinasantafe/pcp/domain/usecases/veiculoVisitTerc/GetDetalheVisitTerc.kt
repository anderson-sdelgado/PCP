package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.presenter.model.DetalheVisitTercModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import java.text.SimpleDateFormat
import java.util.Locale
import javax.inject.Inject

interface GetDetalheVisitTerc {
    suspend operator fun invoke(
        id: Int
    ): Result<DetalheVisitTercModel>
}

class IGetDetalheVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
    private val getMotoristaVisitTerc: GetMotoristaVisitTerc,
) : GetDetalheVisitTerc {

    override suspend fun invoke(
        id: Int
    ): Result<DetalheVisitTercModel> =
        call(getClassAndMethod()) {
            val mov = movEquipVisitTercRepository.getById(id).getOrThrow()
            val dthr = SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                Locale("pt", "BR")
            ).format(mov.dthrMovEquipVisitTerc)
            val tipoMov = if (mov.tipoMovEquipVisitTerc!!.ordinal == 0) "ENTRADA" else "SAÍDA"
            val veiculo = "${mov.veiculoMovEquipVisitTerc}"
            val placa = "${mov.placaMovEquipVisitTerc}"
            val tipoVisitTerc = when (mov.tipoVisitTercMovEquipVisitTerc!!) {
                TypeVisitTerc.VISITANTE -> "VISITANTE"
                TypeVisitTerc.TERCEIRO -> "TERCEIRO"
            }
            val motorista = getMotoristaVisitTerc(
                mov.tipoVisitTercMovEquipVisitTerc!!,
                mov.idVisitTercMovEquipVisitTerc!!
            ).getOrThrow()
            val passagList = movEquipVisitTercPassagRepository.list(
                FlowApp.CHANGE,
                mov.idMovEquipVisitTerc!!
            ).getOrThrow()
            var passageiro = ""
            for (passag in passagList) {
                val motoristaPassag = getMotoristaVisitTerc(
                    mov.tipoVisitTercMovEquipVisitTerc!!,
                    passag.idVisitTerc!!
                ).getOrThrow()
                if(passageiro != ""){
                    passageiro += " "
                }
                passageiro += "$motoristaPassag;"
            }
            val destino =
                if (mov.destinoMovEquipVisitTerc.isNullOrEmpty()) "" else mov.destinoMovEquipVisitTerc
            val observ =
                if (mov.observMovEquipVisitTerc.isNullOrEmpty()) "" else mov.observMovEquipVisitTerc
            DetalheVisitTercModel(
                dthr = dthr,
                tipoMov = tipoMov,
                veiculo = veiculo,
                placa = placa,
                motorista = motorista,
                passageiro = passageiro,
                destino = destino,
                observ = observ,
                tipoVisitTerc = tipoVisitTerc
            )
        }

}
