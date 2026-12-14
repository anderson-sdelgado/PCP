package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class ISetIdEquipMovChaveEquipTest {

    private val movChaveEquipRepository = mock<MovChaveEquipRepository>()
    private val equipRepository = mock<EquipRepository>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val usecase = ISetIdEquipMovChaveEquip(
        movChaveEquipRepository = movChaveEquipRepository,
        equipRepository = equipRepository,
        startProcessSendData = startProcessSendData
    )

    @Test
    fun `Check return failure if have error in EquipRepository getId`() =
        runTest {
            whenever(
                equipRepository.getIdByNro(100)
            ).thenReturn(
                resultFailure(
                    "IEquipRepository.getIdByNro",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                nroEquip = "100",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdEquipMovChaveEquip -> IEquipRepository.getIdByNro",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveEquipRepository setIdChave`() =
        runTest {
            whenever(
                equipRepository.getIdByNro(100)
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movChaveEquipRepository.setIdEquip(
                    idEquip = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.setIdEquip",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                nroEquip = "100",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdEquipMovChaveEquip -> IMovChaveEquipRepository.setIdEquip",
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
                equipRepository.getIdByNro(100)
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movChaveEquipRepository.setIdEquip(
                    idEquip = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                nroEquip = "100",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

}