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

class IStartOutputMovEquipResidenciaTest {

    private val movEquipResidenciaRepository =
        mock<MovEquipResidenciaRepository>()
    private val usecase = IStartOutputMovEquipResidencia(
        movEquipResidenciaRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository get`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.getById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartOutputMovEquipResidencia -> IMovEquipResidenciaRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository start`() =
        runTest {
            val entity = MovEquipResidencia(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 1000,
                idLocalMovEquipResidencia = 1000,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
            )
            entity.tipoMovEquipResidencia = TypeMovEquip.OUTPUT
            entity.dthrMovEquipResidencia = Date()
            entity.statusMovEquipForeignerResidencia = StatusForeigner.OUTSIDE
            entity.observMovEquipResidencia = null
            whenever(
                movEquipResidenciaRepository.start(entity)
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.start",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartOutputMovEquipResidencia -> IMovEquipResidenciaRepository.start",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if StartOutputMovEquipResidencia execute successfully`() =
        runTest {
            val entity = MovEquipResidencia(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 1000,
                idLocalMovEquipResidencia = 1000,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
            )
            entity.tipoMovEquipResidencia = TypeMovEquip.OUTPUT
            entity.dthrMovEquipResidencia = Date()
            entity.statusMovEquipForeignerResidencia = StatusForeigner.OUTSIDE
            entity.observMovEquipResidencia = null
            whenever(
                movEquipResidenciaRepository.start(entity)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
        }

}