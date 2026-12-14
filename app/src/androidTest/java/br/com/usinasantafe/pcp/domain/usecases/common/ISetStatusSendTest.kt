package br.com.usinasantafe.pcp.domain.usecases.common
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.lib.StatusSend
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@HiltAndroidTest
class ISetStatusSendTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    
    @Inject
    lateinit var usecase: SetStatusSend
    
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            val config = Config(
                number = 16997417840,
                password = "12345",
                version = "6.00",
                idServ = 1,
            )
            configSharedPreferences.save(config.entityToSharedPreferencesModel())
            val resultGetBefore = configSharedPreferences.get()
            assertEquals(
                true,
                resultGetBefore.isSuccess
            )
            val entityBefore = resultGetBefore.getOrNull()!!
            assertEquals(
                StatusSend.STARTED,
                entityBefore.statusSend
            )
            val result = usecase(StatusSend.SENT)
            assertEquals(
                true,
                result.isSuccess
            )
            val resultGetAfter = configSharedPreferences.get()
            assertEquals(
                true,
                resultGetAfter.isSuccess
            )
            val entityAfter = resultGetAfter.getOrNull()!!
            assertEquals(
                StatusSend.SENT,
                entityAfter.statusSend
            )
        }

}



