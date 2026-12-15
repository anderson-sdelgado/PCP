package br.com.usinasantafe.pcp.presenter.initial.local

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource

import br.com.usinasantafe.pcp.external.room.dao.stable.*
import br.com.usinasantafe.pcp.presenter.view.initial.local.*
import androidx.hilt.navigation.compose.hiltViewModel
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import androidx.compose.ui.test.junit4.v2.createComposeRule
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule

import org.junit.Test

@HiltAndroidTest
class LocalScreenTest {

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

    @Test
    fun check_return_listLocal_if_have_local_in_table() = runTest {
//        val saveAllLocal: SaveAllLocal by inject()
//        saveAllLocal(
//            listOf(
//                Local(
//                    idLocal = 1,
//                    descrLocal = "USINA"
//                )
//            )
//        )
//        setContent()
//        composeTestRule.onNodeWithText("LOCAL").assertIsDisplayed()
//        composeTestRule.onNodeWithText("1 - USINA").assertIsDisplayed()
//        composeTestRule.waitUntilTimeout(2_000)
    }

    private fun setContent() {
        composeTestRule.setContent {
            LocalScreen(
                onNavNomeVigia = {},
                onNavMenuApont = {}
            )
        }
    }

}






