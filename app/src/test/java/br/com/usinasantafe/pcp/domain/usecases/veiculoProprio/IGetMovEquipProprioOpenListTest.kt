package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprio
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import java.util.Date

class IGetMovEquipProprioOpenListTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val equipRepository = mock<EquipRepository>()
    private val colabRepository = mock<ColabRepository>()
    private val usecase = IGetMovEquipProprioOpenList(
        movEquipProprioRepository,
        equipRepository,
        colabRepository
    )

    @Test
    fun `Check return failure if have failure in MovEquipProprioRepository listOpen`() = runTest {
        whenever(
            movEquipProprioRepository.listOpen()
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.listOpen",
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
            "IGetMovEquipProprioOpenList -> IMovEquipProprioRepository.listOpen",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if not have all fields in MovEquipProprio`() = runTest {
        val movEquipProprioList = listOf(
            MovEquipProprio(
                idMovEquipProprio = 1
            )
        )
        whenever(
            movEquipProprioRepository.listOpen()
        ).thenReturn(
            Result.success(movEquipProprioList)
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetMovEquipProprioOpenList",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have failure in EquipRepository getNro`() = runTest {
        val movEquipProprioList = listOf(
            MovEquipProprio(
                idMovEquipProprio = 1,
                idEquipMovEquipProprio = 1
            )
        )
        whenever(
            movEquipProprioRepository.listOpen()
        ).thenReturn(
            Result.success(movEquipProprioList)
        )
        whenever(
            equipRepository.getDescrById(1)
        ).thenReturn(
            resultFailure(
                "IEquipRepository.getDescrById",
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
            "IGetMovEquipProprioOpenList -> IEquipRepository.getDescrById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have failure in ColabRepository getNome`() = runTest {
        val movEquipProprioList = listOf(
            MovEquipProprio(
                idMovEquipProprio = 1,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759
            )
        )
        whenever(
            movEquipProprioRepository.listOpen()
        ).thenReturn(
            Result.success(movEquipProprioList)
        )
        whenever(
            equipRepository.getDescrById(1)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            resultFailure(
                "IColabRepository.getNomeByMatric",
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
            "IGetMovEquipProprioOpenList -> IColabRepository.getNomeByMatric",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return list if all process execute successfully`() = runTest {
        val movEquipProprioList = listOf(
            MovEquipProprio(
                idMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = Date(1723213270250),
                idEquipMovEquipProprio = 1,
            )
        )
        whenever(
            movEquipProprioRepository.listOpen()
        ).thenReturn(
            Result.success(movEquipProprioList)
        )
        whenever(
            equipRepository.getDescrById(1)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            1,
            result.getOrNull()!!.size
        )
        assertEquals(
            "ENTRADA",
            result.getOrNull()!![0].typeMov
        )
        assertEquals(
            "09/08/2024 11:21",
            result.getOrNull()!![0].dthr
        )
    }
}