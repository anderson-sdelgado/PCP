package br.com.usinasantafe.pcp.domain.usecases.common
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.lib.StatusSend
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@HiltAndroidTest
class IGetStatusSendTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetStatusSend
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource

    

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            val result = usecase().first()
            assertEquals(
                StatusSend.STARTED,
                result
            )
        }

    @Test
    fun check_return_true_and_data_altered() =
        runTest {
            configSharedPreferences.save(
                Config(
                    statusSend = StatusSend.SENT
                ).entityToSharedPreferencesModel()
            )
            val result = usecase().first()
            assertEquals(
                StatusSend.SENT,
                result
            )
        }
}



