package br.com.usinasantafe.pcp.domain.usecases.config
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
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@HiltAndroidTest
class ICheckPasswordTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CheckPassword
    
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource

    

    @Test
    fun verify_return_true_if_not_data_config() = runTest {
        val result = usecase("12345")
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
    fun verify_return_false_if_password_typed_incorrect() = runTest {
        configSharedPreferences.save(
            Config(password = "12345").entityToSharedPreferencesModel()
        )
        val result = usecase("123456")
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
    fun verify_return_true_if_password_typed_correct() = runTest {
        configSharedPreferences.save(
            Config(password = "12345").entityToSharedPreferencesModel()
        )
        val result = usecase("12345")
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



