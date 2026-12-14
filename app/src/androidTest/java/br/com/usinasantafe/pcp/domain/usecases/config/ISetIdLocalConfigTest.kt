package br.com.usinasantafe.pcp.domain.usecases.config
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class ISetIdLocalConfigTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetIdLocalConfig
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource

    

    @Test
    fun check_return_success_if_data_is_correct() = runTest {
        val config = Config(
            number = 16997417840,
            password = "12345",
            version = "6.00",
            idServ = 1,
        )
        configSharedPreferences.save(config.entityToSharedPreferencesModel())
        val result = usecase(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            Unit,
            result.getOrNull()
        )
    }

    @Test
    fun check_matric_vigia_in_data_config() = runTest {
        val config = Config(
            number = 16997417840,
            password = "12345",
            version = "6.00",
            idServ = 1,
        )
        configSharedPreferences.save(config.entityToSharedPreferencesModel())
        usecase(1)
        val result = configSharedPreferences.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            1,
            result.getOrNull()!!.idLocal
        )
    }

}