package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class ISetDestinoProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val usecase = ISetDestinoProprio(
        movEquipProprioRepository,
        startProcessSendData
    )

    @Test
    fun `Check return failure Datasource if have error in MovEquipProprioRepository setDestino`() =
        runTest {
            whenever(
                movEquipProprioRepository.setDestino(
                    destino = "Teste",
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.setDestino",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                destino = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetDestinoProprio -> IMovEquipProprioRepository.setDestino",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipProprioRepository setDestino execute success`() =
        runTest {
            whenever(
                movEquipProprioRepository.setDestino(
                    destino = "Teste",
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                destino = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }
}