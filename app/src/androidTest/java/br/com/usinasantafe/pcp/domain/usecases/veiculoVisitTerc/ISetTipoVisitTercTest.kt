package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipVisitTercSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class ISetTipoVisitTercTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SetTipoVisitTerc
    @Inject
    lateinit var movEquipVisitTercSharedPreferencesDatasource: MovEquipVisitTercSharedPreferencesDatasource

    

    @Test
    fun check_return_failure_if_not_have_data() =
        runTest {
            val result = usecase(TypeVisitTerc.TERCEIRO)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetTipoVisitTerc -> IMovEquipVisitTercRepository.setTipoVisitTerc -> IMovEquipVisitTercSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_true_if_set_tipo_execute_success_and_check_data() =
        runTest {
            movEquipVisitTercSharedPreferencesDatasource.save(MovEquipVisitTercSharedPreferencesModel())
            val result = usecase(TypeVisitTerc.TERCEIRO)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val resultGet = movEquipVisitTercSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val entity = resultGet.getOrNull()!!
            assertEquals(
                TypeVisitTerc.TERCEIRO,
                entity.tipoVisitTercMovEquipVisitTerc
            )
        }

}



