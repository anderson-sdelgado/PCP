package br.com.usinasantafe.pcp.domain.usecases.chaveEquip
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.stable.EquipDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveEquipDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovChaveEquipSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.EquipRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveEquipRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovChaveEquipSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.FlowApp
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
class ISetIdEquipMovChaveEquipTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetIdEquipMovChaveEquip
    @Inject
    lateinit var equipDao: EquipDao
    @Inject
    lateinit var movChaveEquipSharedPreferencesDatasource: MovChaveEquipSharedPreferencesDatasource
    @Inject
    lateinit var movChavEquipeDao: MovChaveEquipDao

    

    @Test
    fun check_return_failure_if_not_have_data_in_equip_table() =
        runTest {
            val result = usecase(
                nroEquip = "1",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdEquipMovChaveEquip -> IEquipRepository.getId",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception: Id is 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_chave_equip_shared_preferences_add() =
        runTest {
            equipDao.insertAll(
                listOf(
                    EquipRoomModel(
                        idEquip = 1,
                        nroEquip = 100,
                        descrEquip = "TESTE"
                    )
                )
            )
            val result = usecase(
                nroEquip = "100",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdEquipMovChaveEquip -> IMovChaveEquipRepository.setIdEquip -> IMovChaveEquipSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned_add() =
        runTest {
            equipDao.insertAll(
                listOf(
                    EquipRoomModel(
                        idEquip = 1,
                        nroEquip = 100,
                        descrEquip = "TESTE"
                    )
                )
            )
            movChaveEquipSharedPreferencesDatasource.save(MovChaveEquipSharedPreferencesModel())
            val resultGetBefore = movChaveEquipSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetBefore.isSuccess
            )
            val modelBefore = resultGetBefore.getOrNull()
            assertEquals(
                null,
                modelBefore!!.idEquipMovChaveEquip
            )
            val result = usecase(
                nroEquip = "100",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val resultGetAfter = movChaveEquipSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetAfter.isSuccess
            )
            val modelAfter = resultGetAfter.getOrNull()
            assertEquals(
                1,
                modelAfter!!.idEquipMovChaveEquip
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_chave_equip_room_add() =
        runTest {
            equipDao.insertAll(
                listOf(
                    EquipRoomModel(
                        idEquip = 1,
                        nroEquip = 100,
                        descrEquip = "TESTE"
                    )
                )
            )
            val result = usecase(
                nroEquip = "100",
                flowApp = FlowApp.CHANGE,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdEquipMovChaveEquip -> IMovChaveEquipRepository.setIdEquip -> IMovChaveEquipRoomDatasource.setIdEquip",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveEquipRoomModel.setIdEquipMovChaveEquip(int)' on a null object reference",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned_change() =
        runTest {
            equipDao.insertAll(
                listOf(
                    EquipRoomModel(
                        idEquip = 2,
                        nroEquip = 100,
                        descrEquip = "TESTE"
                    )
                )
            )
            movChavEquipeDao.insert(
                MovChaveEquipRoomModel(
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
            val listRoomBefore = movChavEquipeDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                1,
                listRoomBefore.size
            )
            val entityRoomBefore = listRoomBefore[0]
            assertEquals(
                1,
                entityRoomBefore.idEquipMovChaveEquip
            )
            val result = usecase(
                nroEquip = "100",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val listRoomAfter = movChavEquipeDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                1,
                listRoomAfter.size
            )
            val entityRoomAfter = listRoomAfter[0]
            assertEquals(
                2,
                entityRoomAfter.idEquipMovChaveEquip
            )
        }
}



