package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ISetMatricVigiaConfigTest {

    @Test
    fun `Chech return failure Datasource if have error in ConfigRepository SetMatricVigia`() =
        runTest {
            val configRepository = mock<ConfigRepository>()
            whenever(
                configRepository.setMatricVigia(19759)
            ).thenReturn(
                resultFailure(
                    "IConfigRepository.setMatricVigia",
                    "-",
                    Exception()
                )
            )
            val usecase = ISetMatricVigiaConfig(configRepository)
            val result = usecase("19759")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricVigiaConfig -> IConfigRepository.setMatricVigia",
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
            whenever(
                configRepository.setMatricVigia(19759)
            ).thenReturn(
                Result.success(Unit)
            )
            val usecase = ISetMatricVigiaConfig(configRepository)
            val result = usecase("19759")
            assertEquals(
                true,
                result.isSuccess
            )
    }
}