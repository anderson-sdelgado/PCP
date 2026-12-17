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

class IListFotoTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = IListFoto(
        movEquipProprioRepository = movEquipProprioRepository,
        movEquipVisitTercRepository = movEquipVisitTercRepository,
        movEquipResidenciaRepository = movEquipResidenciaRepository
    )
    private val flowApp = FlowApp.CHANGE
    private val id = 17

    @Test
    fun `Return photos from own vehicle repository`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipProprioRepository.listFoto(flowApp, id))
            .thenReturn(Result.success(fotos))

        val result = usecase(FlowVeiculo.PROPRIO, flowApp, id)

        assertEquals(fotos, result.getOrThrow())
        verify(movEquipProprioRepository).listFoto(flowApp, id)
    }

    @Test
    fun `Return photos from own vehicle repository with ADD flow`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipProprioRepository.listFoto(FlowApp.ADD, id))
            .thenReturn(Result.success(fotos))

        val result = usecase(FlowVeiculo.PROPRIO, FlowApp.ADD, id)

        assertEquals(fotos, result.getOrThrow())
        verify(movEquipProprioRepository).listFoto(FlowApp.ADD, id)
    }

    @Test
    fun `Return failure from own vehicle repository`() = runTest {
        whenever(movEquipProprioRepository.listFoto(flowApp, id))
            .thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.listFoto",
                    "-",
                    Exception()
                )
            )

        val result = usecase(FlowVeiculo.PROPRIO, flowApp, id)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IListFoto -> IMovEquipProprioRepository.listFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Return photos from visitor or third party repository`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipVisitTercRepository.listFoto(flowApp, id))
            .thenReturn(Result.success(fotos))

        val result = usecase(FlowVeiculo.VISITANTE_TERCEIRO, flowApp, id)

        assertEquals(fotos, result.getOrThrow())
        verify(movEquipVisitTercRepository).listFoto(flowApp, id)
    }

    @Test
    fun `Return photos from visitor or third party repository with ADD flow`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipVisitTercRepository.listFoto(FlowApp.ADD, id))
            .thenReturn(Result.success(fotos))

        val result = usecase(FlowVeiculo.VISITANTE_TERCEIRO, FlowApp.ADD, id)

        assertEquals(fotos, result.getOrThrow())
        verify(movEquipVisitTercRepository).listFoto(FlowApp.ADD, id)
    }

    @Test
    fun `Return failure from visitor or third party repository`() = runTest {
        whenever(movEquipVisitTercRepository.listFoto(flowApp, id))
            .thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.listFoto",
                    "-",
                    Exception()
                )
            )

        val result = usecase(FlowVeiculo.VISITANTE_TERCEIRO, flowApp, id)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IListFoto -> IMovEquipVisitTercRepository.listFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Return photos from residence repository`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipResidenciaRepository.listFoto(flowApp, id))
            .thenReturn(Result.success(fotos))

        val result = usecase(FlowVeiculo.RESIDENCIA, flowApp, id)

        assertEquals(fotos, result.getOrThrow())
        verify(movEquipResidenciaRepository).listFoto(flowApp, id)
    }

    @Test
    fun `Return photos from residence repository with ADD flow`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipResidenciaRepository.listFoto(FlowApp.ADD, id))
            .thenReturn(Result.success(fotos))

        val result = usecase(FlowVeiculo.RESIDENCIA, FlowApp.ADD, id)

        assertEquals(fotos, result.getOrThrow())
        verify(movEquipResidenciaRepository).listFoto(FlowApp.ADD, id)
    }

    @Test
    fun `Return failure from residence repository`() = runTest {
        whenever(movEquipResidenciaRepository.listFoto(flowApp, id))
            .thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.listFoto",
                    "-",
                    Exception()
                )
            )

        val result = usecase(FlowVeiculo.RESIDENCIA, flowApp, id)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IListFoto -> IMovEquipResidenciaRepository.listFoto",
            result.exceptionOrNull()!!.message
        )
    }
}
