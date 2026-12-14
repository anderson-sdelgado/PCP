package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprioPassag
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class IGetPassagColabTest {

    private val movEquipProprioPassagRepository = mock<MovEquipProprioPassagRepository>()
    private val colabRepository = mock<ColabRepository>()
    private val usecase = IGetPassagColabList(
        movEquipProprioPassagRepository,
        colabRepository
    )

    @Test
    fun `Check return failure Usecase if have failure in MovEquipProprioPassagRepository`() =
        runTest {
            whenever(
                movEquipProprioPassagRepository.list(
                    FlowApp.ADD,
                    0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioPassagRepository.list",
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
                "IGetPassagColabList -> IMovEquipProprioPassagRepository.list",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure Usecase if not have data in table colab`() = runTest {
        whenever(
            movEquipProprioPassagRepository.list(
                FlowApp.ADD,
                0
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioPassag(
                        matricColab = 19759
                    )
                )
            )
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
        val result = usecase(
            FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetPassagColabList -> IColabRepository.getNomeByMatric",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if colabRepository getNome return failure`() = runTest {
        whenever(
            movEquipProprioPassagRepository.list(
                FlowApp.ADD,
                0
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioPassag(
                        matricColab = 19759
                    )
                )
            )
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
        val result = usecase(
            FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetPassagColabList -> IColabRepository.getNomeByMatric",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return list Colab if process execute successfully`() = runTest {
        whenever(
            movEquipProprioPassagRepository.list(
                FlowApp.ADD,
                0
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioPassag(
                        matricColab = 19759
                    )
                )
            )
        )
        whenever(colabRepository.getNomeByMatric(19759)).thenReturn(
            Result.success(
                "ANDERSON DA SILVA DELGADO"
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
            19759,
            result.getOrNull()!![0].matricColab
        )
    }
}