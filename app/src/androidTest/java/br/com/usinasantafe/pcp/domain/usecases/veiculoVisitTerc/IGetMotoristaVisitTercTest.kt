package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.stable.TerceiroDao
import br.com.usinasantafe.pcp.external.room.dao.stable.VisitanteDao
import br.com.usinasantafe.pcp.infra.models.room.stable.TerceiroRoomModel
import br.com.usinasantafe.pcp.infra.models.room.stable.VisitanteRoomModel
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class IGetMotoristaVisitTercTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetMotoristaVisitTerc
    @Inject
    lateinit var terceiroDao: TerceiroDao
    @Inject
    lateinit var visitanteDao: VisitanteDao

    

    @Test
    fun check_return_failure_if_not_have_data_in_visitante() =
        runTest {
            val result = usecase(
                typeVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTerc = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetMotoristaVisitTerc -> IVisitanteRepository.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_motorista_if_have_data_in_visitante() =
        runTest {
            visitanteDao.insertAll(
                listOf(
                    VisitanteRoomModel(
                        idVisitante = 1,
                        cpfVisitante = "326.949.728-88",
                        nomeVisitante = "TESTE",
                        empresaVisitante = "EMPRESA TESTE"
                    )
                )
            )
            val result = usecase(
                typeVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTerc = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "326.949.728-88 - TESTE",
                result.getOrNull()!!
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_terceiro() =
        runTest {
            val result = usecase(
                typeVisitTerc = TypeVisitTerc.TERCEIRO,
                idVisitTerc = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetMotoristaVisitTerc -> ITerceiroRepository.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.IndexOutOfBoundsException: Index: 0, Size: 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_motorista_if_have_data_in_terceiro() =
        runTest {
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
                typeVisitTerc = TypeVisitTerc.TERCEIRO,
                idVisitTerc = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "326.949.728-88 - TESTE",
                result.getOrNull()!!
            )
        }
}



