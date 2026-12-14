package br.com.usinasantafe.pcp.infra.repositories.stable

import br.com.usinasantafe.pcp.domain.entities.stable.Equip
import br.com.usinasantafe.pcp.infra.datasource.room.stable.EquipRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.retrofit.stable.EquipRetrofitDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.stable.EquipRetrofitModel
import br.com.usinasantafe.pcp.infra.models.room.stable.EquipRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IEquipRepositoryTest {

    private val equipRoomDatasource = mock<EquipRoomDatasource>()
    private val equipRetrofitDatasource = mock<EquipRetrofitDatasource>()
    private val repository = IEquipRepository(
        equipRoomDatasource,
        equipRetrofitDatasource
    )

    @Test
    fun `Check execution correct deleteAll`() = runTest {
        whenever(
            equipRoomDatasource.deleteAll()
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
            equipRoomDatasource.deleteAll()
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
            "IEquipRepository.deleteAll",
            result.exceptionOrNull()!!.message
        )
    }

    val token = "Bearer E49AD0C7AAA85FA6AB01FFD4AF7205C7"

    @Test
    fun `Check failure Datasource in recover data`() = runTest {
        whenever(
            equipRetrofitDatasource.listAll(token)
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
            "IEquipRepository.listAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check data is correct in recover data`() = runTest {
        val entityList = listOf(
            Equip(
                idEquip = 10,
                nroEquip = 19759,
                descrEquip = "teste"
            )
        )
        val retrofitModelList = listOf(
            EquipRetrofitModel(
                idEquip = 10,
                nroEquip = 19759,
                descrEquip = "teste"
            )
        )
        whenever(
            equipRetrofitDatasource.listAll(token)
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
        val equipList = listOf(
            Equip(
                idEquip = 10,
                nroEquip = 19759,
                descrEquip = "teste"
            )
        )
        val equipRoomModelList = listOf(
            EquipRoomModel(
                idEquip = 10,
                nroEquip = 19759,
                descrEquip = "teste"
            )
        )
        whenever(
            equipRoomDatasource.addAll(equipRoomModelList)
        ).thenReturn(
            Result.success(
                Unit
            )
        )
        val result = repository.addAll(equipList)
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
        val equipList = listOf(
            Equip(
                idEquip = 10,
                nroEquip = 19759,
                descrEquip = "teste"
            )
        )
        val equipRoomModelList = listOf(
            EquipRoomModel(
                idEquip = 10,
                nroEquip = 19759,
                descrEquip = "teste"
            )
        )
        whenever(
            equipRoomDatasource.addAll(equipRoomModelList)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.addAll(equipList)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IEquipRepository.addAll",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return false if not exist Equip`() = runTest {
        whenever(
            equipRoomDatasource.hasNro(100)
        ).thenReturn(
            Result.success(false)
        )
        val result = repository.hasNro(100)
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
    fun `Check return true if exist Equip`() = runTest {
        whenever(
            equipRoomDatasource.hasNro(100)
        ).thenReturn(
            Result.success(true)
        )
        val result = repository.hasNro(100)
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
    fun `Check return failure if have error in checkNro Datasource`() = runTest {
        whenever(
            equipRoomDatasource.hasNro(100)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.hasNro(100)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IEquipRepository.hasNro",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return failure if have failure in EquipRoomDatasource getNro`() = runTest {
        whenever(
            equipRoomDatasource.getNroById(1)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.getNroById(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IEquipRepository.getNroById",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return failure if have failure in EquipRoomDatasource getNro return 0`() = runTest {
        whenever(
            equipRoomDatasource.getNroById(1)
        ).thenReturn(
            Result.success(0)
        )
        val result = repository.getNroById(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IEquipRepository.getNroById -> Nro is 0",
            result.exceptionOrNull()!!.message
        )
        assertEquals("java.lang.Exception: Nro is 0", result.exceptionOrNull()!!.cause.toString())
    }

    @Test
    fun `Check return nroEquip if EquipRoomDatasource getNro execute successfully`() = runTest {
        whenever(
            equipRoomDatasource.getNroById(1)
        ).thenReturn(
            Result.success(100)
        )
        val result = repository.getNroById(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            100,
            result.getOrNull()!!
        )
    }


    @Test
    fun `Check return failure if have failure in EquipRoomDatasource getId`() = runTest {
        whenever(
            equipRoomDatasource.getIdByNro(1)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.getIdByNro(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IEquipRepository.getIdByNro",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return failure if have failure in EquipRoomDatasource getId return 0`() = runTest {
        whenever(
            equipRoomDatasource.getIdByNro(100)
        ).thenReturn(
            Result.success(0)
        )
        val result = repository.getIdByNro(100)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IEquipRepository.getIdByNro -> Id is 0",
            result.exceptionOrNull()!!.message
        )
        assertEquals("java.lang.Exception: Id is 0", result.exceptionOrNull()!!.cause.toString())
    }

    @Test
    fun `Check return idEquip if EquipRoomDatasource getId execute successfully`() = runTest {
        whenever(
            equipRoomDatasource.getIdByNro(100)
        ).thenReturn(
            Result.success(10)
        )
        val result = repository.getIdByNro(100)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            10,
            result.getOrNull()!!
        )
    }

}