package br.com.usinasantafe.pcp.infra.repositories.stable

import br.com.usinasantafe.pcp.domain.entities.stable.Local
import br.com.usinasantafe.pcp.infra.datasource.room.stable.LocalRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.retrofit.stable.LocalRetrofitDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.stable.LocalRetrofitModel
import br.com.usinasantafe.pcp.infra.models.room.stable.LocalRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class ILocalRepositoryTest {

    private val localRoomDatasource = mock<LocalRoomDatasource>()
    private val localRetrofitDatasource = mock<LocalRetrofitDatasource>()
    private val repository = ILocalRepository(
        localRoomDatasource,
        localRetrofitDatasource
    )

    @Test
    fun `Check execution correct deleteAll`() = runTest {
        whenever(
            localRoomDatasource.deleteAll()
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
            localRoomDatasource.deleteAll()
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
            "ILocalRepository.deleteAll",
            result.exceptionOrNull()!!.message
        )
    }

    val token = "Bearer E49AD0C7AAA85FA6AB01FFD4AF7205C7"

    @Test
    fun `Check failure Datasource in recover data`() = runTest {
        whenever(
            localRetrofitDatasource.listAll(token)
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
            "ILocalRepository.listAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check data is correct in recover data`() = runTest {
        val entityList = listOf(
            Local(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        val retrofitModelList = listOf(
            LocalRetrofitModel(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        whenever(
            localRetrofitDatasource.listAll(token)
        ).thenReturn(
            Result.success(retrofitModelList)
        )
        val result = repository.listAll(token)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            Result.success(entityList),
            result
        )
    }

    @Test
    fun `Check execution correct addAll`() = runTest {
        val localList = listOf(
            Local(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        val localRoomModelList = listOf(
            LocalRoomModel(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        whenever(
            localRoomDatasource.addAll(localRoomModelList)
        ).thenReturn(
            Result.success(
                Unit
            )
        )
        val result = repository.addAll(localList)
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
        val localList = listOf(
            Local(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        val localRoomModelList = listOf(
            LocalRoomModel(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        whenever(
            localRoomDatasource.addAll(localRoomModelList)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.addAll(localList)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ILocalRepository.addAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check failure Datasource in list`() = runTest {
        whenever(
            localRoomDatasource.listAll()
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.listAll()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ILocalRepository.listAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check execution incorrect getAll`() = runTest {
        val localRoomModels = listOf(
            LocalRoomModel(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        val locals = listOf(
            Local(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        whenever(
            localRoomDatasource.listAll()
        ).thenReturn(
            Result.success(
                localRoomModels
            )
        )
        val result = repository.listAll()
        assertEquals(
            true,
            result.isSuccess
        )
        val localsResult = result.getOrNull()!!
        assertEquals(
            locals,
            localsResult
        )
        assertEquals(
            locals[0].descrLocal,
            localsResult[0].descrLocal
        )
    }

    @Test
    fun `Check return DescrLocal if have success in getDescr`() = runTest {
        whenever(
            localRoomDatasource.getDescrById(1)
        ).thenReturn(
            Result.success("USINA")
        )
        val result = repository.getDescrById(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "USINA",
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return failure if have error in getNome Datasource`() = runTest {
        whenever(
            localRoomDatasource.getDescrById(1)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.getDescrById(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ILocalRepository.getDescrById",
            result.exceptionOrNull()!!.message
        )
    }
}