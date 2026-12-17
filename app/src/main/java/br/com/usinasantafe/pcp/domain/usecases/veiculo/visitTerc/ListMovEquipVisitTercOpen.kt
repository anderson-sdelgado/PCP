package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.presenter.model.MovEquipVisitTercModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface ListMovEquipVisitTercOpen {
    suspend operator fun invoke(): Result<List<MovEquipVisitTercModel>>
}

class IListMovEquipVisitTercOpen @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val getMotoristaVisitTerc: GetMotoristaVisitTerc
) : ListMovEquipVisitTercOpen {

    override suspend fun invoke(): Result<List<MovEquipVisitTercModel>> =
        call(getClassAndMethod()) {
            val list = movEquipVisitTercRepository.listOpen().getOrThrow()
            list.map {
                val motorista = getMotoristaVisitTerc(
                    typeVisitTerc = it.tipoVisitTercMovEquipVisitTerc!!,
                    idVisitTerc = it.idVisitTercMovEquipVisitTerc!!
                ).getOrThrow()
                MovEquipVisitTercModel(
                    id = it.idMovEquipVisitTerc!!,
                    dthr = it.dthrMovEquipVisitTerc.dateToString(),
                    veiculo = it.veiculoMovEquipVisitTerc!!,
                    placa = it.placaMovEquipVisitTerc!!,
                    tipoVisitTerc = it.tipoVisitTercMovEquipVisitTerc!!.name,
                    motorista = motorista,
                    tipoMov = if (it.tipoMovEquipVisitTerc == TypeMovEquip.INPUT) "ENTRADA" else "SAIDA",
                )
            }
        }

}
