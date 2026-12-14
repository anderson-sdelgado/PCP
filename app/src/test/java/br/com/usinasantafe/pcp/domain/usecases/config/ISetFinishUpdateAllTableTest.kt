package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.lib.FlagUpdate
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ISetFinishUpdateAllTableTest {

    @Test
    fun `Chech return failure Datasource if have error in ConfigRepository setFlagUpdate`() =
        runTest {
            val configRepository = mock<ConfigRepository>()
            whenever(
                configRepository.setFlagUpdate(
                    FlagUpdate.UPDATED
                )
            ).thenReturn(
                resultFailure(
                    "IConfigRepository.setFlagUpdate",
                    "-",
                    Exception()
                )
            )
            val usecase = ISetFinishUpdateAllTable(configRepository)
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetFinishUpdateAllTable -> IConfigRepository.setFlagUpdate",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Chech return true if usecase is success`() =
        runTest {
            val configRepository = mock<ConfigRepository>()
            whenever(
                configRepository.setFlagUpdate(
                    FlagUpdate.UPDATED
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val usecase = ISetFinishUpdateAllTable(configRepository)
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
        }
}