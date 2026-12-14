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
class ISetIdChaveMovTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetIdChaveMovChave
    @Inject
    lateinit var movChaveSharedPreferencesDatasource: IMovChaveSharedPreferencesDatasource
    @Inject
    lateinit var movChaveDao: MovChaveDao

    

    @Test
    fun check_return_failure_if_not_have_started_mov_chave_add() =
        runTest {
            val result = usecase(
                idChave = 1,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdChaveMovChave -> IMovChaveRepository.setIdChave -> IMovChaveSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned_add() =
        runTest {
            movChaveSharedPreferencesDatasource.save(MovChaveSharedPreferencesModel())
            val result = usecase(
                idChave = 1,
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
                1,
                movChave.idChaveMovChave
            )
        }

    @Test
    fun check_return_failure_if_not_have_started_mov_chave_change() =
        runTest {
            val result = usecase(
                idChave = 1,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdChaveMovChave -> IMovChaveRepository.setIdChave -> IMovChaveRoomDatasource.setIdChave",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel.setIdChaveMovChave(int)' on a null object reference",
                result.exceptionOrNull()!!.cause!!.toString()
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
                1,
                modelBefore.idChaveMovChave
            )
            val result = usecase(
                idChave = 2,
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
            Assert.assertEquals(
                2,
                modelAfter.idChaveMovChave
            )
        }
}