package br.com.usinasantafe.pcp.domain.usecases.chaveEquip
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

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
import kotlin.test.assertEquals

@HiltAndroidTest
class ICloseAllMovChaveEquipTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CloseAllMovChaveEquip
    @Inject
    lateinit var movChaveEquipDao: MovChaveEquipDao

    

    @Test
    fun check_return_true_if_not_have_mov_open() =
        runTest {
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()
            )
        }

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            val roomModel1 = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                matricVigiaMovChaveEquip = 19759,
                dthrMovChaveEquip =
                1723213270250,
                tipoMovChaveEquip = TypeMovKey.REMOVE,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                observMovChaveEquip = "Teste",
                uuidMainMovChaveEquip = "UUID"
            )
            val roomModel2 = MovChaveEquipRoomModel(
                idMovChaveEquip = 2,
                matricVigiaMovChaveEquip = 19759,
                dthrMovChaveEquip =
                1723213270250,
                tipoMovChaveEquip = TypeMovKey.REMOVE,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                observMovChaveEquip = "Teste",
                uuidMainMovChaveEquip = "UUID"
            )
            movChaveEquipDao.insert(roomModel1)
            movChaveEquipDao.insert(roomModel2)
            val roomModelBefore1 =
                movChaveEquipDao.getById(1)
            assertEquals(
                StatusData.OPEN,
                roomModelBefore1.statusMovChaveEquip
            )
            val roomModelBefore2 =
                movChaveEquipDao.getById(2)
            assertEquals(
                StatusData.OPEN,
                roomModelBefore2.statusMovChaveEquip
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()
            )
            val roomModelAfter1 =
                movChaveEquipDao.getById(1)
            assertEquals(
                StatusData.CLOSE,
                roomModelAfter1.statusMovChaveEquip
            )
            val roomModelAfter2 =
                movChaveEquipDao.getById(2)
            assertEquals(
                StatusData.CLOSE,
                roomModelAfter2.statusMovChaveEquip
            )
        }

}



