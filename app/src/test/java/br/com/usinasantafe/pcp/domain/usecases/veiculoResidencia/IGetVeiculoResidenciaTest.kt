package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetVeiculoResidenciaTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = IGetVeiculoResidencia(
        movEquipResidenciaRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository GetVeiculo`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getVeiculoById(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.getVeiculoById",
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
                "IGetVeiculoResidencia -> IMovEquipResidenciaRepository.getVeiculoById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return veiculo if GetVeiculoResidenciaImpl execute successfully`() =
        runTest {
            val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
            whenever(
                movEquipResidenciaRepository.getVeiculoById(
                    id = 1
                )
            ).thenReturn(
                Result.success("Veiculo")
            )
            val usecase = IGetVeiculoResidencia(
                movEquipResidenciaRepository
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "Veiculo",
                result.getOrNull()!!
            )
        }
}