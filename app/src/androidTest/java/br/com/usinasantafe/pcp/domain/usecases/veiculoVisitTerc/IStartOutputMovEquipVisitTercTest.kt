package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercPassagDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercPassagSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercSharedPreferencesDatasource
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
class IStartOutputMovEquipVisitTercTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: StartOutputMovEquipVisitTerc
    @Inject
    lateinit var movEquipVisitTercDao: MovEquipVisitTercDao
    @Inject
    lateinit var movEquipVisitTercPassagDao: MovEquipVisitTercPassagDao
    @Inject
    lateinit var movEquipVisitTercSharedPreferencesDatasource: MovEquipVisitTercSharedPreferencesDatasource
    @Inject
    lateinit var movEquipVisitTercPassagSharedPreferencesDatasource: MovEquipVisitTercPassagSharedPreferencesDatasource

    

    @Test
    fun check_return_failure_if_not_have_data() =
        runTest {
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartOutputMovEquipVisitTerc -> IMovEquipVisitTercRepository.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_if_start_output_execute_success_and_list_passag_empty() =
        runTest {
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
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val resultEntity = movEquipVisitTercSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultEntity.isSuccess
            )
            val entity = resultEntity.getOrNull()!!
            assertEquals(
                1000,
                entity.idVisitTercMovEquipVisitTerc
            )
            assertEquals(
                TypeMovEquip.OUTPUT,
                entity.tipoMovEquipVisitTerc
            )
        }

    @Test
    fun check_return_true_if_start_output_execute_success() =
        runTest {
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
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 2,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                )
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val resultEntity = movEquipVisitTercSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultEntity.isSuccess
            )
            val entity = resultEntity.getOrNull()!!
            assertEquals(
                1000,
                entity.idVisitTercMovEquipVisitTerc
            )
            assertEquals(
                TypeMovEquip.OUTPUT,
                entity.tipoMovEquipVisitTerc
            )
            val resultPassagList = movEquipVisitTercPassagSharedPreferencesDatasource.list()
            assertEquals(
                true,
                resultPassagList.isSuccess
            )
            val passagList = resultPassagList.getOrNull()!!
            assertEquals(
                2,
                passagList.size)
            assertEquals(
                10,
                passagList[0]
            )
            assertEquals(
                20,
                passagList[1]
            )
        }

}



