package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.domain.entities.stable.Fluxo
import br.com.usinasantafe.pcp.domain.entities.stable.RLocalFluxo
import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.repositories.stable.FluxoRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.RLocalFluxoRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class IGetFlowListTest {

    private val configRepository = mock<ConfigRepository>()
    private val rLocalFluxoRepository = mock<RLocalFluxoRepository>()
    private val fluxoRepository = mock<FluxoRepository>()
    private val usecase = IGetFlowList(
        configRepository = configRepository,
        rLocalFluxoRepository = rLocalFluxoRepository,
        fluxoRepository = fluxoRepository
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
                "IGetFlowList -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in RLocalFluxoRepository list`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        idLocal = 1
                    )
                )
            )
            whenever(
                rLocalFluxoRepository.listByIdLocal(1)
            ).thenReturn(
                resultFailure(
                    "IRLocalFluxoRepository.listByIdLocal",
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
                "IGetFlowList -> IRLocalFluxoRepository.listByIdLocal",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in FluxoRepository get`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        idLocal = 1
                    )
                )
            )
            whenever(
                rLocalFluxoRepository.listByIdLocal(1)
            ).thenReturn(
                Result.success(
                    listOf(
                        RLocalFluxo(
                            idRLocalFluxo = 1,
                            idLocal = 1,
                            idFluxo = 1
                        )
                    )
                )
            )
            whenever(
                fluxoRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IFluxoRepository.getById",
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
                "IGetFlowList -> IFluxoRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return list if GetFlowListImplTest execute successfully`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        idLocal = 1
                    )
                )
            )
            whenever(
                rLocalFluxoRepository.listByIdLocal(1)
            ).thenReturn(
                Result.success(
                    listOf(
                        RLocalFluxo(
                            idRLocalFluxo = 1,
                            idLocal = 1,
                            idFluxo = 1
                        )
                    )
                )
            )
            whenever(
                fluxoRepository.getById(1)
            ).thenReturn(
                Result.success(
                    Fluxo(
                        idFluxo = 1,
                        descrFluxo = "MOV. EQUIP. PRÓPRIO"
                    )
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            assertEquals(
                "MOV. EQUIP. PRÓPRIO",
                list[0].descrFluxo
            )
        }
}