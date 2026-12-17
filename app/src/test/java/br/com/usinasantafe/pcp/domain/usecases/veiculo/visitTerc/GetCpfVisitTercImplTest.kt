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

class GetCpfVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val terceiroRepository = mock<TerceiroRepository>()
    private val visitanteRepository = mock<VisitanteRepository>()
    private val usecase = IGetCpfVisitTerc(
        movEquipVisitTercRepository = movEquipVisitTercRepository,
        terceiroRepository = terceiroRepository,
        visitanteRepository = visitanteRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository GetType`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                "-",
                Exception()
            )
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetCpfVisitTerc -> IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository GetIdVisitTerc`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                TypeVisitTerc.TERCEIRO
            )
        )
        whenever(
            movEquipVisitTercRepository.getIdVisitTercById(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRepository.getIdVisitTercById",
                "-",
                Exception()
            )
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetCpfVisitTerc -> IMovEquipVisitTercRepository.getIdVisitTercById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in TerceiroRepository GetCpf`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                TypeVisitTerc.TERCEIRO
            )
        )
        whenever(
            movEquipVisitTercRepository.getIdVisitTercById(
                id = 1
            )
        ).thenReturn(
            Result.success(10)
        )
        whenever(
            terceiroRepository.getCpfById(
                id = 10
            )
        ).thenReturn(
            resultFailure(
                "ITerceiroRepository.getCpfById",
                "-",
                Exception()
            )
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetCpfVisitTerc -> ITerceiroRepository.getCpfById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in VisitanteRepository GetCpf`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                TypeVisitTerc.VISITANTE
            )
        )
        whenever(
            movEquipVisitTercRepository.getIdVisitTercById(
                id = 1
            )
        ).thenReturn(
            Result.success(10)
        )
        whenever(
            visitanteRepository.getCpfById(
                id = 10
            )
        ).thenReturn(
            resultFailure(
                "IVisitanteRepository.getCpfById",
                "-",
                Exception()
            )
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetCpfVisitTerc -> IVisitanteRepository.getCpfById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return cpf if GetCpf execute successfully of Terceiro`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                TypeVisitTerc.TERCEIRO
            )
        )
        whenever(
            movEquipVisitTercRepository.getIdVisitTercById(
                id = 1
            )
        ).thenReturn(
            Result.success(10)
        )
        whenever(
            terceiroRepository.getCpfById(
                id = 10
            )
        ).thenReturn(
            Result.success("123.456.789-00")
        )
        val result = usecase(id = 1)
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
    fun `Check return cpf if GetCpf execute successfully of Visitante`() = runTest {
        whenever(
            movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                TypeVisitTerc.VISITANTE
            )
        )
        whenever(
            movEquipVisitTercRepository.getIdVisitTercById(
                id = 1
            )
        ).thenReturn(
            Result.success(10)
        )
        whenever(
            visitanteRepository.getCpfById(
                id = 10
            )
        ).thenReturn(
            Result.success("123.456.789-01")
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "123.456.789-01",
            result.getOrNull()!!
        )
    }

}