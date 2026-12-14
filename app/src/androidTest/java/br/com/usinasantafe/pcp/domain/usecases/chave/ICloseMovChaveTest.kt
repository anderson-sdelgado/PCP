package br.com.usinasantafe.pcp.domain.usecases.chave
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@HiltAndroidTest
class ICloseMovChaveTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CloseMovChave

    @Inject
    lateinit var movChaveDao: MovChaveDao

    @Test
    fun check_return_failure_if_not_have_data() =
        runTest {
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ICloseMovChave -> IMovChaveRepository.setClose -> IMovChaveRoomDatasource.setClose",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel.setStatusMovChave(br.com.usinasantafe.pcp.utils.StatusData)' on a null object reference",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            val roomModel1 = MovChaveRoomModel(
                idMovChave = 1,
                matricVigiaMovChave = 19759,
                dthrMovChave =
                1723213270250,
                tipoMovChave = TypeMovKey.REMOVE,
                idLocalMovChave = 1,
                idChaveMovChave = 1,
                matricColabMovChave = 19035,
                statusMovChave = StatusData.OPEN,
                statusSendMovChave = StatusSend.SEND,
                statusForeignerMovChave = StatusForeigner.INSIDE,
                observMovChave = "Teste",
                uuidMainMovChave = "UUID"
            )
            movChaveDao.insert(roomModel1)
            val roomModelBefore1 =
                movChaveDao.getById(1)
            assertEquals(
                StatusData.OPEN,
                roomModelBefore1.statusMovChave
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
            val roomModelAfter1 =
                movChaveDao.getById(1)
            assertEquals(
                StatusData.CLOSE,
                roomModelAfter1.statusMovChave
            )
        }
}



