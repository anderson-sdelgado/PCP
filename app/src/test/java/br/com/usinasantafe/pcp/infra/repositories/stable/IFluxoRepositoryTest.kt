package br.com.usinasantafe.pcp.infra.repositories.stable

import br.com.usinasantafe.pcp.domain.entities.stable.Fluxo
import br.com.usinasantafe.pcp.infra.datasource.retrofit.stable.FluxoRetrofitDatasource
import br.com.usinasantafe.pcp.infra.datasource.room.stable.FluxoRoomDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.stable.FluxoRetrofitModel
import br.com.usinasantafe.pcp.infra.models.room.stable.FluxoRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IFluxoRepositoryTest {

    private val fluxoRoomDatasource = mock<FluxoRoomDatasource>()
    private val fluxoRetrofitDatasource = mock<FluxoRetrofitDatasource>()
    private val repository = IFluxoRepository(
        fluxoRoomDatasource,
        fluxoRetrofitDatasource
    )

    @Test
    fun `AddAll - Check return failure if have error in FluxoRoomDatasource addAll`() =
        runTest {
            val entityList = listOf(
                Fluxo(
                    idFluxo = 1,
                    descrFluxo = "teste"
                )
            )
            val roomModelList = listOf(
                FluxoRoomModel(
                    idFluxo = 1,
                    descrFluxo = "teste"
                )
            )
            whenever(
                fluxoRoomDatasource.addAll(
                    roomModelList
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.addAll(
                entityList
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IFluxoRepository.addAll",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `AddAll - Check return true if FluxoRepositoryImpl addAll execute successfully`() =
        runTest {
            val entityList = listOf(
                Fluxo(
                    idFluxo = 1,
                    descrFluxo = "teste"
                )
            )
            val roomModelList = listOf(
                FluxoRoomModel(
                    idFluxo = 1,
                    descrFluxo = "teste"
                )
            )
            whenever(
                fluxoRoomDatasource.addAll(
                    roomModelList
                )
            ).thenReturn(
                Result.success(
                Unit
                )
            )
            val result = repository.addAll(
                entityList
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Result.success(Unit),
                result
            )
        }

    @Test
    fun `Delete All - Check return failure if have error`() =
        runTest {
            whenever(
                fluxoRoomDatasource.deleteAll()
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
                "IFluxoRepository.deleteAll",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `DeleteAll - Check return true if FluxoRepositoryImpl deleteAll execute successfully`() =
        runTest {
            whenever(
                fluxoRoomDatasource.deleteAll()
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.deleteAll()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Result.success(Unit),
                result
            )
        }

    @Test
    fun `RecoverAll - Check return failure if have error`() =
        runTest {
            whenever(
                fluxoRetrofitDatasource.listAll(
                    "token"
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.listAll(
                "token"
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IFluxoRepository.listAll",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `RecoverAll - Check return true if FluxoRepositoryImpl recoverAll execute successfully`() =
        runTest {
            val entityList = listOf(
                Fluxo(
                    idFluxo = 1,
                    descrFluxo = "teste"
                )
            )
            val retrofitModelList = listOf(
                FluxoRetrofitModel(
                    idFluxo = 1,
                    descrFluxo = "teste"
                )
            )
            whenever(
                fluxoRetrofitDatasource.listAll(
                    "token"
                )
            ).thenReturn(
                Result.success(
                    retrofitModelList
                )
            )
            val result = repository.listAll(
                "token"
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Result.success(
                    entityList
                ),
                result
            )
        }

    @Test
    fun `Get - Check return failure if have error in FluxoRoomDatasource get`() =
        runTest {
            whenever(
                fluxoRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IFluxoRepository.getById",
                result.exceptionOrNull()!!.message
            )
        }

}