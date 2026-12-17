package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetPlacaResidenciaTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = IGetPlacaResidencia(
        movEquipResidenciaRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository GetPlaca`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getPlacaById(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.getPlacaById",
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
                "IGetPlacaResidencia -> IMovEquipResidenciaRepository.getPlacaById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return placa if GetPlacaResidenciaImpl execute successfully`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getPlacaById(
                    id = 1
                )
            ).thenReturn(
                Result.success("Placa")
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "Placa",
                result.getOrNull()!!
            )
        }
}