package br.com.usinasantafe.pcp.domain.usecases.chave
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.MovChave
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
class ISetStatusSentMovChaveTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetStatusSentMovChave
    @Inject
    lateinit var movChaveDao: MovChaveDao

    

    @Test
    fun check_return_failure_if_not_have_data() =
        runTest {
            val result = usecase(
                list = listOf(
                    MovChave(
                        idMovChave = 1,
                    )
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetObservMovChave -> IMovChaveRepository.setSent -> IMovChaveRoomDatasource.setSent",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel.setStatusSendMovChave(br.com.usinasantafe.pcp.utils.StatusSend)' on a null object reference",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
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
            val listBefore = movChaveDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                1,
                listBefore.size
            )
            val entityBefore = listBefore[0]
            assertEquals(
                StatusSend.SEND,
                entityBefore.statusSendMovChave
            )
            val result = usecase(
                list = listOf(
                    MovChave(
                        idMovChave = 1,
                    )
                )
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()
            )
            val listAfter = movChaveDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                1,
                listAfter.size
            )
            val entityAfter = listAfter[0]
            assertEquals(
                StatusSend.SENT,
                entityAfter.statusSendMovChave
            )
        }

}