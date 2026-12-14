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
class IGetConfigInternalTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetConfigInternal
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource

    

    @Test
    fun verify_return_null_if_dont_data_config() = runTest {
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
    fun verify_return_config_if_have_data_config() = runTest {
        val config = Config(
            number = 16997417840,
            password = "12345"
        )
        configSharedPreferences.save(config.entityToSharedPreferencesModel())
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "16997417840",
            result.getOrNull()!!.number
        )
        assertEquals(
            "12345",
            result.getOrNull()!!.password
        )
    }

}



