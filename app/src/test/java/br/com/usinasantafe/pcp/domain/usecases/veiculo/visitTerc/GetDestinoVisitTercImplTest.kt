package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class GetDestinoVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = IGetDestinoVisitTerc(movEquipVisitTercRepository)

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository getDestino`() = runTest {
        whenever(
            movEquipVisitTercRepository.getDestinoById(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRepository.getDestinoById",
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
            "IGetDestinoVisitTerc -> IMovEquipVisitTercRepository.getDestinoById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return destino if GetDestino execute success`() = runTest {
        val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
        whenever(
            movEquipVisitTercRepository.getDestinoById(
                id = 1
            )
        ).thenReturn(
            Result.success("Destino")
        )
        val usecase = IGetDestinoVisitTerc(
            movEquipVisitTercRepository,
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "Destino",
            result.getOrNull()!!
        )
    }
}