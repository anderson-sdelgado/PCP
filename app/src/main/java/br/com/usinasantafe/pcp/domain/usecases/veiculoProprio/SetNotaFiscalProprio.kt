package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetNotaFiscalProprio {
    suspend operator fun invoke(
        notaFiscal: String?,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class ISetNotaFiscalProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val startProcessSendData: StartProcessSendData
) : SetNotaFiscalProprio {

    override suspend fun invoke(
        notaFiscal: String?,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioRepository.setNotaFiscal(
                notaFiscal = if(notaFiscal.isNullOrEmpty()) null else notaFiscal.toInt(),
                flowApp = flowApp,
                id = id
            ).getOrThrow()
            if(flowApp == FlowApp.CHANGE){
                startProcessSendData()
            }
        }

}
