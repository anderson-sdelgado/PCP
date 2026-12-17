package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class GetObservVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = IGetObservVisitTerc(
        movEquipVisitTercRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository getObserv`() = runTest {
        whenever(
            movEquipVisitTercRepository.getObservById(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRepository.getObservById",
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
            "IGetObservVisitTerc -> IMovEquipVisitTercRepository.getObservById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return observ if GetObservImpl execute success`() = runTest {
        whenever(
            movEquipVisitTercRepository.getObservById(
                id = 1
            )
        ).thenReturn(
            Result.success("Observação")
        )
        val usecase = IGetObservVisitTerc(
            movEquipVisitTercRepository
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "Observação",
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return observ if GetObservImpl execute success and field is null`() = runTest {
        whenever(
            movEquipVisitTercRepository.getObservById(
                id = 1
            )
        ).thenReturn(
            Result.success(null)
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