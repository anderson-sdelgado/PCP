package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ISetIdLocalConfigTest {

    @Test
    fun `Chech return failure Datasource if have error in ConfigRepository SetIdLocal`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.setIdLocal(1)
        ).thenReturn(
            resultFailure(
                "IConfigRepository.setIdLocal",
                "-",
                Exception()
            )
        )
        val usecase = ISetIdLocalConfig(configRepository)
        val result = usecase(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISetIdLocalConfig -> IConfigRepository.setIdLocal",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            Exception().toString(),
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Chech return true if usecase is success`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(configRepository.setIdLocal(1)).thenReturn(
            Result.success(Unit)
        )
        val usecase = ISetIdLocalConfig(configRepository)
        val result = usecase(1)
        assertEquals(
            true,
            result.isSuccess
        )
    }
}