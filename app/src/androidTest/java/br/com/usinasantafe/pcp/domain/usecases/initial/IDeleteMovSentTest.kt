package br.com.usinasantafe.pcp.domain.usecases.initial
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioEquipSegDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioPassagDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipResidenciaDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercPassagDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioEquipSegRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioPassagRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercPassagRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class IDeleteMovSentTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: DeleteMovSent
    @Inject
    lateinit var movEquipProprioDao: MovEquipProprioDao
    @Inject
    lateinit var movEquipVisitTercDao: MovEquipVisitTercDao
    @Inject
    lateinit var movEquipResidenciaDao: MovEquipResidenciaDao
    @Inject
    lateinit var movEquipProprioPassagDao: MovEquipProprioPassagDao
    @Inject
    lateinit var movEquipProprioEquipSegDao: MovEquipProprioEquipSegDao
    @Inject
    lateinit var movEquipVisitTercPassagDao: MovEquipVisitTercPassagDao


    

    @Test
    fun check_return_true_if_not_have_data() =
        runTest {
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
                    statusMovEquipProprio = StatusData.CLOSE,
                    statusSendMovEquipProprio = StatusSend.SENT
                )
            )
            movEquipProprioDao.insert(
                MovEquipProprioRoomModel(
                    idMovEquipProprio = 2,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 1,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = 1723213270250,
                    idEquipMovEquipProprio = 1,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.CLOSE,
                    statusSendMovEquipProprio = StatusSend.SEND
                )
            )
            movEquipProprioPassagDao.insert(
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprioPassag = 1,
                    idMovEquipProprio = 1,
                    matricColab = 19035
                )
            )
            movEquipProprioEquipSegDao.insert(
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprioEquipSeg = 1,
                    idMovEquipProprio = 1,
                    idEquip = 1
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
                    statusMovEquipVisitTerc = StatusData.CLOSE,
                    statusSendMovEquipVisitTerc = StatusSend.SENT,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
            movEquipVisitTercDao.insert(
                MovEquipVisitTercRoomModel(
                    idMovEquipVisitTerc = 2,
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
                    statusMovEquipVisitTerc = StatusData.CLOSE,
                    statusSendMovEquipVisitTerc = StatusSend.SEND,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 1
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
                    statusMovEquipResidencia = StatusData.CLOSE,
                    statusSendMovEquipResidencia = StatusSend.SENT,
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
                    statusMovEquipResidencia = StatusData.CLOSE,
                    statusSendMovEquipResidencia = StatusSend.SEND,
                    statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                )
            )
            val movProprioListBefore = movEquipProprioDao.listByStatusData(StatusData.CLOSE)
            assertEquals(
                2,
                movProprioListBefore.size
            )
            val movVisitTercListBefore = movEquipVisitTercDao.listByStatusData(StatusData.CLOSE)
            assertEquals(
                2,
                movVisitTercListBefore.size
            )
            val movResidenciaListBefore = movEquipResidenciaDao.listByStatusData(StatusData.CLOSE)
            assertEquals(
                2,
                movResidenciaListBefore.size
            )

            val movProprioPassagListBefore = movEquipProprioPassagDao.listById(1)
            assertEquals(
                1,
                movProprioPassagListBefore.size
            )
            val movProprioEquipSegListBefore = movEquipProprioEquipSegDao.listById(1)
            assertEquals(
                1,
                movProprioEquipSegListBefore.size
            )
            val movVisitTercPassagListBefore = movEquipVisitTercPassagDao.list(1)
            assertEquals(
                1,
                movVisitTercPassagListBefore.size
            )

            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )

            val movProprioListAfter = movEquipProprioDao.listByStatusData(StatusData.CLOSE)
            assertEquals(
                1,
                movProprioListAfter.size
            )
            val movVisitTercListAfter = movEquipVisitTercDao.listByStatusData(StatusData.CLOSE)
            assertEquals(
                1,
                movVisitTercListAfter.size
            )
            val movResidenciaListAfter = movEquipResidenciaDao.listByStatusData(StatusData.CLOSE)
            assertEquals(
                1,
                movResidenciaListAfter.size
            )

            val movProprioPassagListAfter = movEquipProprioPassagDao.listById(1)
            assertEquals(
                0,
                movProprioPassagListAfter.size
            )
            val movProprioEquipSegListAfter = movEquipProprioEquipSegDao.listById(1)
            assertEquals(
                0,
                movProprioEquipSegListAfter.size
            )
            val movVisitTercPassagListAfter = movEquipVisitTercPassagDao.list(1)
            assertEquals(
                0,
                movVisitTercPassagListAfter.size
            )
        }

}



