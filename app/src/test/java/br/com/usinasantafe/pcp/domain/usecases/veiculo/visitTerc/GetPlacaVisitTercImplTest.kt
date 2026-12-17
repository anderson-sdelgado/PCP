package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class GetPlacaVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = IGetPlacaVisitTerc(
        movEquipVisitTercRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository getPlaca`() = runTest {
        whenever(
            movEquipVisitTercRepository.getPlacaById(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRepository.getPlacaById",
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
            "IGetPlacaVisitTerc -> IMovEquipVisitTercRepository.getPlacaById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return placa if GetPlaca execute success`() = runTest {
        whenever(
            movEquipVisitTercRepository.getPlacaById(
                id = 1
            )
        ).thenReturn(
            Result.success(
                "Placa"
            )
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