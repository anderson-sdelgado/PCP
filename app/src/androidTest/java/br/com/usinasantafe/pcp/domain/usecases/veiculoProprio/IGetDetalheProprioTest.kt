package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.stable.Colab
import br.com.usinasantafe.pcp.domain.entities.stable.Equip
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioEquipSegDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioPassagDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioEquipSegRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioPassagRoomModel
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
class IGetDetalheProprioTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetDetalheProprio
    @Inject
    lateinit var movEquipProprioDao: MovEquipProprioDao
    @Inject
    lateinit var movEquipProprioEquipSegDao: MovEquipProprioEquipSegDao
    @Inject
    lateinit var movEquipProprioPassagDao: MovEquipProprioPassagDao
    @Inject
    lateinit var colabRepository: ColabRepository
    @Inject
    lateinit var equipRepository: EquipRepository

    

    @Test
    fun check_return_success_if_recover_detalhe_proprio_execute_with_success() = runTest {
        movEquipProprioDao.insert(
            MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 10,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
        )
        movEquipProprioEquipSegDao.insertAll(
            listOf(
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprioEquipSeg = 1,
                    idMovEquipProprio = 1,
                    idEquip = 100
                )
            )
        )
        movEquipProprioPassagDao.insertAll(
            listOf(
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprioPassag = 1,
                    idMovEquipProprio = 1,
                    matricColab = 19035
                )
            )
        )
        colabRepository.addAll(
            listOf(
                Colab(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                ),
                Colab(
                    matricColab = 19035,
                    nomeColab = "JOSE DONIZETE"
                )
            )
        )
        equipRepository.addAll(
            listOf(
                Equip(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
                ),
                Equip(
                    idEquip = 100,
                    nroEquip = 200,
                    descrEquip = "teste"
                )
            )
        )
        val result = usecase(1)
        assertEquals(
            true,
            result.isSuccess
        )
        val model = result.getOrNull()!!
        assertEquals(
            "09/08/2024 11:21",
            model.dthr
        )
        assertEquals(
            "TESTE OBSERV",
            model.observ
        )
    }

    @Test
    fun check_return_success_even_if_not_have_equip_seg_and_passag() = runTest {
        movEquipProprioDao.insert(
            MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 10,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
        )
        colabRepository.addAll(
            listOf(
                Colab(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                ),
                Colab(
                    matricColab = 19035,
                    nomeColab = "JOSE DONIZETE"
                )
            )
        )
        equipRepository.addAll(
            listOf(
                Equip(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
                ),
                Equip(
                    idEquip = 100,
                    nroEquip = 200,
                    descrEquip = "teste"
                )
            )
        )
        val result = usecase(1)
        assertEquals(
            true,
            result.isSuccess
        )
        val model = result.getOrNull()!!
        assertEquals(
            "09/08/2024 11:21",
            model.dthr
        )
        assertEquals(
            "TESTE OBSERV",
            model.observ
        )
    }

    @Test
    fun check_return_failure_if_not_have_equip_in_table() = runTest {
        movEquipProprioDao.insert(
            MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 10,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
        )
        colabRepository.addAll(
            listOf(
                Colab(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                ),
                Colab(
                    matricColab = 19035,
                    nomeColab = "JOSE DONIZETE"
                )
            )
        )
        val result = usecase(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetDetalheProprio -> IEquipRepository.getDescr",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_failure_if_not_have_colab_in_table() = runTest {
        movEquipProprioDao.insert(
            MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 10,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
        )
        equipRepository.addAll(
            listOf(
                Equip(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
                ),
                Equip(
                    idEquip = 100,
                    nroEquip = 200,
                    descrEquip = "teste"
                )
            )
        )
        val result = usecase(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetDetalheProprio",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }
}



