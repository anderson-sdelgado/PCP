package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipResidenciaDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel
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
class ISetStatusSentMovResidenciaTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetStatusSentMovResidencia
    @Inject
    lateinit var movEquipResidenciaDao: MovEquipResidenciaDao

    

    @Test
    fun check_return_failure_if_not_have_data() =
        runTest {
            val list = listOf(
                MovEquipResidencia(
                    idMovEquipResidencia = 1
                ),
                MovEquipResidencia(
                    idMovEquipResidencia = 2
                )
            )
            val result = usecase(list)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetStatusSentMovResidencia -> IMovEquipResidenciaRepository.setSent -> IMovEquipResidenciaRoomDatasource.setSent",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel.setStatusSendMovEquipResidencia(br.com.usinasantafe.pcp.utils.StatusSend)' on a null object reference",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_if_set_status_sent_execute_success_and_check_data() =
        runTest {
            movEquipResidenciaDao.insert(
                MovEquipResidenciaRoomModel(
                    idMovEquipResidencia = 1,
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
            movEquipResidenciaDao.insert(
                MovEquipResidenciaRoomModel(
                    idMovEquipResidencia = 2,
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
            val list = listOf(
                MovEquipResidencia(
                    idMovEquipResidencia = 1
                ),
                MovEquipResidencia(
                    idMovEquipResidencia = 2
                )
            )
            val result = usecase(list)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val entity1 = movEquipResidenciaDao.getById(1)
            assertEquals(
                StatusSend.SENT,
                entity1.statusSendMovEquipResidencia
            )
            val entity2 = movEquipResidenciaDao.getById(2)
            assertEquals(
                StatusSend.SENT,
                entity2.statusSendMovEquipResidencia
            )
        }
}



