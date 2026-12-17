package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.FlowVeiculo
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class IAddFotoTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = IAddFoto(
        movEquipProprioRepository = movEquipProprioRepository,
        movEquipVisitTercRepository = movEquipVisitTercRepository,
        movEquipResidenciaRepository = movEquipResidenciaRepository
    )
    private val url = "foto-path"
    private val flowApp = FlowApp.CHANGE
    private val id = 17

    @Test
    fun `Return success from own vehicle repository`() = runTest {
        whenever(movEquipProprioRepository.addFoto(url, flowApp, id))
            .thenReturn(Result.success(Unit))

        val result = usecase(url, FlowVeiculo.PROPRIO, flowApp, id)

        assertEquals(true, result.isSuccess)
        verify(movEquipProprioRepository).addFoto(url, flowApp, id)
    }

    @Test
    fun `Return success from own vehicle repository with ADD flow`() = runTest {
        whenever(movEquipProprioRepository.addFoto(url, FlowApp.ADD, id))
            .thenReturn(Result.success(Unit))

        val result = usecase(url, FlowVeiculo.PROPRIO, FlowApp.ADD, id)

        assertEquals(true, result.isSuccess)
        verify(movEquipProprioRepository).addFoto(url, FlowApp.ADD, id)
    }

    @Test
    fun `Return failure from own vehicle repository`() = runTest {
        whenever(movEquipProprioRepository.addFoto(url, flowApp, id))
            .thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.addFoto",
                    "-",
                    Exception()
                )
            )

        val result = usecase(url, FlowVeiculo.PROPRIO, flowApp, id)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IAddFoto -> IMovEquipProprioRepository.addFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Return success from visitor or third party repository`() = runTest {
        whenever(movEquipVisitTercRepository.addFoto(url, flowApp, id))
            .thenReturn(Result.success(Unit))

        val result = usecase(url, FlowVeiculo.VISITANTE_TERCEIRO, flowApp, id)

        assertEquals(true, result.isSuccess)
        verify(movEquipVisitTercRepository).addFoto(url, flowApp, id)
    }

    @Test
    fun `Return success from visitor or third party repository with ADD flow`() = runTest {
        whenever(movEquipVisitTercRepository.addFoto(url, FlowApp.ADD, id))
            .thenReturn(Result.success(Unit))

        val result = usecase(url, FlowVeiculo.VISITANTE_TERCEIRO, FlowApp.ADD, id)

        assertEquals(true, result.isSuccess)
        verify(movEquipVisitTercRepository).addFoto(url, FlowApp.ADD, id)
    }

    @Test
    fun `Return failure from visitor or third party repository`() = runTest {
        whenever(movEquipVisitTercRepository.addFoto(url, flowApp, id))
            .thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.addFoto",
                    "-",
                    Exception()
                )
            )

        val result = usecase(url, FlowVeiculo.VISITANTE_TERCEIRO, flowApp, id)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IAddFoto -> IMovEquipVisitTercRepository.addFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Return success from residence repository`() = runTest {
        whenever(movEquipResidenciaRepository.addFoto(url, flowApp, id))
            .thenReturn(Result.success(Unit))

        val result = usecase(url, FlowVeiculo.RESIDENCIA, flowApp, id)

        assertEquals(true, result.isSuccess)
        verify(movEquipResidenciaRepository).addFoto(url, flowApp, id)
    }

    @Test
    fun `Return success from residence repository with ADD flow`() = runTest {
        whenever(movEquipResidenciaRepository.addFoto(url, FlowApp.ADD, id))
            .thenReturn(Result.success(Unit))

        val result = usecase(url, FlowVeiculo.RESIDENCIA, FlowApp.ADD, id)

        assertEquals(true, result.isSuccess)
        verify(movEquipResidenciaRepository).addFoto(url, FlowApp.ADD, id)
    }

    @Test
    fun `Return failure from residence repository`() = runTest {
        whenever(movEquipResidenciaRepository.addFoto(url, flowApp, id))
            .thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.addFoto",
                    "-",
                    Exception()
                )
            )

        val result = usecase(url, FlowVeiculo.RESIDENCIA, flowApp, id)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IAddFoto -> IMovEquipResidenciaRepository.addFoto",
            result.exceptionOrNull()!!.message
        )
    }
}
