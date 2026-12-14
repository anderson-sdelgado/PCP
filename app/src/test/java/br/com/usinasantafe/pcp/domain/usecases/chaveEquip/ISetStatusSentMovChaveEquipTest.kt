package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class ISetStatusSentMovChaveEquipTest {

    private val movChaveEquipRepository = mock<MovChaveEquipRepository>()
    private val usecase = ISetStatusSentMovChaveEquip(movChaveEquipRepository)

    @Test
    fun `Check return failure if have error in MovChaveEquipRepository setSent`() =
        runTest {
            val list = listOf(
                MovChaveEquip(
                    idMovChaveEquip = 1
                )
            )
            whenever(
                movChaveEquipRepository.setSent(list)
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.setSent",
                    "-",
                    Exception()
                )
            )
            val result = usecase(list)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetStatusSentMovChaveEquip -> IMovChaveEquipRepository.setSent",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct if function execute successfully`() =
        runTest {
            val list = listOf(
                MovChaveEquip(
                    idMovChaveEquip = 1
                )
            )
            whenever(
                movChaveEquipRepository.setSent(list)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(list)
            assertEquals(
                true,
                result.isSuccess
            )
        }

}