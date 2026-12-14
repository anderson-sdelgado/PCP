package br.com.usinasantafe.pcp.domain.usecases.chaveEquip
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveEquipDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveEquipRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Test
import java.util.Date
import kotlin.test.assertEquals

@HiltAndroidTest
class ISetStatusSentMovChaveEquipTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetStatusSentMovChaveEquip
    @Inject
    lateinit var movChaveEquipDao: MovChaveEquipDao

    

    @Test
    fun check_return_failure_if_not_have_data() =
        runTest {
            val result = usecase(
                list = listOf(
                    MovChaveEquip(
                        idMovChaveEquip = 1,
                    )
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetStatusSentMovChaveEquip -> IMovChaveEquipRepository.setSent -> IMovChaveEquipRoomDatasource.setSent",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveEquipRoomModel.setStatusSendMovChaveEquip(br.com.usinasantafe.pcp.utils.StatusSend)' on a null object reference",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val listBefore = movChaveEquipDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                1,
                listBefore.size
            )
            val entityBefore = listBefore[0]
            assertEquals(
                StatusSend.SEND,
                entityBefore.statusSendMovChaveEquip
            )
            val result = usecase(
                list = listOf(
                    MovChaveEquip(
                        idMovChaveEquip = 1,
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
            val listAfter = movChaveEquipDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                1,
                listAfter.size
            )
            val entityAfter = listAfter[0]
            assertEquals(
                StatusSend.SENT,
                entityAfter.statusSendMovChaveEquip
            )
        }
}



