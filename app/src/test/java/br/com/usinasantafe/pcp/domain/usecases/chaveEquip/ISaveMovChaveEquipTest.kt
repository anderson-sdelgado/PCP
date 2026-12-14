package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.any
import org.mockito.kotlin.eq
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class ISaveMovChaveEquipTest {

    private val configRepository = mock<ConfigRepository>()
    private val movChaveEquipRepository = mock<MovChaveEquipRepository>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val usecase = ISaveMovChaveEquip(
        configRepository = configRepository,
        movChaveEquipRepository = movChaveEquipRepository,
        startProcessSendData = startProcessSendData
    )

    @Test
    fun `Check return failure if have error in ConfigRepository getConfig - RECEIPT`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                resultFailure(
                    "IConfigRepository.getConfig",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChaveEquip -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveEquipRepository save - RECEIPT`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        matricVigia = 19759,
                        idLocal = 1
                    )
                )
            )
            whenever(
                movChaveEquipRepository.save(
                    matricVigia = eq(19759),
                    idLocal = eq(1),
                    uuid = any()
                )
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.save",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChaveEquip -> IMovChaveEquipRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct if function execute successfully - RECEIPT`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        matricVigia = 19759,
                        idLocal = 1
                    )
                )
            )
            whenever(
                movChaveEquipRepository.save(
                    matricVigia = eq(19759),
                    idLocal = eq(1),
                    uuid = any()
                )
            ).thenReturn(
                Result.success(1)
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

    @Test
    fun `Check return failure if have error in SetStatusOutsideMovChave - REMOVE`() =
        runTest {
            whenever(
                movChaveEquipRepository.setOutside(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.setOutside",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChaveEquip -> IMovChaveEquipRepository.setOutside",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveEquipRepository get - REMOVE`() =
        runTest {
            whenever(
                movChaveEquipRepository.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movChaveEquipRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.getById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChaveEquip -> IMovChaveEquipRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in ConfigRepository getConfig - REMOVE`() =
        runTest {
            whenever(
                movChaveEquipRepository.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movChaveEquipRepository.getById(1)
            ).thenReturn(
                Result.success(
                    MovChaveEquip(
                        uuidMainMovChaveEquip = "UUID"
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
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChaveEquip -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveRepository save - REMOVE`() =
        runTest {
            whenever(
                movChaveEquipRepository.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movChaveEquipRepository.getById(1)
            ).thenReturn(
                Result.success(
                    MovChaveEquip(
                        uuidMainMovChaveEquip = "UUID"
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        matricVigia = 19759,
                        idLocal = 1
                    )
                )
            )
            whenever(
                movChaveEquipRepository.save(
                    matricVigia = 19759,
                    idLocal = 1,
                    uuid = "UUID"
                )
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.save",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChaveEquip -> IMovChaveEquipRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct if function execute successfully - REMOVE`() =
        runTest {
            whenever(
                movChaveEquipRepository.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movChaveEquipRepository.getById(1)
            ).thenReturn(
                Result.success(
                    MovChaveEquip(
                        uuidMainMovChaveEquip = "UUID"
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        matricVigia = 19759,
                        idLocal = 1
                    )
                )
            )
            whenever(
                movChaveEquipRepository.save(
                    matricVigia = 19759,
                    idLocal = 1,
                    uuid = "UUID"
                )
            ).thenReturn(
                Result.success(1)
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

}