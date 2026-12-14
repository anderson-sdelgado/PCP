package br.com.usinasantafe.pcp.infra.repositories.stable

import br.com.usinasantafe.pcp.domain.entities.stable.Colab
import br.com.usinasantafe.pcp.infra.datasource.room.stable.ColabRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.retrofit.stable.ColabRetrofitDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.stable.ColabRetrofitModel
import br.com.usinasantafe.pcp.infra.models.room.stable.ColabRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IColabRepositoryTest {

    private val colabRoomDatasource = mock<ColabRoomDatasource>()
    private val colabRetrofitDatasource = mock<ColabRetrofitDatasource>()
    private val repository = IColabRepository(
        colabRoomDatasource,
        colabRetrofitDatasource
    )

    @Test
    fun `Check execution correct deleteAll`() = runTest {
        whenever(
            colabRoomDatasource.deleteAll()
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
            colabRoomDatasource.deleteAll()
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
            "IColabRepository.deleteAll",
            result.exceptionOrNull()!!.message
        )
    }

    val token = "Bearer E49AD0C7AAA85FA6AB01FFD4AF7205C7"

    @Test
    fun `Check failure Datasource in recover data`() = runTest {
        whenever(
            colabRetrofitDatasource.listAll(token)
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
            "IColabRepository.listAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check data is correct in recover data`() = runTest {
        val entityList = listOf(
            Colab(
                matricColab = 19759,
                nomeColab = "Anderson"
            )
        )
        val retrofitModelList = listOf(
            ColabRetrofitModel(
                matricColab = 19759,
                nomeColab = "Anderson"
            )
        )
        whenever(
            colabRetrofitDatasource.listAll(token)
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
        val colabList = listOf(
            Colab(
                matricColab = 19759,
                nomeColab = "Anderson"
            )
        )
        val colabRoomModelList = listOf(
            ColabRoomModel(
                matricColab = 19759,
                nomeColab = "Anderson"
            )
        )
        whenever(
            colabRoomDatasource.addAll(colabRoomModelList)
        ).thenReturn(
            Result.success(
                Unit
            )
        )
        val result = repository.addAll(colabList)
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
        val colabList = listOf(
            Colab(
                matricColab = 19759,
                nomeColab = "Anderson"
            )
        )
        val colabRoomModelList = listOf(
            ColabRoomModel(
                matricColab = 19759,
                nomeColab = "Anderson"
            )
        )
        whenever(
            colabRoomDatasource.addAll(colabRoomModelList)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.addAll(colabList)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IColabRepository.addAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return false if not exist Colab`() = runTest {
        whenever(
            colabRoomDatasource.hasMatric(19759)
        ).thenReturn(
            Result.success(false)
        )
        val result = repository.hasMatric(19759)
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
    fun `Check return true if exist Colab`() = runTest {
        whenever(
            colabRoomDatasource.hasMatric(19759)
        ).thenReturn(
            Result.success(true)
        )
        val result = repository.hasMatric(19759)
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
    fun `Check return failure if have error in checkMatric Datasource`() = runTest {
        whenever(
            colabRoomDatasource.hasMatric(19759)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.hasMatric(19759)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IColabRepository.hasMatric",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return NomeVigia if have success in getNome`() = runTest {
        whenever(
            colabRoomDatasource.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        val result = repository.getNomeByMatric(19759)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "ANDERSON DA SILVA DELGADO",
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return failure if have error in getNome Datasource`() = runTest {
        whenever(
            colabRoomDatasource.getNomeByMatric(19759)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.getNomeByMatric(19759)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IColabRepository.getNomeByMatric",
            result.exceptionOrNull()!!.message
        )
    }

}