package br.com.usinasantafe.pcp.presenter.chave.chavelist
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.ConfigSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.entityToRoomModel
import br.com.usinasantafe.pcp.external.room.dao.stable.*
import br.com.usinasantafe.pcp.presenter.view.chave.chavelist.*

import androidx.hilt.navigation.compose.hiltViewModel
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import br.com.usinasantafe.pcp.domain.entities.stable.Chave
import br.com.usinasantafe.pcp.domain.entities.stable.LocalTrab
import br.com.usinasantafe.pcp.external.room.dao.stable.ChaveDao
import br.com.usinasantafe.pcp.external.room.dao.stable.LocalTrabDao
import br.com.usinasantafe.pcp.infra.models.room.stable.ChaveRoomModel
import br.com.usinasantafe.pcp.infra.models.room.stable.LocalTrabRoomModel
import br.com.usinasantafe.pcp.utils.returnDataServerChave
import br.com.usinasantafe.pcp.utils.returnDataServerLocalTrab
import br.com.usinasantafe.pcp.utils.waitUntilTimeout
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class ChaveListScreenKtTest {

    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @get:Rule(order = 1)
    val composeTestRule = createComposeRule()

    @Inject
    lateinit var chaveDao: ChaveDao

    @Inject
    lateinit var localTrabDao: LocalTrabDao

    @Test
    fun check_show_screen() =
        runTest {
            setContent()
            composeTestRule.onNodeWithText("LISTA DE CHAVE").assertIsDisplayed()
            composeTestRule.waitUntilTimeout(3_000)
        }

    @Test
    fun check_show_screen_with_data() =
        runTest {
            chaveDao.insertAll(
                listOf(
                    ChaveRoomModel(
                        idChave = 1,
                        descrChave = "01 - SALA TI",
                        idLocalTrab = 1
                    )
                )
            )
            localTrabDao.insertAll(
                listOf(
                    LocalTrabRoomModel(
                        idLocalTrab = 1,
                        descrLocalTrab = "TI"
                    )
                )
            )
            setContent()
            composeTestRule.onNodeWithText("LISTA DE CHAVE").assertIsDisplayed()
            composeTestRule.waitUntilTimeout(3_000)
        }

    @Test
    fun check_show_screen_with_all_list_and_msg_failure() =
        runTest {

            val gson = Gson()
            val itemTypeChave = object : TypeToken<List<Chave>>() {}.type
            val chaveList = gson.fromJson<List<Chave>>(returnDataServerChave, itemTypeChave)
            chaveDao.insertAll(chaveList.map { it.entityToRoomModel() })

            setContent()
            composeTestRule.onNodeWithText("LISTA DE CHAVE").assertIsDisplayed()
            composeTestRule.waitUntilTimeout(3_000)
        }

    @Test
    fun check_show_screen_with_all_list() =
        runTest {

            val gson = Gson()
            val itemTypeChave = object : TypeToken<List<Chave>>() {}.type
            val chaveList = gson.fromJson<List<Chave>>(returnDataServerChave, itemTypeChave)
            chaveDao.insertAll(chaveList.map { it.entityToRoomModel() })
            val itemTypeLocalTrab = object : TypeToken<List<LocalTrab>>() {}.type
            val localTrabList = gson.fromJson<List<LocalTrab>>(returnDataServerLocalTrab, itemTypeLocalTrab)
            localTrabDao.insertAll(localTrabList.map { it.entityToRoomModel() })

            setContent()

            composeTestRule.onNodeWithText("LISTA DE CHAVE").assertIsDisplayed()
            composeTestRule.waitUntilTimeout(10_000)
        }

    @Test
    fun check_return_field_key() =
        runTest {

            val gson = Gson()
            val itemTypeChave = object : TypeToken<List<Chave>>() {}.type
            val chaveList = gson.fromJson<List<Chave>>(returnDataServerChave, itemTypeChave)
            chaveDao.insertAll(chaveList.map { it.entityToRoomModel() })
            val itemTypeLocalTrab = object : TypeToken<List<LocalTrab>>() {}.type
            val localTrabList = gson.fromJson<List<LocalTrab>>(returnDataServerLocalTrab, itemTypeLocalTrab)
            localTrabDao.insertAll(localTrabList.map { it.entityToRoomModel() })

            setContent()

            composeTestRule.waitUntilTimeout(2_000)

            composeTestRule.onNodeWithText("LISTA DE CHAVE").assertIsDisplayed()
            composeTestRule.onNodeWithTag(TAG_FILTER_TEXT_FIELD_CHAVE_LIST_SCREEN).performTextInput("TECNOLOGIA")

            composeTestRule.waitUntilTimeout(10_000)
        }

    private fun setContent() {
        composeTestRule.setContent {
            ChaveListScreen(
                viewModel = hiltViewModel<ChaveListViewModel>(),
                onNavMenuControleList = {},
                onNavMatricColab = {},
                onNavDetalhe = {}
            )
        }
    }

}