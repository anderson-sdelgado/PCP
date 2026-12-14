package br.com.usinasantafe.pcp.presenter.initial.nomevigia
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.ConfigSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.room.stable.entityToRoomModel
import br.com.usinasantafe.pcp.external.room.dao.stable.*
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.presenter.view.initial.nomevigia.*
import androidx.hilt.navigation.compose.hiltViewModel
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.infra.datasource.room.stable.ColabRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.ColabRoomModel
import br.com.usinasantafe.pcp.utils.waitUntilTimeout
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class NomeVigiaScreenTest {
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    @Inject
    lateinit var chaveDao: ChaveDao
    @Inject
    lateinit var colabDao: ColabDao
    @Inject
    lateinit var equipDao: EquipDao
    @Inject
    lateinit var fluxoDao: FluxoDao
    @Inject
    lateinit var localDao: LocalDao
    @Inject
    lateinit var localTrabDao: LocalTrabDao
    @Inject
    lateinit var rLocalFluxoDao: RLocalFluxoDao
    @Inject
    lateinit var terceiroDao: TerceiroDao
    @Inject
    lateinit var visitanteDao: VisitanteDao
    @Inject
    lateinit var colabRoomDatasource: ColabRoomDatasource
    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @get:Rule(order = 1)
    val composeTestRule = createComposeRule()

    

    @Test
    fun check_return_failure_if_not_have_data_in_colab_table() = runTest {
        setContent()
        composeTestRule.onNodeWithText("NOME VIGIA").assertIsDisplayed()
        composeTestRule.waitUntilTimeout(2_000)
        composeTestRule.onNodeWithTag("text_alert_dialog_simple").assertIsDisplayed()
        composeTestRule.onNodeWithTag("text_alert_dialog_simple").assertTextEquals("FALHA INESPERADA NO APLICATIVO! POR FAVOR ENTRE EM CONTATO COM TI. Failure Usecase -> RecoverNomeVigia -> java.lang.NullPointerException")
    }

    @Test
    fun check_return_nomeColab_if_have_vigia_in_table() = runTest {
        configSharedPreferencesDatasource.save(
            Config(matricVigia = 19759).entityToSharedPreferencesModel()
        )
        colabRoomDatasource.addAll(
            listOf(
                ColabRoomModel(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                )
            )
        )
        setContent()
        composeTestRule.onNodeWithText("NOME VIGIA").assertIsDisplayed()
        composeTestRule.waitUntilTimeout(2_000)
        composeTestRule.onNodeWithText("ANDERSON DA SILVA DELGADO").assertIsDisplayed()
    }

    private fun setContent() {
        composeTestRule.setContent {
            NomeVigiaScreen(
                viewModel = hiltViewModel<NomeVigiaViewModel>(),
                onNavMatricVigia = {},
                onNavLocal = {}
            )
        }
    }

}






