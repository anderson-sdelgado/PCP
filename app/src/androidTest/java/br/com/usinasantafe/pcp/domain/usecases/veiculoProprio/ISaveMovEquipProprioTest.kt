package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.sharedpreferences.datasource.IMovEquipProprioSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipProprioSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class ISaveMovEquipProprioTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SaveMovEquipProprio
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    @Inject
    lateinit var movEquipProprioSharedPreferencesDatasource: IMovEquipProprioSharedPreferencesDatasource

    

    @Test
    fun check_return_failure_if_not_have_data_in_config_internal() = runTest {
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISaveMovEquipProprio",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_failure_if_matric_vigia_is_null() = runTest {
        configSharedPreferencesDatasource.save(
            Config().entityToSharedPreferencesModel()
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISaveMovEquipProprio",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_failure_if_not_have_data_mov_equip_proprio_internal() = runTest {
        configSharedPreferencesDatasource.save(
            Config(
                matricVigia = 19759,
                idLocal = 1
            ).entityToSharedPreferencesModel()
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISaveMovEquipProprio -> IMovEquipProprioRepository.save -> IMovEquipProprioSharedPreferencesDatasource.get",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_true_if_execute_correctly() = runTest {
        configSharedPreferencesDatasource.save(
            Config(
                matricVigia = 19759,
                idLocal = 1
            ).entityToSharedPreferencesModel()
        )
        movEquipProprioSharedPreferencesDatasource.save(
            MovEquipProprioSharedPreferencesModel(
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "Teste",
                notaFiscalMovEquipProprio = 123456,
                observMovEquipProprio = "Teste Observ",
            )
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            Unit,
            result.getOrNull()
        )
    }
}



