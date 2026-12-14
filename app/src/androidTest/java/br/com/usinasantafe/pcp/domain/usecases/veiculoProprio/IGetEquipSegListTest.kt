package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.stable.EquipDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipProprioEquipSegSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.EquipRoomModel
import br.com.usinasantafe.pcp.lib.FlowApp
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class IGetEquipSegListTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetEquipSegList
    @Inject
    lateinit var movEquipProprioEquipSegSharedPreferencesDatasource: MovEquipProprioEquipSegSharedPreferencesDatasource
    @Inject
    lateinit var equipDao: EquipDao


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
    fun check_return_error_if_not_have_data_in_equip_table() = runTest {
        movEquipProprioEquipSegSharedPreferencesDatasource.add(10)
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
        movEquipProprioEquipSegSharedPreferencesDatasource.add(10)
        equipDao.insertAll(
            listOf(
                EquipRoomModel(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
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
            100,
            result.getOrNull()!![0].nroEquip
        )
    }

}



