package br.com.usinasantafe.pcp.domain.usecases.chave
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovChaveSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovChaveSharedPreferencesModel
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
class ISaveMovChaveTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SaveMovChave
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    @Inject
    lateinit var movChaveSharedPreferencesDatasource: MovChaveSharedPreferencesDatasource
    @Inject
    lateinit var movChaveDao: MovChaveDao


    

    @Test
    fun check_return_failure_if_not_have_data_in_config_remove() =
        runTest {
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_chave_shared_preferences_remove() =
        runTest {
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19035,
                    idLocal = 1
                ).entityToSharedPreferencesModel()
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IMovChaveRepository.save -> IMovChaveSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned_remove() =
        runTest {
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19035,
                    idLocal = 1
                ).entityToSharedPreferencesModel()
            )
            movChaveSharedPreferencesDatasource.save(
                MovChaveSharedPreferencesModel(
                    dthrMovChave = Date(),
                    tipoMovChave = TypeMovKey.REMOVE,
                    idChaveMovChave = 1,
                    matricColabMovChave = 19759,
                    observMovChave = "TESTE"
                )
            )
            val listBefore = movChaveDao.listByStatusForeigner(StatusForeigner.INSIDE)
            assertEquals(
                0,
                listBefore.size
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val listAfter = movChaveDao.listByStatusForeigner(StatusForeigner.INSIDE)
            assertEquals(
                1,
                listAfter.size
            )
            val movChave = listAfter[0]
            assertEquals(
                1,
                movChave.idChaveMovChave
            )
            assertEquals(
                19759,
                movChave.matricColabMovChave
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_room_receipt() =
        runTest {
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IMovChaveRepository.setOutside -> IMovChaveRoomDatasource.setOutside",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel.setStatusForeignerMovChave(br.com.usinasantafe.pcp.utils.StatusForeigner)' on a null object reference",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_config_receipt() =
        runTest {
            movChaveDao.insert(
                MovChaveRoomModel(
                    idChaveMovChave = 1,
                    matricVigiaMovChave = 19035,
                    dthrMovChave = Date().time,
                    tipoMovChave = TypeMovKey.REMOVE,
                    idLocalMovChave = 1,
                    matricColabMovChave = 19759,
                    observMovChave = "TESTE",
                    statusForeignerMovChave = StatusForeigner.INSIDE,
                    statusSendMovChave = StatusSend.SEND,
                    statusMovChave = StatusData.OPEN,
                    uuidMainMovChave = "UUID"
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_chave_shared_preferences_receipt() =
        runTest {
            movChaveDao.insert(
                MovChaveRoomModel(
                    idChaveMovChave = 1,
                    matricVigiaMovChave = 19035,
                    dthrMovChave = Date().time,
                    tipoMovChave = TypeMovKey.REMOVE,
                    idLocalMovChave = 1,
                    matricColabMovChave = 19759,
                    observMovChave = "TESTE",
                    statusForeignerMovChave = StatusForeigner.INSIDE,
                    statusSendMovChave = StatusSend.SEND,
                    statusMovChave = StatusData.OPEN,
                    uuidMainMovChave = "UUID"
                )
            )
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19035,
                    idLocal = 1
                ).entityToSharedPreferencesModel()
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IMovChaveRepository.save -> IMovChaveSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned_receipt() =
        runTest {
            movChaveDao.insert(
                MovChaveRoomModel(
                    idChaveMovChave = 1,
                    matricVigiaMovChave = 19035,
                    dthrMovChave = Date().time,
                    tipoMovChave = TypeMovKey.REMOVE,
                    idLocalMovChave = 1,
                    matricColabMovChave = 19759,
                    observMovChave = "TESTE",
                    statusForeignerMovChave = StatusForeigner.INSIDE,
                    statusSendMovChave = StatusSend.SEND,
                    statusMovChave = StatusData.OPEN,
                    uuidMainMovChave = "UUID"
                )
            )
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19035,
                    idLocal = 1
                ).entityToSharedPreferencesModel()
            )
            movChaveSharedPreferencesDatasource.save(
                MovChaveSharedPreferencesModel(
                    dthrMovChave = Date(),
                    tipoMovChave = TypeMovKey.RECEIPT,
                    idChaveMovChave = 1,
                    matricColabMovChave = 18017,
                    observMovChave = "TESTE RETORNO"
                )
            )
            val listBefore = movChaveDao.listByStatusForeigner(StatusForeigner.INSIDE)
            assertEquals(
                1,
                listBefore.size
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val listAfter = movChaveDao.listByStatusForeigner(StatusForeigner.INSIDE)
            assertEquals(
                0,
                listAfter.size
            )
            val listOpen = movChaveDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                2,
                listOpen.size
            )
            val movChave1 = listOpen[0]
            assertEquals(
                1,
                movChave1.idMovChave
            )
            assertEquals(
                1,
                movChave1.idChaveMovChave
            )
            assertEquals(
                19759,
                movChave1.matricColabMovChave
            )
            assertEquals(
                StatusForeigner.OUTSIDE,
                movChave1.statusForeignerMovChave
            )
            val movChave2 = listOpen[1]
            assertEquals(
                2,
                movChave2.idMovChave
            )
            assertEquals(
                1,
                movChave2.idChaveMovChave
            )
            assertEquals(
                18017,
                movChave2.matricColabMovChave
            )
            assertEquals(
                StatusForeigner.OUTSIDE,
                movChave2.statusForeignerMovChave
            )
        }

}



