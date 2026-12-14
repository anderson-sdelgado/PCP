package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class ISetStatusSentMovResidenciaTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = ISetStatusSentMovResidencia(movEquipResidenciaRepository)

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository setStatusSent`() =
        runTest {
            val list = listOf(
                MovEquipResidencia(
                    idMovEquipResidencia = 1
                )
            )
            whenever(
                movEquipResidenciaRepository.setSent(list)
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.setSent",
                    "-",
                    Exception()
                )
            )
            val result = usecase(list)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetStatusSentMovResidencia -> IMovEquipResidenciaRepository.setSent",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipResidenciaRepository setStatusSent execute successfully`() =
        runTest {
            val list = listOf(
                MovEquipResidencia(
                    idMovEquipResidencia = 1
                )
            )
            whenever(
                movEquipResidenciaRepository.setSent(list)
            ).thenReturn(
                Result.success(Unit)
            )
            val usecase = ISetStatusSentMovResidencia(movEquipResidenciaRepository)
            val result = usecase(list)
            assertEquals(
                true,
                result.isSuccess
            )
        }
}