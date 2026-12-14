package br.com.usinasantafe.pcp.domain.usecases.common
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveEquipDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipResidenciaDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveEquipRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class ICloseAllMovTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CloseAllMov
    @Inject
    lateinit var movEquipProprioDao: MovEquipProprioDao
    @Inject
    lateinit var movEquipVisitTercDao: MovEquipVisitTercDao
    @Inject
    lateinit var movEquipResidenciaDao: MovEquipResidenciaDao
    @Inject
    lateinit var movChaveDao: MovChaveDao
    @Inject
    lateinit var movChaveEquipDao: MovChaveEquipDao

    

    @Test
    fun check_return_true_if_not_have_mov_open() = runTest {
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
    }

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            movEquipProprioDao.insert(
                MovEquipProprioRoomModel(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 1,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = 1723213270250,
                    idEquipMovEquipProprio = 1,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND
                )
            )
            movEquipVisitTercDao.insert(
                MovEquipVisitTercRoomModel(
                    idMovEquipVisitTerc = 1,
                    nroMatricVigiaMovEquipVisitTerc = 19759,
                    idLocalMovEquipVisitTerc = 1,
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    idVisitTercMovEquipVisitTerc = 1000,
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                    dthrMovEquipVisitTerc = 1723213270250,
                    veiculoMovEquipVisitTerc = "VEICULO TESTE",
                    placaMovEquipVisitTerc = "PLACA TESTE",
                    destinoMovEquipVisitTerc = "DESTINO TESTE",
                    observMovEquipVisitTerc = "OBSERV TESTE",
                    statusMovEquipVisitTerc = StatusData.OPEN,
                    statusSendMovEquipVisitTerc = StatusSend.SEND,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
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
            movChaveDao.insert(
                MovChaveRoomModel(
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
            )
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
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
            )

            val movEquipProprioRoomModelBefore = movEquipProprioDao.getById(1)
            assertEquals(
                StatusData.OPEN,
                movEquipProprioRoomModelBefore.statusMovEquipProprio
            )
            val movEquipVisitTercRoomModelBefore = movEquipVisitTercDao.getById(1)
            assertEquals(
                StatusData.OPEN,
                movEquipVisitTercRoomModelBefore.statusMovEquipVisitTerc
            )
            val movEquipResidenciaRoomModelBefore = movEquipResidenciaDao.getById(1)
            assertEquals(
                StatusData.OPEN,
                movEquipResidenciaRoomModelBefore.statusMovEquipResidencia
            )
            val movChaveRoomModelBefore = movChaveDao.getById(1)
            assertEquals(
                StatusData.OPEN,
                movChaveRoomModelBefore.statusMovChave
            )
            val movChaveEquipRoomModelBefore = movChaveEquipDao.getById(1)
            assertEquals(
                StatusData.OPEN,
                movChaveEquipRoomModelBefore.statusMovChaveEquip
            )

            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            );

            val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
            assertEquals(
                StatusData.CLOSE,
                movEquipProprioRoomModelAfter.statusMovEquipProprio
            )
            val movEquipVisitTercRoomModelAfter = movEquipVisitTercDao.getById(1)
            assertEquals(
                StatusData.CLOSE,
                movEquipVisitTercRoomModelAfter.statusMovEquipVisitTerc
            )
            val movEquipResidenciaRoomModelAfter = movEquipResidenciaDao.getById(1)
            assertEquals(
                StatusData.CLOSE,
                movEquipResidenciaRoomModelAfter.statusMovEquipResidencia
            )
            val movChaveRoomModelAfter = movChaveDao.getById(1)
            assertEquals(
                StatusData.CLOSE,
                movChaveRoomModelAfter.statusMovChave
            )
            val movChaveEquipRoomModelAfter = movChaveEquipDao.getById(1)
            assertEquals(
                StatusData.CLOSE,
                movChaveEquipRoomModelAfter.statusMovChaveEquip
            )

    }
}



