package br.com.usinasantafe.pcp.domain.usecases.chave
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Before
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Test
import kotlin.test.assertEquals

@HiltAndroidTest
class ISendMovChaveListTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SendMovChaveList
    @Inject
    lateinit var movChaveDao: MovChaveDao
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    

    @Test
    fun check_return_failure_if_not_have_data_in_mov_chave_table() =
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
                "ISendMovChaveList",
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
            movChaveDao.insert(
                MovChaveRoomModel(
                    idMovChave = 1,
                    uuidMainMovChave = "UUID",
                    dthrMovChave = 123456789,
                    tipoMovChave = TypeMovKey.REMOVE,
                    matricVigiaMovChave = 19759,
                    idLocalMovChave = 1,
                    idChaveMovChave = 1,
                    matricColabMovChave = 19035,
                    observMovChave = "OBSERV",
                    statusMovChave = StatusData.OPEN,
                    statusSendMovChave = StatusSend.SEND,
                    statusForeignerMovChave = StatusForeigner.INSIDE
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISendMovChaveList",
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
            movChaveDao.insert(
                MovChaveRoomModel(
                    idMovChave = 1,
                    uuidMainMovChave = "UUID",
                    dthrMovChave = 123456789,
                    tipoMovChave = TypeMovKey.REMOVE,
                    matricVigiaMovChave = 19759,
                    idLocalMovChave = 1,
                    idChaveMovChave = 1,
                    matricColabMovChave = 19035,
                    observMovChave = "OBSERV",
                    statusMovChave = StatusData.OPEN,
                    statusSendMovChave = StatusSend.SEND,
                    statusForeignerMovChave = StatusForeigner.INSIDE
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
                "ISendMovChaveList -> IMovChaveRepository.send -> IMovChaveRetrofitDatasource.send",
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
            movChaveDao.insert(
                MovChaveRoomModel(
                    idMovChave = 1,
                    uuidMainMovChave = "UUID",
                    dthrMovChave = 123456789,
                    tipoMovChave = TypeMovKey.REMOVE,
                    matricVigiaMovChave = 19759,
                    idLocalMovChave = 1,
                    idChaveMovChave = 1,
                    matricColabMovChave = 19035,
                    observMovChave = "OBSERV",
                    statusMovChave = StatusData.OPEN,
                    statusSendMovChave = StatusSend.SEND,
                    statusForeignerMovChave = StatusForeigner.INSIDE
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
                "ISendMovChaveList -> IMovChaveRepository.send -> IMovChaveRetrofitDatasource.send",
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
                    """[{"idMovChave":1}]"""
                )
            )
            TestBaseUrl.url = server.url("").toString()
            movChaveDao.insert(
                MovChaveRoomModel(
                    idMovChave = 1,
                    uuidMainMovChave = "UUID",
                    dthrMovChave = 123456789,
                    tipoMovChave = TypeMovKey.REMOVE,
                    matricVigiaMovChave = 19759,
                    idLocalMovChave = 1,
                    idChaveMovChave = 1,
                    matricColabMovChave = 19035,
                    observMovChave = "OBSERV",
                    statusMovChave = StatusData.OPEN,
                    statusSendMovChave = StatusSend.SEND,
                    statusForeignerMovChave = StatusForeigner.INSIDE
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
                input.idMovChave
            )
        }

}



