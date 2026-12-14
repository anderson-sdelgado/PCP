package br.com.usinasantafe.pcp.domain.usecases.chave
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveDao
import br.com.usinasantafe.pcp.external.sharedpreferences.datasource.IMovChaveSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovChaveSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import java.util.Date
import kotlin.test.assertEquals

@HiltAndroidTest
class ISetMatricColabMovChaveTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetMatricColabMovChave
    @Inject
    lateinit var movChaveSharedPreferencesDatasource: IMovChaveSharedPreferencesDatasource
    @Inject
    lateinit var movChaveDao: MovChaveDao

    

    @Test
    fun check_return_failure_if_not_have_started_mov_chave() =
        runTest {
            val result = usecase(
                matricColab = "19759",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricColabMovChave -> IMovChaveRepository.setMatricColab -> IMovChaveSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_failure_if_matric_incorrect() =
        runTest {
            val result = usecase(
                matricColab = "19759Asada",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricColabMovChave",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "For input string: \"19759Asada\"",
                result.exceptionOrNull()!!.cause!!.message
            )
        }

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            movChaveSharedPreferencesDatasource.save(MovChaveSharedPreferencesModel())
            val result = usecase(
                matricColab = "19759",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val resultGet = movChaveSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val movChave = resultGet.getOrNull()!!
            assertEquals(
                19759,
                movChave.matricColabMovChave
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_chave_room_add() =
        runTest {
            val result = usecase(
                matricColab = "100",
                flowApp = FlowApp.CHANGE,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricColabMovChave -> IMovChaveRepository.setMatricColab -> IMovChaveRoomDatasource.setMatricColab",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel.setMatricColabMovChave(int)' on a null object reference",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned_change() =
        runTest {
            val roomModel = MovChaveRoomModel(
                idMovChave = 1,
                dthrMovChave = Date().time,
                tipoMovChave = TypeMovKey.REMOVE,
                matricVigiaMovChave = 19759,
                idLocalMovChave = 1,
                idChaveMovChave = 1,
                matricColabMovChave = 19035,
                observMovChave = "OBSERV",
                statusMovChave = StatusData.OPEN,
                statusSendMovChave = StatusSend.SEND,
                statusForeignerMovChave = StatusForeigner.INSIDE,
                uuidMainMovChave = "UUID"
            )
            movChaveDao.insert(roomModel)
            val modelBefore = movChaveDao.getById(1)
            Assert.assertEquals(
                19035,
                modelBefore.matricColabMovChave
            )
            val result = usecase(
                matricColab = "18017",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()
            )
            val modelAfter = movChaveDao.getById(1)
            assertEquals(
                18017,
                modelAfter.matricColabMovChave
            )
        }
}



