package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class IGetNroEquipMovChaveEquipTest {

    private val movChaveEquipRepository = mock<MovChaveEquipRepository>()
    private val equipRepository = mock<EquipRepository>()
    private val usecase = IGetNroEquipMovChaveEquip(
        movChaveEquipRepository = movChaveEquipRepository,
        equipRepository = equipRepository
    )

    @Test
    fun `Check return failure if have error in MovChaveEquipRepository getIdEquip`() =
        runTest {
            whenever(
                movChaveEquipRepository.getIdEquipById(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.getIdEquipById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetNroEquipMovChaveEquip -> IMovChaveEquipRepository.getIdEquipById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in EquipRepository getNro`() =
        runTest {
            whenever(
                movChaveEquipRepository.getIdEquipById(1)
            ).thenReturn(
                Result.success(100)
            )
            whenever(
                equipRepository.getNroById(100)
            ).thenReturn(
                resultFailure(
                    "IEquipRepository.getNroById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetNroEquipMovChaveEquip -> IEquipRepository.getNroById",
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
            whenever(
                movChaveEquipRepository.getIdEquipById(1)
            ).thenReturn(
                Result.success(100)
            )
            whenever(
                equipRepository.getNroById(100)
            ).thenReturn(
                Result.success(300)
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "300",
                result.getOrNull()!!
            )
        }
}