package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.stable.ColabDao
import br.com.usinasantafe.pcp.external.room.dao.stable.EquipDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioDao
import br.com.usinasantafe.pcp.infra.models.room.stable.ColabRoomModel
import br.com.usinasantafe.pcp.infra.models.room.stable.EquipRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class IGetMovEquipProprioOpenListTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetMovEquipProprioOpenList
    @Inject
    lateinit var movEquipProprioDao: MovEquipProprioDao
    @Inject
    lateinit var equipDao: EquipDao
    @Inject
    lateinit var colabDao: ColabDao

    

    @Test
    fun check_return_list_empty_if_data_is_empty() = runTest {
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            0,
            result.getOrNull()!!.size
        )
    }

    @Test
    fun check_return_failure_if_not_have_equip_with_id_researched() = runTest {
        movEquipProprioDao.insert(
            MovEquipProprioRoomModel(
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND,
                notaFiscalMovEquipProprio = null,
                observMovEquipProprio = null,
            )
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetMovEquipProprioOpenList -> IEquipRepository.getDescr",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_success_if_have_all_data_correct() = runTest {
        movEquipProprioDao.insert(
            MovEquipProprioRoomModel(
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND,
                notaFiscalMovEquipProprio = null,
                observMovEquipProprio = null,
            )
        )
        equipDao.insertAll(
            listOf(
                EquipRoomModel(
                    idEquip = 1,
                    nroEquip = 100,
                    descrEquip = "teste"
                )
            )
        )
        colabDao.insertAll(
            listOf(
                ColabRoomModel(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                )
            )
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        val list = result.getOrNull()!!
        assertEquals(
            1,
            list.size
        )
        val entity = list[0]
        assertEquals(
            1,
            entity.id
        )
        assertEquals(
            "100 - teste",
            entity.equip
        )
        assertEquals(
            "19759 - ANDERSON DA SILVA DELGADO",
            entity.colab
        )
        assertEquals(
            "09/08/2024 11:21",
            entity.dthr
        )
    }
}



