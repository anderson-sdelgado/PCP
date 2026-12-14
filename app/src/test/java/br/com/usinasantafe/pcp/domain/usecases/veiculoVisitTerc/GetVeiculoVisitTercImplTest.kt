package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class GetVeiculoVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = IGetVeiculoVisitTerc(
        movEquipVisitTercRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository getVeiculo`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getVeiculoById(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.getVeiculoById",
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
                "IGetVeiculoVisitTerc -> IMovEquipVisitTercRepository.getVeiculoById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return veiculo if GetVeiculoVisitTercImpl execute successfully`() = runTest {
        whenever(
            movEquipVisitTercRepository.getVeiculoById(
                id = 1
            )
        ).thenReturn(
            Result.success(
                "Veiculo"
            )
        )
        val usecase = IGetVeiculoVisitTerc(
            movEquipVisitTercRepository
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