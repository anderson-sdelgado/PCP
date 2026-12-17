package br.com.usinasantafe.pcp.presenter.proprio.nomecolab
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.ConfigSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.entityToRoomModel
import br.com.usinasantafe.pcp.external.room.dao.stable.*
import br.com.usinasantafe.pcp.presenter.view.veiculo.proprio.nomecolab.*
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl


@HiltAndroidTest
class NomeColabScreenTest {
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
//
//    @get:Rule
//    val composeTestRule = createComposeRule()
//
//    val getNomeColab: GetNomeColab by inject()
//    val setMatricColab: SetMatricColab by inject()
//
//    @Before
//    fun before() {
//        val server = MockWebServer()
//        server.start()
//        TestBaseUrl.url = server.url("").toString()
//    }
//
//    @Test
//    fun check_return_failure_if_not_have_data_in_colab_table() = runTest {
//        setContent(matricColab = "19759")
//        composeTestRule.onNodeWithText("NOME COLABORADOR").assertIsDisplayed()
//        composeTestRule.waitUntilTimeout(2_000)
//        composeTestRule.onNodeWithTag("text_alert_dialog_simple").assertIsDisplayed()
//        composeTestRule.onNodeWithTag("text_alert_dialog_simple").assertTextEquals("FALHA INESPERADA NO APLICATIVO! POR FAVOR ENTRE EM CONTATO COM TI. Failure Usecase -> RecoverNomeColab -> java.lang.NullPointerException")
//    }
//
//    @Test
//    fun check_return_nomeColab_if_have_vigia_in_table() = runTest {
//        val colabRoomDatasource: ColabRoomDatasource by inject()
//        colabRoomDatasource.addAll(
//            listOf(
//                ColabRoomModel(
//                    matricColab = 19759,
//                    nomeColab = "ANDERSON DA SILVA DELGADO"
//                )
//            )
//        )
//        setContent(matricColab = "19759")
//        composeTestRule.onNodeWithText("NOME COLABORADOR").assertIsDisplayed()
//        composeTestRule.waitUntilTimeout(2_000)
//        composeTestRule.onNodeWithText("ANDERSON DA SILVA DELGADO").assertIsDisplayed()
//    }
//
//    private fun setContent(
//        flowApp: FlowApp = FlowApp.ADD,
//        typeOcupante: TypeOcupante = TypeOcupante.MOTORISTA,
//        pos: Int = 0,
//        matricColab: String
//    ) {
//        composeTestRule.setContent {
////            NomeColabScreen(
////                viewModel = NomeColabViewModel(
////                    SavedStateHandle(
////                        mapOf(
////                            Args.FLOW_APP_ARGS to flowApp.ordinal,
////                            Args.TYPE_OCUPANTE_ARGS to typeOcupante.ordinal,
////                            Args.ID_ARGS to pos,
////                            Args.MATRIC_COLAB_ARGS to matricColab
////                        )
////                    ),
////                    getNomeColab,
////                    setMatricColab
////                ),
////                onNavMatricColab = {},
////                onNavPassagColabList = {}
////            )
//        }
//    }

}




