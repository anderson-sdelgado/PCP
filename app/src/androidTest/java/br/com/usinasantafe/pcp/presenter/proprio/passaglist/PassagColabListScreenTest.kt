package br.com.usinasantafe.pcp.presenter.proprio.passaglist
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.ConfigSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.entityToRoomModel
import br.com.usinasantafe.pcp.external.room.dao.stable.*
import br.com.usinasantafe.pcp.presenter.view.veiculoProprio.passaglist.*
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.CleanPassagColab
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.DeletePassagColab
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.GetPassagColabList
import br.com.usinasantafe.pcp.external.room.dao.stable.ColabDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipProprioPassagSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.ColabRoomModel
import br.com.usinasantafe.pcp.presenter.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeOcupante
import br.com.usinasantafe.pcp.utils.waitUntilTimeout
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Rule

import org.junit.Test

@HiltAndroidTest
class PassagColabListScreenTest {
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
    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @get:Rule(order = 1)
    val composeTestRule = createComposeRule()
    @Inject
    lateinit var cleanPassagColab: CleanPassagColab
    @Inject
    lateinit var getPassagColabList: GetPassagColabList
    @Inject
    lateinit var deletePassagColab: DeletePassagColab
    @Inject
    lateinit var movEquipProprioPassagSharedPreferencesDatasource: MovEquipProprioPassagSharedPreferencesDatasource

    

    @Test
    fun check_return_list_clean() = runTest {
        setContent()
        composeTestRule.onNodeWithText("PASSAGEIRO(S)").assertIsDisplayed()
        composeTestRule.waitUntilTimeout(5_000)
    }

    @Test
    fun check_return_failure_if_not_have_data_in_colab_table() = runTest {
        movEquipProprioPassagSharedPreferencesDatasource.add(19759)
        setContent(typeOcupante = TypeOcupante.PASSAGEIRO)
        composeTestRule.onNodeWithText("PASSAGEIRO(S)").assertIsDisplayed()
        composeTestRule.waitUntilTimeout(2_000)
        composeTestRule.onNodeWithTag("text_alert_dialog_simple").assertIsDisplayed()
        composeTestRule.onNodeWithTag("text_alert_dialog_simple").assertTextEquals("FALHA INESPERADA NO APLICATIVO! POR FAVOR ENTRE EM CONTATO COM TI. Failure Usecase -> RecoverPassagColab -> java.lang.NullPointerException")
    }

    @Test
    fun check_return_list_if_process_execute_success() = runTest {
        movEquipProprioPassagSharedPreferencesDatasource.add(19759)
        movEquipProprioPassagSharedPreferencesDatasource.add(19035)
        colabDao.insertAll(
            listOf(
                ColabRoomModel(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                ),
                ColabRoomModel(
                    matricColab = 19035,
                    nomeColab = "JOSE DONIZETE"
                )
            )
        )
        setContent(typeOcupante = TypeOcupante.PASSAGEIRO)
        composeTestRule.onNodeWithText("PASSAGEIRO(S)").assertIsDisplayed()
        composeTestRule.waitUntilTimeout(2_000)
        composeTestRule.onNodeWithText("19759 - ANDERSON DA SILVA DELGADO").assertIsDisplayed()
    }

    @Test
    fun check_delete_item_from_list() = runTest {
        movEquipProprioPassagSharedPreferencesDatasource.add(19759)
        movEquipProprioPassagSharedPreferencesDatasource.add(19035)
        colabDao.insertAll(
            listOf(
                ColabRoomModel(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                ),
                ColabRoomModel(
                    matricColab = 19035,
                    nomeColab = "JOSE DONIZETE"
                )
            )
        )
        setContent(typeOcupante = TypeOcupante.PASSAGEIRO)
        composeTestRule.onNodeWithText("PASSAGEIRO(S)").assertIsDisplayed()
        composeTestRule.onNodeWithText("19759 - ANDERSON DA SILVA DELGADO").assertIsDisplayed()
        composeTestRule.onNodeWithText("19759 - ANDERSON DA SILVA DELGADO").performClick()
        composeTestRule.onNodeWithText("SIM").performClick()
        composeTestRule.onNodeWithText("19759 - ANDERSON DA SILVA DELGADO").assertIsNotDisplayed()
        composeTestRule.waitUntilTimeout(5_000)
    }

    private fun setContent(
        flowApp: FlowApp = FlowApp.ADD,
        typeOcupante: TypeOcupante = TypeOcupante.MOTORISTA,
        pos: Int = 0
    ) {
        composeTestRule.setContent {
            PassagColabListScreen(
                viewModel = PassagColabListViewModel(
                    SavedStateHandle(
                        mapOf(
                            Args.FLOW_APP_ARGS to flowApp.ordinal,
                            Args.TYPE_OCUPANTE_ARGS to typeOcupante.ordinal,
                            Args.ID_ARGS to pos,
                        )
                    ),
                    cleanPassagColab,
                    getPassagColabList,
                    deletePassagColab
                ),
                onNavMatricMotorista = {},
                onNavDetalhe = {},
                onNavMatricPassag = {},
                onNavDestino = {}
            )
        }
    }

}





