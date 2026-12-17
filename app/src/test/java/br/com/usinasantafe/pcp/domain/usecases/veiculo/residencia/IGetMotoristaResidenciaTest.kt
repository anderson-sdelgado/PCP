package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetMotoristaResidenciaTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = IGetMotoristaResidencia(
        movEquipResidenciaRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository GetMotorista`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getMotoristaById(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.getMotoristaById",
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
                "IGetMotoristaResidencia -> IMovEquipResidenciaRepository.getMotoristaById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return motorista if GetMotoristaResidenciaImpl execute successfully`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getMotoristaById(
                    id = 1
                )
            ).thenReturn(
                Result.success("Motorista")
            )
            val usecase = IGetMotoristaResidencia(
                movEquipResidenciaRepository
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "Motorista",
                result.getOrNull()!!
            )
        }
}