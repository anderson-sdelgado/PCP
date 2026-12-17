package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetObservResidenciaTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = IGetObservResidencia(
        movEquipResidenciaRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository GetObserv`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getObservById(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.getObservById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetObservResidencia -> IMovEquipResidenciaRepository.getObservById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return observ if GetObservResidenciaImpl execute successfully`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getObservById(
                    id = 1
                )
            ).thenReturn(
                Result.success("Observacao")
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "Observacao",
                result.getOrNull()
            )
        }


    @Test
    fun `Check return observ if GetObservResidenciaImpl execute successfully and return null`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getObservById(
                    id = 1
                )
            ).thenReturn(
                Result.success(null)
            )
            val usecase = IGetObservResidencia(
                movEquipResidenciaRepository
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                null,
                result.getOrNull()
            )
        }
}