package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipResidenciaDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipResidenciaSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipResidenciaSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import java.util.Date

@HiltAndroidTest
class ISaveMovEquipResidenciaTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SaveMovEquipResidencia
    
    @Inject
    lateinit var movEquipResidenciaDao: MovEquipResidenciaDao
    
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    
    @Inject
    lateinit var movEquipResidenciaSharedPreferencesDatasource: MovEquipResidenciaSharedPreferencesDatasource

    @Test
    fun check_return_failure_if_not_have_data_output() =
        runTest {
            val result = usecase(
                typeMov = TypeMovEquip.OUTPUT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipResidencia -> IMovEquipResidenciaRepository.setOutside -> IMovEquipResidenciaRoomDatasource.setOutside",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel.setStatusMovEquipForeignerResidencia(br.com.usinasantafe.pcp.utils.StatusForeigner)' on a null object reference",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_data_mov_and_not_have_config_and_output() =
        runTest {
            movEquipResidenciaDao.insert(
                MovEquipResidenciaRoomModel(
                    matricVigiaMovEquipResidencia = 19759,
                    idLocalMovEquipResidencia = 1,
                    tipoMovEquipResidencia = TypeMovEquip.INPUT,
                    dthrMovEquipResidencia = 1723213270250,
                    motoristaMovEquipResidencia = "MOTORISTA TESTE",
                    veiculoMovEquipResidencia = "VEICULO TESTE",
                    placaMovEquipResidencia = "PLACA TESTE",
                    observMovEquipResidencia = "OBSERV TESTE",
                    statusMovEquipResidencia = StatusData.OPEN,
                    statusSendMovEquipResidencia = StatusSend.SEND,
                    statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                )
            )
            val result = usecase(
                typeMov = TypeMovEquip.OUTPUT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipResidencia",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_data_mov_config_and_without_mov_shared_preferences_and_output() =
        runTest {
            movEquipResidenciaDao.insert(
                MovEquipResidenciaRoomModel(
                    matricVigiaMovEquipResidencia = 19759,
                    idLocalMovEquipResidencia = 1,
                    tipoMovEquipResidencia = TypeMovEquip.INPUT,
                    dthrMovEquipResidencia = 1723213270250,
                    motoristaMovEquipResidencia = "MOTORISTA TESTE",
                    veiculoMovEquipResidencia = "VEICULO TESTE",
                    placaMovEquipResidencia = "PLACA TESTE",
                    observMovEquipResidencia = "OBSERV TESTE",
                    statusMovEquipResidencia = StatusData.OPEN,
                    statusSendMovEquipResidencia = StatusSend.SEND,
                    statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                )
            )
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19759,
                    idLocal = 1,
                ).entityToSharedPreferencesModel()
            )
            val result = usecase(
                typeMov = TypeMovEquip.OUTPUT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipResidencia -> IMovEquipResidenciaRepository.save -> IMovEquipResidenciaSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_if_save_execute_successfully_and_output() =
        runTest {
            movEquipResidenciaDao.insert(
                MovEquipResidenciaRoomModel(
                    matricVigiaMovEquipResidencia = 19759,
                    idLocalMovEquipResidencia = 1,
                    tipoMovEquipResidencia = TypeMovEquip.INPUT,
                    dthrMovEquipResidencia = 1723213270250,
                    motoristaMovEquipResidencia = "MOTORISTA TESTE",
                    veiculoMovEquipResidencia = "VEICULO TESTE",
                    placaMovEquipResidencia = "PLACA TESTE",
                    observMovEquipResidencia = "OBSERV TESTE",
                    statusMovEquipResidencia = StatusData.OPEN,
                    statusSendMovEquipResidencia = StatusSend.SEND,
                    statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                )
            )
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19759,
                    idLocal = 1,
                ).entityToSharedPreferencesModel()
            )
            movEquipResidenciaSharedPreferencesDatasource.save(
                MovEquipResidenciaSharedPreferencesModel(
                    tipoMovEquipResidencia = TypeMovEquip.OUTPUT,
                    dthrMovEquipResidencia = Date(1723213270250),
                    motoristaMovEquipResidencia = "MOTORISTA TESTE",
                    veiculoMovEquipResidencia = "VEICULO TESTE",
                    placaMovEquipResidencia = "PLACA TESTE",
                    observMovEquipResidencia = null,
                )
            )
            val result = usecase(
                typeMov = TypeMovEquip.OUTPUT,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val roomModel1 = movEquipResidenciaDao.getById(1)
            assertEquals(
                1,
                roomModel1.idMovEquipResidencia
            )
            assertEquals(
                TypeMovEquip.INPUT,
                roomModel1.tipoMovEquipResidencia
            )
            assertEquals(
                "OBSERV TESTE",
                roomModel1.observMovEquipResidencia
            )
            assertEquals(
                StatusForeigner.OUTSIDE,
                roomModel1.statusMovEquipForeignerResidencia
            )
            val roomModel2 = movEquipResidenciaDao.getById(2)
            assertEquals(
                2,
                roomModel2.idMovEquipResidencia
            )
            assertEquals(
                TypeMovEquip.OUTPUT,
                roomModel2.tipoMovEquipResidencia
            )
            assertEquals(
                null,
                roomModel2.observMovEquipResidencia
            )
            assertEquals(
                StatusForeigner.OUTSIDE,
                roomModel2.statusMovEquipForeignerResidencia
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_input() =
        runTest {
            val result = usecase(
                typeMov = TypeMovEquip.INPUT,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipResidencia",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_data_config_and_without_mov_shared_preferences_and_input() =
        runTest {
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19759,
                    idLocal = 1,
                ).entityToSharedPreferencesModel()
            )
            val result = usecase(
                typeMov = TypeMovEquip.INPUT,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipResidencia -> IMovEquipResidenciaRepository.save -> IMovEquipResidenciaSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_if_save_execute_successfully_and_input() =
        runTest {
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19759,
                    idLocal = 1,
                ).entityToSharedPreferencesModel()
            )
            movEquipResidenciaSharedPreferencesDatasource.save(
                MovEquipResidenciaSharedPreferencesModel(
                    tipoMovEquipResidencia = TypeMovEquip.INPUT,
                    dthrMovEquipResidencia = Date(1723213270250),
                    motoristaMovEquipResidencia = "MOTORISTA TESTE",
                    veiculoMovEquipResidencia = "VEICULO TESTE",
                    placaMovEquipResidencia = "PLACA TESTE",
                    observMovEquipResidencia = "OBSERV TESTE",
                )
            )
            val result = usecase(
                typeMov = TypeMovEquip.INPUT,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val roomModel1 = movEquipResidenciaDao.getById(1)
            assertEquals(
                1,
                roomModel1.idMovEquipResidencia
            )
            assertEquals(
                TypeMovEquip.INPUT,
                roomModel1.tipoMovEquipResidencia
            )
            assertEquals(
                "OBSERV TESTE",
                roomModel1.observMovEquipResidencia
            )
            assertEquals(
                StatusForeigner.INSIDE,
                roomModel1.statusMovEquipForeignerResidencia
            )
        }
}



