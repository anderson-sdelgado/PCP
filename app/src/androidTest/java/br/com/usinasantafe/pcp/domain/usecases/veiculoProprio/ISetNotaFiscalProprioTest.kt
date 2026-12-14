package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipProprioSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class ISetNotaFiscalProprioTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetNotaFiscalProprio
    @Inject
    lateinit var movEquipProprioSharedPreferencesDatasource: MovEquipProprioSharedPreferencesDatasource
    @Inject
    lateinit var movEquipProprioDao: MovEquipProprioDao

    

    @Test
    fun check_return_failure_if_nota_fiscal_is_not_number_flowapp_add() = runTest {
        val result = usecase(
            notaFiscal = "123456a",
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISetNotaFiscalProprio",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "For input string: \"123456a\"",
            result.exceptionOrNull()!!.cause!!.message
        )
    }

    @Test
    fun check_return_failure_if_nota_fiscal_is_not_number_flowapp_change() = runTest {
        val result = usecase(
            notaFiscal = "123456a",
            flowApp = FlowApp.CHANGE,
            id = 1
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISetNotaFiscalProprio",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "For input string: \"123456a\"",
            result.exceptionOrNull()!!.cause!!.message
        )
    }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_equip_proprio_internal_flowapp_add() = runTest {
        val exception = try {
            usecase(
                notaFiscal = "123456",
                flowApp = FlowApp.ADD,
                id = 0
            )
            null
        } catch (exception: Exception){
            exception
        }
        assertEquals(
            null,
            exception
        )
    }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_equip_proprio_internal_flowapp_change() = runTest {
        val exception = try {
            usecase(
                notaFiscal = "123456",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            null
        } catch (exception: Exception){
            exception
        }
        assertEquals(
            null,
            exception
        )
    }

    @Test
    fun check_return_true_if_SetNotaFiscalProprio_execute_success_flowapp_add() = runTest {
        movEquipProprioSharedPreferencesDatasource.start(TypeMovEquip.INPUT)
        val result = usecase(
            notaFiscal = "123456",
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val resultMov = movEquipProprioSharedPreferencesDatasource.get()
        assertEquals(
            123456,
            resultMov.getOrNull()!!.notaFiscalMovEquipProprio
        )
    }

    @Test
    fun check_return_true_if_SetNotaFiscalProprio_execute_success_flowapp_change() = runTest {
        movEquipProprioDao.insert(
            MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 18017,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SENDING
            )
        )
        val result = usecase(
            notaFiscal = "123456",
            flowApp = FlowApp.CHANGE,
            id = 1
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val resultMov = movEquipProprioDao.getById(1)
        assertEquals(
            123456,
            resultMov.notaFiscalMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            resultMov.statusSendMovEquipProprio
        )
    }
}



