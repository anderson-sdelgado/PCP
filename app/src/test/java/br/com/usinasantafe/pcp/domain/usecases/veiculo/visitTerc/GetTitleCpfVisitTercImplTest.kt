package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class GetTitleCpfVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = IGetTitleCpfVisitTerc(
        movEquipVisitTercRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository getTypeVisitTerc`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetTitleCpfVisitTerc -> IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return title if GetTitleCpfVisitTercImpl execute success`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(TypeVisitTerc.VISITANTE)
        )
        val result = usecase(
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "VISITANTE",
            result.getOrNull()!!
        )
    }
}