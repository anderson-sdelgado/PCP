package br.com.usinasantafe.pcp.presenter.proprio.equipseglist
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.ConfigSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.entityToRoomModel
import br.com.usinasantafe.pcp.external.room.dao.stable.*
import br.com.usinasantafe.pcp.presenter.view.veiculoProprio.equipseglist.*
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
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.CleanEquipSeg
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.DeleteEquipSeg
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.GetEquipSegList
import br.com.usinasantafe.pcp.external.room.dao.stable.EquipDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipProprioEquipSegSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.EquipRoomModel
import br.com.usinasantafe.pcp.presenter.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeEquip
import br.com.usinasantafe.pcp.utils.waitUntilTimeout
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Rule
import org.junit.Test


@HiltAndroidTest
class EquipSegListScreenTest {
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
    lateinit var cleanEquipSeg: CleanEquipSeg
    @Inject
    lateinit var getEquipSegList: GetEquipSegList
    @Inject
    lateinit var deleteEquipSeg: DeleteEquipSeg
    @Inject
    lateinit var movEquipProprioEquipSegSharedPreferencesDatasource: MovEquipProprioEquipSegSharedPreferencesDatasource
    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @get:Rule(order = 1)
    val composeTestRule = createComposeRule()

    

    @Test
    fun check_return_list_clean() = runTest {
        movEquipProprioEquipSegSharedPreferencesDatasource.add(10)
        setContent()
        composeTestRule.onNodeWithText("VEÍCULO(S) SECUNDÁRIO(S)").assertIsDisplayed()
        composeTestRule.waitUntilTimeout(5_000)
    }

    @Test
    fun check_return_failure_if_not_have_data_in_equip_table() = runTest {
        movEquipProprioEquipSegSharedPreferencesDatasource.add(10)
        setContent(typeEquip = TypeEquip.VEICULOSEG)
        composeTestRule.onNodeWithText("VEÍCULO(S) SECUNDÁRIO(S)").assertIsDisplayed()
        composeTestRule.waitUntilTimeout(2_000)
        composeTestRule.onNodeWithTag("text_alert_dialog_simple").assertIsDisplayed()
        composeTestRule.onNodeWithTag("text_alert_dialog_simple").assertTextEquals("FALHA INESPERADA NO APLICATIVO! POR FAVOR ENTRE EM CONTATO COM TI. Failure Usecase -> RecoverEquipSeg -> java.lang.NullPointerException")
    }

    @Test
    fun check_return_list_if_process_execute_success() = runTest {
        movEquipProprioEquipSegSharedPreferencesDatasource.add(10)
        movEquipProprioEquipSegSharedPreferencesDatasource.add(20)
        equipDao.insertAll(
            listOf(
                EquipRoomModel(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
                ),
                EquipRoomModel(
                    idEquip = 20,
                    nroEquip = 200,
                    descrEquip = "teste"
                )
            )
        )
        setContent(typeEquip = TypeEquip.VEICULOSEG)
        composeTestRule.onNodeWithText("VEÍCULO(S) SECUNDÁRIO(S)").assertIsDisplayed()
        composeTestRule.waitUntilTimeout(2_000)
        composeTestRule.onNodeWithText("100").assertIsDisplayed()
    }

    @Test
    fun check_delete_item_from_list() = runTest {
        movEquipProprioEquipSegSharedPreferencesDatasource.add(10)
        movEquipProprioEquipSegSharedPreferencesDatasource.add(20)
        equipDao.insertAll(
            listOf(
                EquipRoomModel(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
                ),
                EquipRoomModel(
                    idEquip = 20,
                    nroEquip = 200,
                    descrEquip = "teste"
                )
            )
        )
        setContent(typeEquip = TypeEquip.VEICULOSEG)
        composeTestRule.onNodeWithText("VEÍCULO(S) SECUNDÁRIO(S)").assertIsDisplayed()
        composeTestRule.onNodeWithText("100").assertIsDisplayed()
        composeTestRule.onNodeWithText("100").performClick()
        composeTestRule.onNodeWithText("SIM").performClick()
        composeTestRule.onNodeWithText("100").assertIsNotDisplayed()
        composeTestRule.waitUntilTimeout(5_000)
    }

    private fun setContent(
        flowApp: FlowApp = FlowApp.ADD,
        typeEquip: TypeEquip = TypeEquip.VEICULO,
        pos: Int = 0
    ) {
        composeTestRule.setContent {
            EquipSegListScreen(
                viewModel = EquipSegListViewModel(
                    SavedStateHandle(
                        mapOf(
                            Args.FLOW_APP_ARGS to flowApp.ordinal,
                            Args.TYPE_EQUIP_ARGS to typeEquip.ordinal,
                            Args.ID_ARGS to pos,
                        )
                    ),
                    cleanEquipSeg,
                    getEquipSegList,
                    deleteEquipSeg
                ),
                onNavDetalheMovProprio = {},
                onNavNroEquip = {},
                onNavMatricColab = {},
            )
        }
    }

}





