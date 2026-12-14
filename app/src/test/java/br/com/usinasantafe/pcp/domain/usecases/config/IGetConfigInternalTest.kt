package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class IGetConfigInternalTest {

    @Test
    fun `Check return failure if have failure in hasConfig`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.hasConfig()
        ).thenReturn(
            resultFailure(
                "IConfigRepository.hasConfig",
                "-",
                Exception()
            )
        )
        val usecase = IGetConfigInternal(configRepository)
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetConfigInternal -> IConfigRepository.hasConfig",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check null if haven't db config save`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.hasConfig()
        ).thenReturn(
            Result.success(false)
        )
        val usecase = IGetConfigInternal(configRepository)
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            null,
            result.getOrNull()
        )
    }

    @Test
    fun `Check return failure if have failure in getConfig`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.hasConfig()
        ).thenReturn(
            Result.success(true)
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
        val usecase = IGetConfigInternal(configRepository)
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetConfigInternal -> IConfigRepository.getConfig",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return data if have db config save`() = runTest {
        val config = Config(
            number = 16997417840,
            password = "12345"
        )
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.hasConfig()
        ).thenReturn(
            Result.success(true)
        )
        whenever(
            configRepository.getConfig()
        ).thenReturn(
            Result.success(config)
        )
        val usecase = IGetConfigInternal(configRepository)
        val result = usecase()
        assertEquals("16997417840", result.getOrNull()!!.number)
        assertEquals("12345", result.getOrNull()!!.password)
    }

}