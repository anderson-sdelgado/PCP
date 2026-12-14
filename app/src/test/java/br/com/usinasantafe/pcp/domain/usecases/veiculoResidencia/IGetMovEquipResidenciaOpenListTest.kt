package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date

class IGetMovEquipResidenciaOpenListTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = IGetMovEquipResidenciaOpenList(
        movEquipResidenciaRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository ListOpen`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.listOpen()
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.listOpen",
                    "-",
                    Exception()
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetMovEquipResidenciaOpenList -> IMovEquipResidenciaRepository.listOpen",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return model list if GetMovEquipResidenciaOpenListImpl execute successfully`() =
        runTest {
            val model = MovEquipResidencia(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 1000,
                idLocalMovEquipResidencia = 1000,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERVACAO TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            val list = listOf(model)
            whenever(
                movEquipResidenciaRepository.listOpen()
            ).thenReturn(
                Result.success(list)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            val modelList = result.getOrNull()!!
            assertEquals(
                1,
                modelList.size
            )
            assertEquals(
                1,
                modelList[0].id
            )
            assertEquals(
                "09/08/2024 11:21",
                modelList[0].dthr
            )
            assertEquals(
                "VEICULO TESTE",
                modelList[0].veiculo
            )
            assertEquals(
                "PLACA TESTE",
                modelList[0].placa
            )
            assertEquals(
                "MOTORISTA TESTE",
                modelList[0].motorista
            )
            assertEquals(
                "ENTRADA",
                modelList[0].tipoMov
            )
        }
}