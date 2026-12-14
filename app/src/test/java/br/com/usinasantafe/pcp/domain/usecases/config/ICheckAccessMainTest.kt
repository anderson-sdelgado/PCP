package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.lib.FlagUpdate
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ICheckAccessMainTest {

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
        val usecase = ICheckAccessMain(configRepository)
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckAccessMain -> IConfigRepository.hasConfig",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check not access if don't have db config save`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.hasConfig()
        ).thenReturn(
            Result.success(false)
        )
        val usecase = ICheckAccessMain(configRepository)
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return failure if have failure in getFlagUpdate`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.hasConfig()
        ).thenReturn(
            Result.success(true)
        )
        whenever(
            configRepository.getFlagUpdate()
        ).thenReturn(
            resultFailure(
                "IConfigRepository.getFlagUpdate",
                "-",
                Exception()
            )
        )
        val usecase = ICheckAccessMain(configRepository)
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckAccessMain -> IConfigRepository.getFlagUpdate",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return false if have flagUpdate is OUTDATED`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.hasConfig()
        ).thenReturn(
            Result.success(true)
        )
        whenever(
            configRepository.getFlagUpdate()
        ).thenReturn(
            Result.success(
                FlagUpdate.OUTDATED
            )
        )
        val usecase = ICheckAccessMain(configRepository)
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return true if have flagUpdate is UPDATE`() = runTest {
        val configRepository = mock<ConfigRepository>()
        whenever(
            configRepository.hasConfig()
        ).thenReturn(
            Result.success(true)
        )
        whenever(configRepository.getFlagUpdate()).thenReturn(
            Result.success(
                FlagUpdate.UPDATED
            )
        )
        val usecase = ICheckAccessMain(configRepository)
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
    }
}