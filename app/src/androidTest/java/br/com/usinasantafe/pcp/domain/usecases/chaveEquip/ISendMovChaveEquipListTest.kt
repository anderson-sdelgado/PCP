package br.com.usinasantafe.pcp.domain.usecases.chaveEquip
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Before
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveEquipDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveEquipRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Test
import java.util.Date
import kotlin.test.assertEquals

@HiltAndroidTest
class ISendMovChaveEquipListTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SendMovChaveEquipList
    @Inject
    lateinit var movChaveEquipDao: MovChaveEquipDao
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    

    @Test
    fun check_return_failure_if_not_have_data_in_mov_chave_equip_table() =
        runTest {
            val server = MockWebServer()
            server.start()
            TestBaseUrl.url = server.url("").toString()
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISendMovChaveEquipList",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }
    

    @Test
    fun check_return_failure_if_not_have_data_in_config() =
        runTest {
            val server = MockWebServer()
            server.start()
            TestBaseUrl.url = server.url("").toString()
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    matricVigiaMovChaveEquip = 19035,
                    idLocalMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISendMovChaveEquipList",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }
    

    @Test
    fun check_return_failure_if_not_return_data_from_api() =
        runTest {
            val server = MockWebServer()
            server.start()
            TestBaseUrl.url = server.url("").toString()
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    matricVigiaMovChaveEquip = 19035,
                    idLocalMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            configSharedPreferencesDatasource.save(
                Config(
                    number = 16997417840,
                    version = "1.00",
                    idServ = 1
                ).entityToSharedPreferencesModel()
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISendMovChaveEquipList -> IMovChaveEquipRepository.send -> IMovChaveEquipRetrofitDatasource.send",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.util.concurrent.CancellationException: The test timed out",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }
    

    @Test
    fun verify_return_failure_datasource_return_empty() =
        runTest {
            val server = MockWebServer()
            server.start()
            server.enqueue(
                MockResponse().setBody("")
            )
            TestBaseUrl.url = server.url("").toString()
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    matricVigiaMovChaveEquip = 19035,
                    idLocalMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            configSharedPreferencesDatasource.save(
                Config(
                    number = 16997417840,
                    version = "1.00",
                    idServ = 1
                ).entityToSharedPreferencesModel()
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISendMovChaveEquipList -> IMovChaveEquipRepository.send -> IMovChaveEquipRetrofitDatasource.send",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.io.EOFException: End of input at line 1 column 1 path \$",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }
    

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            val server = MockWebServer()
            server.start()
            server.enqueue(
                MockResponse().setBody(
                    """[{"idMovChaveEquip":1}]"""
                )
            )
            TestBaseUrl.url = server.url("").toString()
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    matricVigiaMovChaveEquip = 19035,
                    idLocalMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            configSharedPreferencesDatasource.save(
                Config(
                    number = 16997417840,
                    version = "1.00",
                    idServ = 1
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
                listInput.size
            )
            val input = listInput[0]
            assertEquals(
                1,
                input.idMovChaveEquip
            )
        }
}



