package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetTypeMovEquipTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val usecase = IGetTypeMov(movEquipProprioRepository)

    @Test
    fun `Check return failure Datasource if have error in MovEquipProprioRepository getTipo`() =
        runTest {
            whenever(
                movEquipProprioRepository.getTipoMovById()
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.getTipoMovById",
                    "-",
                    Exception()
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetTypeMov -> IMovEquipProprioRepository.getTipoMovById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
    }

    @Test
    fun `Check return typeMov if MovEquipProprioRepository getTipo execute success`() =
        runTest {
            whenever(
                movEquipProprioRepository.getTipoMovById()
            ).thenReturn(
                Result.success(TypeMovEquip.INPUT)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                TypeMovEquip.INPUT,
                result.getOrNull()!!
            )
        }
}