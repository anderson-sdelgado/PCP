package br.com.usinasantafe.pcp.domain.usecases.initial
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.usecases.config.CheckAccessMain
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.lib.FlagUpdate
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class ICheckAccessMainTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CheckAccessMain
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource

    

    @Test
    fun verify_return_false_if_not_data_config() = runTest {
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
    fun verify_return_false_if_data_config_field_flag_update_is_outdated() = runTest {
        configSharedPreferences.save(Config().entityToSharedPreferencesModel())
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
    fun verify_return_true_if_data_config_field_flag_update_is_updated() = runTest {
        configSharedPreferences.save(
            Config(flagUpdate = FlagUpdate.UPDATED).entityToSharedPreferencesModel()
        )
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



