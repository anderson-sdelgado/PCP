package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Before
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*

import org.junit.Test

@HiltAndroidTest
class ISendMovProprioTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SendMovProprioList
    @Inject
    lateinit var movEquipProprioDao: MovEquipProprioDao
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    

    @Test
    fun verify_return_true() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val server = MockWebServer()
        server.start()
        server.enqueue(
            MockResponse().setBody("""[{"idMovEquipProprio":1}]""")
        )
        TestBaseUrl.url = server.url("").toString()
        movEquipProprioDao.insert(movEquipProprioRoomModel)
        configSharedPreferencesDatasource.save(
            Config(
                idServ = 1,
                number = 16997417840,
                version = "6.00",
                password = "12345"
            ).entityToSharedPreferencesModel()
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        val listInput = result.getOrNull()!!
        assertEquals(
            1,
            listInput[0].idMovEquipProprio
        )
    }
    

    @Test
    fun verify_return_failure_usecase_if_not_have_mov_send() = runTest {
        val server = MockWebServer()
        server.start()
        server.enqueue(
            MockResponse().setBody("""[{"idMovEquipProprio":1}]""")
        )
        TestBaseUrl.url = server.url("").toString()
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISendMovProprioList",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            NullPointerException().toString(),
            result.exceptionOrNull()!!.cause.toString()
        )
    }
    

    @Test
    fun verify_return_failure_usecase_if_not_have_config() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val server = MockWebServer()
        server.start()
        server.enqueue(
            MockResponse().setBody("""[{"idMovEquipProprio":1}]""")
        )
        TestBaseUrl.url = server.url("").toString()
        movEquipProprioDao.insert(movEquipProprioRoomModel)
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISendMovProprioList",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            NullPointerException().toString(),
            result.exceptionOrNull()!!.cause.toString()
        )
    }
    

    @Test
    fun verify_return_failure_datasource() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val server = MockWebServer()
        server.start()
        server.enqueue(
            MockResponse().setResponseCode(404)
        )
        TestBaseUrl.url = server.url("").toString()
        movEquipProprioDao.insert(movEquipProprioRoomModel)
        configSharedPreferencesDatasource.save(
            Config(
                idServ = 1,
                number = 16997417840,
                version = "6.00",
                password = "12345"
            ).entityToSharedPreferencesModel()
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISendMovProprioList -> IMovEquipProprioRepository.send -> IMovEquipProprioRetrofitDatasource.send",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            NullPointerException().toString(),
            result.exceptionOrNull()!!.cause.toString()
        )
    }
    

    @Test
    fun verify_return_failure_datasource_return_empty() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val server = MockWebServer()
        server.start()
        server.enqueue(
            MockResponse().setBody("")
        )
        TestBaseUrl.url = server.url("").toString()
        movEquipProprioDao.insert(movEquipProprioRoomModel)
        configSharedPreferencesDatasource.save(
            Config(
                idServ = 1,
                number = 16997417840,
                version = "6.00",
                password = "12345"
            ).entityToSharedPreferencesModel()
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISendMovProprioList -> IMovEquipProprioRepository.send -> IMovEquipProprioRetrofitDatasource.send",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.io.EOFException: End of input at line 1 column 1 path \$",
            result.exceptionOrNull()!!.cause.toString()
        )
    }
}



