package br.com.usinasantafe.pcp.infra.repositories.stable

import br.com.usinasantafe.pcp.domain.entities.stable.Chave
import br.com.usinasantafe.pcp.infra.datasource.retrofit.stable.ChaveRetrofitDatasource
import br.com.usinasantafe.pcp.infra.datasource.room.stable.ChaveRoomDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.stable.ChaveRetrofitModel
import br.com.usinasantafe.pcp.infra.models.room.stable.ChaveRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IChaveRepositoryTest {

    private val chaveRoomDatasource = mock<ChaveRoomDatasource>()
    private val chaveRetrofitDatasource = mock<ChaveRetrofitDatasource>()
    private val repository = IChaveRepository(
        chaveRetrofitDatasource = chaveRetrofitDatasource,
        chaveRoomDatasource = chaveRoomDatasource
    )

    @Test
    fun `addAll - Check return failure if have error`() =
        runTest {
            val roomModelList = listOf(
                ChaveRoomModel(
                    idChave = 1,
                    descrChave = "01 - TI",
                    idLocalTrab = 1
                )
            )
            val entityList = listOf(
                Chave(
                    idChave = 1,
                    descrChave = "01 - TI",
                    idLocalTrab = 1
                )
            )
            whenever(
                chaveRoomDatasource.addAll(roomModelList)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.addAll(entityList)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IChaveRepository.addAll",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `addAll - Check return true if function execute successfully`() =
        runTest {
            val roomModelList = listOf(
                ChaveRoomModel(
                    idChave = 1,
                    descrChave = "01 - TI",
                    idLocalTrab = 1
                )
            )
            val entityList = listOf(
                Chave(
                    idChave = 1,
                    descrChave = "01 - TI",
                    idLocalTrab = 1
                )
            )
            whenever(
                chaveRoomDatasource.addAll(roomModelList)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.addAll(entityList)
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
    fun `deleteAll - Check return failure if have error`() =
        runTest {
            whenever(
                chaveRoomDatasource.deleteAll()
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
                "IChaveRepository.deleteAll",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `deleteAll - Check return true if function execute successfully`() =
        runTest {
            whenever(
                chaveRoomDatasource.deleteAll()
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
    fun `recoverAll - Check return failure if have error`() =
        runTest {
            whenever(
                chaveRetrofitDatasource.listAll("token")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.listAll("token")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IChaveRepository.listAll",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `recoverAll - Check return true if function execute successfully`() =
        runTest {
            val retrofitModelList = listOf(
                ChaveRetrofitModel(
                    idChave = 1,
                    descrChave = "01 - TI",
                    idLocalTrab = 1
                )
            )
            val entityList = listOf(
                Chave(
                    idChave = 1,
                    descrChave = "01 - TI",
                    idLocalTrab = 1
                )
            )
            whenever(
                chaveRetrofitDatasource.listAll("token")
            ).thenReturn(
                Result.success(
                    retrofitModelList
                )
            )
            val result = repository.listAll("token")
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
    fun `Check return failure if have error in ChaveRoomDatasource getDescr`() =
        runTest {
            whenever(
                chaveRoomDatasource.get(1)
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
                "IChaveRepository.get",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `listAll - Check return failure if have error in ChaveRoomDatasource listAll`() =
        runTest {
            whenever(
                chaveRoomDatasource.listAll()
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
                "IChaveRepository.listAll",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `listAll - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                chaveRoomDatasource.listAll()
            ).thenReturn(
                Result.success(
                    listOf(
                        ChaveRoomModel(
                            idChave = 1,
                            descrChave = "01 - TI",
                            idLocalTrab = 1
                        )
                    )
                )
            )
            val result = repository.listAll()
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
                entity.idChave
            )
            assertEquals(
                "01 - TI",
                entity.descrChave
            )
        }
}
