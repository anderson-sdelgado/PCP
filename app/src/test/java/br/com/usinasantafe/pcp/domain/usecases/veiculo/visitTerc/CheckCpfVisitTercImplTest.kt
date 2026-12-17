package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class CheckCpfVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val terceiroRepository = mock<TerceiroRepository>()
    private val visitanteRepository = mock<VisitanteRepository>()
    private val usecase = ICheckCpfVisitTerc(
        movEquipVisitTercRepository,
        terceiroRepository,
        visitanteRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository GetTypeVisitTerc`() = runTest {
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
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckCpfVisitTerc -> IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in VisitanteRepository CheckCPF`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(TypeVisitTerc.VISITANTE)
        )
        whenever(
            visitanteRepository.hasCPF(
                cpf = "326.949.728-88"
            )
        ).thenReturn(
            resultFailure(
                "IVisitanteRepository.hasCPF",
                "-",
                Exception()
            )
        )
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckCpfVisitTerc -> IVisitanteRepository.hasCPF",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in TerceiroRepository CheckCPF`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(TypeVisitTerc.TERCEIRO)
        )
        whenever(
            terceiroRepository.hasCPF(
                cpf = "326.949.728-88"
            )
        ).thenReturn(
            resultFailure(
                "ITerceiroRepository.hasCPF",
                "-",
                Exception()
            )
        )
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckCpfVisitTerc -> ITerceiroRepository.hasCPF"
            , result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return false if CheckCPF is invalid`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(TypeVisitTerc.TERCEIRO)
        )
        whenever(
            terceiroRepository.hasCPF(
                cpf = "326.949.728-88"
            )
        ).thenReturn(
            Result.success(false)
        )
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()
        )
    }

    @Test
    fun `Check return false if CheckCPF is valid`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(TypeVisitTerc.TERCEIRO)
        )
        whenever(
            terceiroRepository.hasCPF(
                cpf = "326.949.728-88"
            )
        ).thenReturn(
            Result.success(true)
        )
        val result = usecase(
            cpf = "326.949.728-88",
            flowApp = FlowApp.ADD,
            0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()
        )
    }
}