package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercDao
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
class ICloseMovVisitTercTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CloseMovVisitTerc
    @Inject
    lateinit var movEquipVisitTercDao: MovEquipVisitTercDao

    

    @Test
    fun check_return_true_if_not_have_mov_open() = runTest {
        val result = usecase(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICloseMovVisitTerc -> IMovEquipVisitTercRepository.setClose -> IMovEquipVisitTercRoomDatasource.setClose",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException: Attempt to invoke virtual method 'void br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercRoomModel.setStatusMovEquipVisitTerc(br.com.usinasantafe.pcp.utils.StatusData)' on a null object reference",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_close_mov_open() = runTest {
        val roomModel = MovEquipVisitTercRoomModel(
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
        movEquipVisitTercDao.insert(roomModel)
        val roomModelBefore =
            movEquipVisitTercDao.getById(roomModel.idMovEquipVisitTerc!!)
        assertEquals(
            StatusData.OPEN,
            roomModelBefore.statusMovEquipVisitTerc
        )
        val result = usecase(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter =
            movEquipVisitTercDao.getById(roomModel.idMovEquipVisitTerc!!)
        assertEquals(
            StatusData.CLOSE,
            roomModelAfter.statusMovEquipVisitTerc
        )
    }
}



