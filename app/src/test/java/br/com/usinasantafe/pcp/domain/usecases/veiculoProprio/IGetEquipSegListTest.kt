package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.entities.stable.Equip
import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprioEquipSeg
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class IGetEquipSegListTest {

    private val movEquipProprioEquipSegRepository = mock<MovEquipProprioEquipSegRepository>()
    private val equipRepository = mock<EquipRepository>()
    private val usecase = IGetEquipSegList(
        movEquipProprioEquipSegRepository,
        equipRepository
    )

    @Test
    fun `Chech return failure Usecase if have failure in MovEquipProprioEquipSegRepository`() =
        runTest {

            whenever(
                movEquipProprioEquipSegRepository.list(
                    FlowApp.ADD,
                    0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioEquipSegRepository.list",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                FlowApp.ADD,
                0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetEquipSegList -> IMovEquipProprioEquipSegRepository.list",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Chech return failure Usecase if not have data in table equip`() = runTest {
        whenever(
            movEquipProprioEquipSegRepository.list(
                FlowApp.ADD,
                0
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioEquipSeg(
                        idEquip = 10
                    )
                )
            )
        )
        whenever(
            equipRepository.getById(10)
        ).thenReturn(
            resultFailure(
                "IEquipRepository.getById",
                "-",
                Exception()
            )
        )
        val result = usecase(
            FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetEquipSegList -> IEquipRepository.getById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Chech return failure if colabRepository getNome return failure`() = runTest {
        whenever(
            movEquipProprioEquipSegRepository.list(
                FlowApp.ADD,
                0
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioEquipSeg(
                        idEquip = 10
                    )
                )
            )
        )
        whenever(
            equipRepository.getById(10)
        ).thenReturn(
            resultFailure(
                "IEquipRepository.getById",
                "-",
                Exception()
            )
        )
        val result = usecase(
            FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetEquipSegList -> IEquipRepository.getById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Chech return list Equip if process execute successfully`() = runTest {
        whenever(
            movEquipProprioEquipSegRepository.list(
                FlowApp.ADD,
                0
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioEquipSeg(
                        idEquip = 10
                    )
                )
            )
        )
        whenever(
            equipRepository.getById(10)
        ).thenReturn(
            Result.success(
                Equip(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "Teste"
                )
            )
        )
        val result = usecase(
            FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            1,
            result.getOrNull()!!.size
        )
        assertEquals(
            100,
            result.getOrNull()!![0].nroEquip
        )
        assertEquals(
            10,
            result.getOrNull()!![0].idEquip
        )
    }
}