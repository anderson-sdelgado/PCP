package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetNotaFiscalProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val usecase = IGetNotaFiscalProprio(
        movEquipProprioRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipProprioRepository getNotaFiscal`() = runTest {
        whenever(
            movEquipProprioRepository.getNotaFiscalById(id = 1)
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.getNotaFiscalById",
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
            "IGetNotaFiscalProprio -> IMovEquipProprioRepository.getNotaFiscalById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return nota fiscal if GetNotaFiscalImpl execute success`() = runTest {
        val movEquipProprioRepository = mock<MovEquipProprioRepository>()
        whenever(
            movEquipProprioRepository.getNotaFiscalById(id = 1)
        ).thenReturn(
            Result.success(123456)
        )
        val usecase = IGetNotaFiscalProprio(
            movEquipProprioRepository
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "123456",
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return null if GetNotaFiscalImpl execute success and field is null`() = runTest {
        val movEquipProprioRepository = mock<MovEquipProprioRepository>()
        whenever(
            movEquipProprioRepository.getNotaFiscalById(id = 1)
        ).thenReturn(
            Result.success(null)
        )
        val usecase = IGetNotaFiscalProprio(
            movEquipProprioRepository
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