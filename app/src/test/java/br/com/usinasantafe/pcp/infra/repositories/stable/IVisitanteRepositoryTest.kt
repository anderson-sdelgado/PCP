package br.com.usinasantafe.pcp.infra.repositories.stable

import br.com.usinasantafe.pcp.domain.entities.stable.Visitante
import br.com.usinasantafe.pcp.infra.datasource.room.stable.VisitanteRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.retrofit.stable.VisitanteRetrofitDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.stable.VisitanteRetrofitModel
import br.com.usinasantafe.pcp.infra.models.room.stable.VisitanteRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IVisitanteRepositoryTest {

    private val visitanteRoomDatasource = mock<VisitanteRoomDatasource>()
    private val visitanteRetrofitDatasource = mock<VisitanteRetrofitDatasource>()
    private val repository = IVisitanteRepository(
        visitanteRoomDatasource,
        visitanteRetrofitDatasource
    )

    @Test
    fun `Check execution correct deleteAll`() = runTest {
        whenever(
            visitanteRoomDatasource.deleteAll()
        ).thenReturn(
            Result.success(Unit)
        )
        val result = repository.deleteAll()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            Unit,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check execution incorrect deleteAll`() = runTest {
        whenever(
            visitanteRoomDatasource.deleteAll()
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.deleteAll()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IVisitanteRepository.deleteAll",
            result.exceptionOrNull()!!.message
        )
    }

    val token = "Bearer E49AD0C7AAA85FA6AB01FFD4AF7205C7"

    @Test
    fun `Check failure Datasource in recover data`() = runTest {
        whenever(
            visitanteRetrofitDatasource.listAll(token)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.listAll(token)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IVisitanteRepository.listAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check data is correct in recover data`() = runTest {
        val retrofitModelList = listOf(
            VisitanteRetrofitModel(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
        )
        whenever(
            visitanteRetrofitDatasource.listAll(token)
        ).thenReturn(
            Result.success(retrofitModelList)
        )
        val result = repository.listAll(token)
        assertEquals(
            true,
            result.isSuccess
        )
        val resultList = result.getOrNull()!!
        assertEquals(
            true,
            resultList.isNotEmpty()
        )
        val entity = resultList[0]
        assertEquals(
            "Visitante",
            entity.nomeVisitante
        )
    }

    @Test
    fun `Check execution correct addAll`() = runTest {
        val visitanteList = listOf(
            Visitante(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
        )
        val visitanteRoomModelList = listOf(
            VisitanteRoomModel(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
        )
        whenever(
            visitanteRoomDatasource.addAll(visitanteRoomModelList)
        ).thenReturn(
            Result.success(
                Unit
            )
        )
        val result = repository.addAll(visitanteList)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            Unit,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check execution incorrect addAll`() = runTest {
        val visitanteList = listOf(
            Visitante(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
        )
        val visitanteRoomModelList = listOf(
            VisitanteRoomModel(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
        )
        whenever(
            visitanteRoomDatasource.addAll(visitanteRoomModelList)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.addAll(visitanteList)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IVisitanteRepository.addAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return failure if have error in VisitanteRoomDatasource checkCPF`() =
        runTest {
            whenever(
                visitanteRoomDatasource.checkCpf("123.456.789-00")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.hasCPF("123.456.789-00")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IVisitanteRepository.hasCPF",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if CheckCPF execute successfully`() =
        runTest {
            whenever(
                visitanteRoomDatasource.checkCpf("123.456.789-00")
            ).thenReturn(
                Result.success(true)
            )
            val result = repository.hasCPF("123.456.789-00")
            assertTrue(result.isSuccess)
            assertTrue(result.getOrNull()!!)
        }

    @Test
    fun `Check return false if CheckCPF execute successfully`() =
        runTest {
            whenever(
                visitanteRoomDatasource.checkCpf("123.456.789-00")
            ).thenReturn(
                Result.success(false)
            )
            val result = repository.hasCPF("123.456.789-00")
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
    fun `Get - Check return failure if have error in VisitanteRoomDatasource get`() =
        runTest {
            whenever(
                visitanteRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.get(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IVisitanteRepository.get",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if VisitanteRepositoryImplTest Get execute successfully`() =
        runTest {
            val roomModel = VisitanteRoomModel(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
            whenever(
                visitanteRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.get(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val resultRoomModel = result.getOrNull()!!
            assertEquals(
                "Visitante",
                resultRoomModel.nomeVisitante
            )
        }

    @Test
    fun `GetCPF - Check return failure if have error in VisitanteRoomDatasource getCPF`() =
        runTest {
            whenever(
                visitanteRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getCpfById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IVisitanteRepository.getCpfById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if VisitanteRepositoryImplTest GetCPF execute successfully`() =
        runTest {
            val roomModel = VisitanteRoomModel(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
            whenever(
                visitanteRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.getCpfById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "123.456.789-00",
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetId - Check return failure if have error in VisitanteRoomDatasource get`() =
        runTest {
            whenever(
                visitanteRoomDatasource.getByCpf("123.456.789-00")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getIdByCpf("123.456.789-00")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IVisitanteRepository.getIdByCpf",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if VisitanteRepositoryImplTest GetId execute successfully`() =
        runTest {
            val roomModel = VisitanteRoomModel(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
            whenever(
                visitanteRoomDatasource.getByCpf("123.456.789-00")
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.getIdByCpf("123.456.789-00")
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                1,
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetNome - Check return failure if have error in VisitanteRoomDatasource get`() =
        runTest {
            whenever(
                visitanteRoomDatasource.getByCpf("123.456.789-00")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getNomeByCpf("123.456.789-00")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IVisitanteRepository.getNomeByCpf",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if VisitanteRepositoryImplTest GetNome execute successfully`() =
        runTest {
            val roomModel = VisitanteRoomModel(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
            whenever(
                visitanteRoomDatasource.getByCpf("123.456.789-00")
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.getNomeByCpf("123.456.789-00")
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "Visitante",
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetEmpresas - Check return failure if have error in VisitanteRoomDatasource get`() =
        runTest {
            whenever(
                visitanteRoomDatasource.getByCpf("123.456.789-00")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getEmpresasByCpf("123.456.789-00")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IVisitanteRepository.getEmpresasByCpf",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if VisitanteRepositoryImplTest GetEmpresas execute successfully`() =
        runTest {
            val roomModel = VisitanteRoomModel(
                idVisitante = 1,
                nomeVisitante = "Visitante",
                cpfVisitante = "123.456.789-00",
                empresaVisitante = "Empresa Visitante"
            )
            whenever(
                visitanteRoomDatasource.getByCpf("123.456.789-00")
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.getEmpresasByCpf("123.456.789-00")
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "Empresa Visitante",
                result.getOrNull()!!
            )
        }
}
