package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipResidenciaDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipResidenciaSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipResidenciaSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class ISetMotoristaResidenciaTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetMotoristaResidencia
    @Inject
    lateinit var movEquipResidenciaSharedPreferencesDatasource: MovEquipResidenciaSharedPreferencesDatasource
    @Inject
    lateinit var movEquipResidenciaDao: MovEquipResidenciaDao

    

    @Test
    fun check_return_failure_if_not_have_data_and_flow_add() =
        runTest {
            val result = usecase(
                motorista = "Teste Motorista",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMotoristaResidencia -> IMovEquipResidenciaRepository.setMotorista -> IMovEquipResidenciaSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_and_flow_change() =
        runTest {
            val result = usecase(
                motorista = "Teste Motorista",
                flowApp = FlowApp.CHANGE,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMotoristaResidencia -> IMovEquipResidenciaRepository.setMotorista -> IMovEquipResidenciaRoomDatasource.setMotorista",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel.setMotoristaMovEquipResidencia(java.lang.String)' on a null object reference",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_if_set_motorista_execute_success_and_flow_add_and_field_was_null() =
        runTest {
            movEquipResidenciaSharedPreferencesDatasource.save(
                MovEquipResidenciaSharedPreferencesModel()
            )
            val resultGetBefore = movEquipResidenciaSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetBefore.isSuccess
            )
            val entityBefore = resultGetBefore.getOrNull()
            assertEquals(
                null,
                entityBefore?.motoristaMovEquipResidencia
            )
            val result = usecase(
                motorista = "Teste Motorista",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val resultGetAfter = movEquipResidenciaSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetAfter.isSuccess
            )
            val entityAfter = resultGetAfter.getOrNull()!!
            assertEquals(
                "Teste Motorista",
                entityAfter.motoristaMovEquipResidencia
            )
        }

    @Test
    fun check_return_true_if_set_motorista_execute_success_and_flow_add() =
        runTest {
            movEquipResidenciaSharedPreferencesDatasource.save(
                MovEquipResidenciaSharedPreferencesModel(
                    motoristaMovEquipResidencia = "Teste"
                )
            )
            val resultGetBefore = movEquipResidenciaSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetBefore.isSuccess
            )
            val entityBefore = resultGetBefore.getOrNull()
            assertEquals(
                "Teste",
                entityBefore?.motoristaMovEquipResidencia
            )
            val result = usecase(
                motorista = "Teste Motorista",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val resultGetAfter = movEquipResidenciaSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetAfter.isSuccess
            )
            val entityAfter = resultGetAfter.getOrNull()!!
            assertEquals(
                "Teste Motorista",
                entityAfter.motoristaMovEquipResidencia
            )
        }

    @Test
    fun check_return_true_if_set_placa_execute_success_and_flow_change() =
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
            val entityBefore = movEquipResidenciaDao.getById(1)
            assertEquals(
                "MOTORISTA TESTE",
                entityBefore.motoristaMovEquipResidencia
            )
            val result = usecase(
                motorista = "Teste Motorista",
                flowApp = FlowApp.CHANGE,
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
            val entityAfter = movEquipResidenciaDao.getById(1)
            assertEquals(
                "Teste Motorista",
                entityAfter.motoristaMovEquipResidencia
            )
        }
}



