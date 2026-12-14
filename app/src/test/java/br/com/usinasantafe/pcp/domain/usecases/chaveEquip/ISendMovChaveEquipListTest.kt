package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class ISendMovChaveEquipListTest {

    private val movChaveEquipRepository = mock<MovChaveEquipRepository>()
    private val configRepository = mock<ConfigRepository>()
    private val usecase = ISendMovChaveEquipList(
        movChaveEquipRepository,
        configRepository
    )

    @Test
    fun `Check return failure if have error in MovChaveRepository listSend`() =
        runTest {
            whenever(
                movChaveEquipRepository.listSend()
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.listSend",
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
                "ISendMovChaveEquipList -> IMovChaveEquipRepository.listSend",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in ConfigRepository getConfig`() =
        runTest {
            val entity = MovChaveEquip(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date(1723213270250),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            whenever(
                movChaveEquipRepository.listSend()
            ).thenReturn(
                Result.success(
                    listOf(
                        entity
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                resultFailure(
                    "IConfigRepository.getConfig",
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
                "ISendMovChaveEquipList -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveRepository send`() =
        runTest {
            val entity = MovChaveEquip(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date(1723213270250),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            whenever(
                movChaveEquipRepository.listSend()
            ).thenReturn(
                Result.success(
                    listOf(
                        entity
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        number = 16997417840,
                        version = "1.00",
                        idServ = 1
                    )
                )
            )
            whenever(
                movChaveEquipRepository.send(
                    list = listOf(entity),
                    number = 16997417840,
                    token = token(
                        number = 16997417840,
                        version = "1.00",
                        idBD = 1
                    )
                )
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.send",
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
                "ISendMovChaveEquipList -> IMovChaveEquipRepository.send",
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
            val entity = MovChaveEquip(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date(1723213270250),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            val listReturn = listOf(
                MovChaveEquip(
                    idMovChaveEquip = 1,
                )
            )
            whenever(
                movChaveEquipRepository.listSend()
            ).thenReturn(
                Result.success(
                    listOf(
                        entity
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        number = 16997417840,
                        version = "1.00",
                        idServ = 1
                    )
                )
            )
            whenever(
                movChaveEquipRepository.send(
                    list = listOf(entity),
                    number = 16997417840,
                    token = token(
                        number = 16997417840,
                        version = "1.00",
                        idBD = 1
                    )
                )
            ).thenReturn(
                Result.success(
                    listReturn
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            val listResult = result.getOrNull()!!
            assertEquals(
                1,
                listResult.size
            )
            val entityResult = listResult[0]
            assertEquals(
                1,
                entityResult.idMovChaveEquip
            )
        }
}