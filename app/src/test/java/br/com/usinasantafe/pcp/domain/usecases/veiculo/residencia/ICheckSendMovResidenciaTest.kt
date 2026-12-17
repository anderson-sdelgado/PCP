package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class ICheckSendMovResidenciaTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = ICheckSendMovResidencia(movEquipResidenciaRepository)

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository checkSend`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.hasSend()
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.hasSend",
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
                "ICheckSendMovResidencia -> IMovEquipResidenciaRepository.hasSend",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if have mov to send`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.hasSend()
            ).thenReturn(
                Result.success(true)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return false if not have mov to send`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.hasSend()
            ).thenReturn(
                Result.success(false)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                false,
                result.getOrNull()!!
            )
        }
}