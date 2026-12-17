package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.stable.TerceiroDao
import br.com.usinasantafe.pcp.external.room.dao.stable.VisitanteDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipVisitTercSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.room.stable.TerceiroRoomModel
import br.com.usinasantafe.pcp.infra.models.room.stable.VisitanteRoomModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class ICheckCpfVisitTercTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CheckCpfVisitTerc
    @Inject
    lateinit var movEquipVisitTercSharedPreferencesDatasource: MovEquipVisitTercSharedPreferencesDatasource
    @Inject
    lateinit var visitanteDao: VisitanteDao
    @Inject
    lateinit var terceiroDao: TerceiroDao

    

    @Test
    fun check_return_true_if_cpf_is_valid_visitante() = runTest {
        movEquipVisitTercSharedPreferencesDatasource.save(MovEquipVisitTercSharedPreferencesModel())
        movEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(
            TypeVisitTerc.VISITANTE
        )
        visitanteDao.insertAll(
            listOf(
                VisitanteRoomModel(
                    idVisitante = 1,
                    nomeVisitante = "TESTE",
                    cpfVisitante = "326.949.728-88",
                    empresaVisitante = "EMPRESA TESTE"
                )
            )
        )
        val result = usecase(
            cpf = "326.949.728-88",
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
    }

    @Test
    fun check_return_true_if_cpf_is_valid_terceiro() = runTest {
        movEquipVisitTercSharedPreferencesDatasource.save(MovEquipVisitTercSharedPreferencesModel())
        movEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(
            TypeVisitTerc.TERCEIRO
        )
        terceiroDao.insertAll(
            listOf(
                TerceiroRoomModel(
                    idTerceiro = 1,
                    idBDTerceiro = 1,
                    cpfTerceiro = "326.949.728-88",
                    nomeTerceiro = "TESTE",
                    empresaTerceiro = "EMPRESA TESTE"
                )
            )
        )
        val result = usecase(
            cpf = "326.949.728-88",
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
    }

    @Test
    fun check_return_failure_if_have_not_data_in_shared_preferences() = runTest {
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckCpfVisitTerc -> IMovEquipVisitTercRepository.getTypeVisitTerc -> IMovEquipVisitTercSharedPreferencesDatasource.get",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_failure_if_have_data_in_shared_preferences_and_have_not_type() = runTest {
        movEquipVisitTercSharedPreferencesDatasource.save(MovEquipVisitTercSharedPreferencesModel())
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckCpfVisitTerc",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_false_if_have_not_data_in_visitante() = runTest {
        movEquipVisitTercSharedPreferencesDatasource.save(MovEquipVisitTercSharedPreferencesModel())
        movEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(
            TypeVisitTerc.VISITANTE
        )
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

    @Test
    fun check_return_false_if_not_exist_cpf_in_visitante() = runTest {
        movEquipVisitTercSharedPreferencesDatasource.save(MovEquipVisitTercSharedPreferencesModel())
        movEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(
            TypeVisitTerc.VISITANTE
        )
        visitanteDao.insertAll(
            listOf(
                VisitanteRoomModel(
                    idVisitante = 1,
                    nomeVisitante = "TESTE",
                    cpfVisitante = "123.456.789-00",
                    empresaVisitante = "EMPRESA TESTE"
                )
            )
        )
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

    @Test
    fun check_return_false_if_have_not_data_in_terceiro() = runTest {
        movEquipVisitTercSharedPreferencesDatasource.save(MovEquipVisitTercSharedPreferencesModel())
        movEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(
            TypeVisitTerc.TERCEIRO
        )
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

    @Test
    fun check_return_false_if_not_exist_cpf_in_terceiro() = runTest {
        movEquipVisitTercSharedPreferencesDatasource.save(MovEquipVisitTercSharedPreferencesModel())
        movEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(
            TypeVisitTerc.TERCEIRO
        )
        terceiroDao.insertAll(
            listOf(
                TerceiroRoomModel(
                    idTerceiro = 1,
                    idBDTerceiro = 1,
                    cpfTerceiro = "123.456.789-00",
                    nomeTerceiro = "TESTE",
                    empresaTerceiro = "EMPRESA TESTE"
                )
            )
        )
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

}



