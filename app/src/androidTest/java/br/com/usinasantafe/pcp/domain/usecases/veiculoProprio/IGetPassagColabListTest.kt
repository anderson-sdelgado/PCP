package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.stable.ColabDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipProprioPassagSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.ColabRoomModel
import br.com.usinasantafe.pcp.lib.FlowApp
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class IGetPassagColabListTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetPassagColabList
    @Inject
    lateinit var movEquipProprioPassagSharedPreferencesDatasource: MovEquipProprioPassagSharedPreferencesDatasource
    @Inject
    lateinit var colabDao: ColabDao


    @Test
    fun check_return_error() = runTest {
        val exception = try {
            usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            null
        } catch (exception: Exception) {
            exception
        }
        assertEquals(
            null,
            exception
        )
    }

    @Test
    fun check_return_error_if_not_have_data_in_colab_table() = runTest {
        movEquipProprioPassagSharedPreferencesDatasource.add(19759)
        val exception = try {
            usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            null
        } catch (exception: Exception) {
            exception
        }
        assertEquals(
            null,
            exception
        )
    }

    @Test
    fun check_return_list_if_process_execute_successfully() = runTest {
        movEquipProprioPassagSharedPreferencesDatasource.add(19759)
        colabDao.insertAll(
            listOf(
                ColabRoomModel(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                )
            )
        )
        val result =
            usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            1,
            result.getOrNull()!!.size
        )
        assertEquals(
            19759,
            result.getOrNull()!![0].matricColab
        )
    }

}



