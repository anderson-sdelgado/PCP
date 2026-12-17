package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class ISaveMovEquipProprioTest {

    private val configRepository = mock<ConfigRepository>()
    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val movEquipProprioPassagRepository = mock<MovEquipProprioPassagRepository>()
    private val movEquipProprioEquipSegRepository = mock<MovEquipProprioEquipSegRepository>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val usecase = ISaveMovEquipProprio(
        configRepository,
        movEquipProprioRepository,
        movEquipProprioPassagRepository,
        movEquipProprioEquipSegRepository,
        startProcessSendData
    )

    @Test
    fun `Check return failure if have error in ConfigRepository getConfig`() =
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
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipProprio -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if ConfigRepository getConfig return object Config null`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config()
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipProprio",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun `Check return failure if have error in process save in MovEquipProprioRepository`() =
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
                movEquipProprioRepository.save(
                    matricVigia = 19759,
                    idLocal = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.save",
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
                "ISaveMovEquipProprio -> IMovEquipProprioRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if  have error in MovEquipProprioPassagRepository save`() =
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
                movEquipProprioRepository.save(
                    matricVigia = 19759,
                    idLocal = 1
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipProprioPassagRepository.save(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioPassagRepository.save",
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
                "ISaveMovEquipProprio -> IMovEquipProprioPassagRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if  have error in MovEquipProprioEquipSegRepository save`() =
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
                movEquipProprioRepository.save(
                    matricVigia = 19759,
                    idLocal = 1
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipProprioPassagRepository.save(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipProprioEquipSegRepository.save(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioEquipSegRepository.save",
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
                "ISaveMovEquipProprio -> IMovEquipProprioEquipSegRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if SaveMovEquipProprio execute successfully`() =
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
                movEquipProprioRepository.save(
                    matricVigia = 19759,
                    idLocal = 1
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipProprioPassagRepository.save(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipProprioEquipSegRepository.save(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
        }
}