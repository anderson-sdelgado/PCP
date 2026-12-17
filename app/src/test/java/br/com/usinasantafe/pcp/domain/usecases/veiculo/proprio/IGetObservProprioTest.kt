package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetObservProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val usecase = IGetObservProprio(
        movEquipProprioRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipProprioRepository getObserv`() = runTest {
        whenever(
            movEquipProprioRepository.getObservById(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.getObservById",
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
            "IGetObservProprio -> IMovEquipProprioRepository.getObservById",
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
            movEquipProprioRepository.getObservById(
                id = 1
            )
        ).thenReturn(
            Result.success("Observação")
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "Observação",
            result.getOrNull()
        )
    }


    @Test
    fun `Check return null if GetObservImpl execute success and field is null`() = runTest {
        whenever(
            movEquipProprioRepository.getObservById(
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