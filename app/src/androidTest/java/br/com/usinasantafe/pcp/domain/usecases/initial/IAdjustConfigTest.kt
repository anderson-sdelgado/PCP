package br.com.usinasantafe.pcp.domain.usecases.initial
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class IAdjustConfigTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    
    @Inject
    lateinit var usecase: AdjustConfig
    
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource

    @Test
    fun check_return_true_if_not_have_data() =
        runTest {
            val result = usecase("1.00")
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
    fun check_return_true_and_data_returned_if_version_is_different() =
        runTest {
            configSharedPreferencesDatasource.save(
                Config(
                    version = "5.30"
                ).entityToSharedPreferencesModel()
            )
            val result = usecase("6.00")
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val resultHas = configSharedPreferencesDatasource.has()
            assertEquals(
                true,
                resultHas.isSuccess
            )
            assertEquals(
                false,
                resultHas.getOrNull()!!
            )
        }

    @Test
    fun check_return_true_and_data_returned_if_version_is_equal() =
        runTest {
            configSharedPreferencesDatasource.save(
                Config(
                    version = "6.00"
                ).entityToSharedPreferencesModel()
            )
            val result = usecase("6.00")
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val resultHas = configSharedPreferencesDatasource.has()
            assertEquals(
                true,
                resultHas.isSuccess
            )
            assertEquals(
                true,
                resultHas.getOrNull()!!
            )
        }
}



