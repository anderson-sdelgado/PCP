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
class IGetDestinoVisitTercTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetDestinoVisitTerc
    @Inject
    lateinit var movEquipVisitTercDao: MovEquipVisitTercDao

    

    @Test
    fun check_return_failure_if_not_have_data() = runTest {
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetDestinoVisitTerc -> IMovEquipVisitTercRepository.getDestino",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_failure_if_not_have_row_with_id() = runTest {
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
        val result = usecase(id = 2)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetDestinoVisitTerc -> IMovEquipVisitTercRepository.getDestino",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_destino_if_get_destino_execute_success() = runTest {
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
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "DESTINO TESTE",
            result.getOrNull()!!
        )
    }
}



