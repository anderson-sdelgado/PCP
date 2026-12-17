package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date

class ICloseAllMovResidenciaTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = ICloseAllMovResidencia(movEquipResidenciaRepository)

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository ListOpen`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.listOpen()
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.listOpen",
                    "-",
                    Exception()
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ICloseAllMovResidencia -> IMovEquipResidenciaRepository.listOpen",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository SetClose`() =
        runTest {
            val movList = listOf(
                MovEquipResidencia(
                    idMovEquipResidencia = 1,
                    matricVigiaMovEquipResidencia = 1000,
                    idLocalMovEquipResidencia = 1000,
                    tipoMovEquipResidencia = TypeMovEquip.INPUT,
                    dthrMovEquipResidencia = Date(1723213270250),
                    motoristaMovEquipResidencia = "TESTE",
                    veiculoMovEquipResidencia = "TESTE",
                    placaMovEquipResidencia = "TESTE",
                    observMovEquipResidencia = "TESTE",
                    statusMovEquipResidencia = StatusData.OPEN,
                    statusSendMovEquipResidencia = StatusSend.SEND,
                    statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                )
            )
            whenever(
                movEquipResidenciaRepository.listOpen()
            ).thenReturn(
                Result.success(movList)
            )
            whenever(
                movEquipResidenciaRepository.setClose(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.setClose",
                    "-",
                    Exception()
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ICloseAllMovResidencia -> IMovEquipResidenciaRepository.setClose",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if CloseAllMovResidenciaImpl execute successfully`() =
        runTest {
            val movList = listOf(
                MovEquipResidencia(
                    idMovEquipResidencia = 1,
                    matricVigiaMovEquipResidencia = 1000,
                    idLocalMovEquipResidencia = 1000,
                    tipoMovEquipResidencia = TypeMovEquip.INPUT,
                    dthrMovEquipResidencia = Date(1723213270250),
                    motoristaMovEquipResidencia = "TESTE",
                    veiculoMovEquipResidencia = "TESTE",
                    placaMovEquipResidencia = "TESTE",
                    observMovEquipResidencia = "TESTE",
                    statusMovEquipResidencia = StatusData.OPEN,
                    statusSendMovEquipResidencia = StatusSend.SEND,
                    statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                )
            )
            val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
            whenever(
                movEquipResidenciaRepository.listOpen()
            ).thenReturn(
                Result.success(movList)
            )
            whenever(
                movEquipResidenciaRepository.setClose(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val usecase = ICloseAllMovResidencia(
                movEquipResidenciaRepository
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
        }
}