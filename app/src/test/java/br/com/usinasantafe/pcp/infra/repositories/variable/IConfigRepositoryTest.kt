package br.com.usinasantafe.pcp.infra.repositories.variable

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.infra.datasource.retrofit.variable.ConfigRetrofitDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.ConfigRetrofitModelInput
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.entityToRetrofitModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.FlagUpdate
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class IConfigRepositoryTest {

    private val configSharedPreferencesDatasource =
        mock<ConfigSharedPreferencesDatasource>()
    private val configRetrofitDatasource =
        mock<ConfigRetrofitDatasource>()

    private val repository = IConfigRepository(
        configSharedPreferencesDatasource,
        configRetrofitDatasource
    )

    @Test
    fun `Check return true if have data in table Config internal`() = runTest {
        whenever(
            configSharedPreferencesDatasource.has()
        ).thenReturn(
            Result.success(true)
        )
        val result = repository.hasConfig()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return false if don't have data in table Config internal`() = runTest {
        whenever(
            configSharedPreferencesDatasource.has()
        ).thenReturn(
            Result.success(false)
        )
        val result = repository.hasConfig()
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
    fun `Check return failure Datasource if have failure in hasConfig`() = runTest {
        whenever(
            configSharedPreferencesDatasource.has()
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.hasConfig()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IConfigRepository.hasConfig",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return password input table Config internal`() = runTest {
        whenever(
            configSharedPreferencesDatasource.get()
        ).thenReturn(
            Result.success(
                Config(password = "12345").entityToSharedPreferencesModel()
            )
        )
        val result = repository.getPassword()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "12345",
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return failure if have failure in execution getConfig getPassword`() = runTest {
        whenever(
            configSharedPreferencesDatasource.get()
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.getPassword()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IConfigRepository.getPassword",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return flagUpdate input table Config internal`() = runTest {
        whenever(
            configSharedPreferencesDatasource.get()
        ).thenReturn(
            Result.success(
                Config(flagUpdate = FlagUpdate.UPDATED).entityToSharedPreferencesModel()
            )
        )
        val result = repository.getFlagUpdate()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            FlagUpdate.UPDATED,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return failure if have failure in execution getConfig getFlagUpdate`() = runTest {
        whenever(
            configSharedPreferencesDatasource.get()
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.getFlagUpdate()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IConfigRepository.getFlagUpdate",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return object Config if have data in table Config internal`() = runTest {
        val config = Config(
            password = "12345",
            number = 16997417840
        )
        whenever(
            configSharedPreferencesDatasource.get()
        ).thenReturn(
            Result.success(config.entityToSharedPreferencesModel())
        )
        val result = repository.getConfig()
        assertEquals(
            16997417840,
            result.getOrNull()!!.number
        )
        assertEquals(
            "12345",
            result.getOrNull()!!.password
        )
    }

    @Test
    fun `Check return failure de Repository if Config is null`() = runTest {
        val result = repository.send(
            Config()
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IConfigRepository.send -> number is required",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            true,
            result.exceptionOrNull()!!.cause.toString().contains("NullPointerException")
        )
    }

    @Test
    fun `Check return failure de Datasource if have error in Config Datasource`() = runTest {
        val config = Config(
            version = "6.00",
            number = 16997417840,
        )
        whenever(
            configRetrofitDatasource.recoverToken(
                config.entityToRetrofitModel()
            )
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.send(config)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IConfigRepository.send",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return ID if send is correct`() = runTest {
        val config = Config(
            version = "6.00",
            number = 16997417840,
        )
        val configRetrofitModelInput = ConfigRetrofitModelInput(
            idServ = 1
        )
        whenever(
            configRetrofitDatasource.recoverToken(
                config.entityToRetrofitModel()
            )
        ).thenReturn(
            Result.success(configRetrofitModelInput)
        )
        val result = repository.send(config)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            1,
            result.getOrNull()!!.idServ
        )
    }

    @Test
    fun `Check return failure if have error in configSharedPreferencesDatasource clear`() =
        runTest {
            whenever(
                configSharedPreferencesDatasource.clean()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.clean()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IConfigRepository.clean",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if CleanConfig execute successfully`() =
        runTest {
            whenever(
                configSharedPreferencesDatasource.clean()
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.clean()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

}