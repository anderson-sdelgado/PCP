package br.com.usinasantafe.pcp.presenter.view.splash

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure // Já presente
import br.com.usinasantafe.pcp.domain.usecases.initial.AdjustConfig
import br.com.usinasantafe.pcp.domain.usecases.initial.CheckMovOpen
import br.com.usinasantafe.pcp.domain.usecases.initial.DeleteMovSent
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class SplashViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // PADRONIZADO: Mocks declarados como propriedades da classe
    private val adjustConfig = mock<AdjustConfig>()
    private val deleteMovSent = mock<DeleteMovSent>()
    private val checkMovOpen = mock<CheckMovOpen>()

    // PADRONIZADO: Helper function usa os mocks da classe
    private fun getViewModel() = SplashViewModel(
        adjustConfig = adjustConfig,
        deleteMovSent = deleteMovSent,
        checkMovOpen = checkMovOpen
    )

    @Test
    fun `Check initial state`() = runTest { // Renomeado para clareza: `Check initial state and setOpenDialog`
        val viewModel = getViewModel()
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificando estado inicial (assumindo sem falha)
        assertEquals( false,
            // Padronizado
            state.status.flagDialog
        )
        

        
        
    }

    @Test
    fun `Check return failure if have error in adjustConfig`() = runTest {
        whenever(
            adjustConfig("1.00")
        ).thenReturn(
            // PADRONIZADO: Usando resultFailure
            resultFailure(
                "AdjustConfig",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel()
        viewModel.initial("1.00")
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações completas de falha
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "SplashViewModel.initial -> AdjustConfig -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return failure if have error in deleteMovSent`() = runTest {
        whenever(
            adjustConfig("1.00")
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            deleteMovSent()
        ).thenReturn(
            // PADRONIZADO: Usando resultFailure
            resultFailure(
                "DeleteMovSent",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel()
        viewModel.initial("1.00")
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações completas de falha
        assertEquals( true,
            // Padronizado (substituído assertTrue)
            state.status.flagDialog
        )
        assertEquals( "SplashViewModel.initial -> DeleteMovSent -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return failure if have error in checkMovOpen`() = runTest {
        whenever(
            adjustConfig("1.00")
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            deleteMovSent()
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            checkMovOpen()
        ).thenReturn(
            // PADRONIZADO: Usando resultFailure
            resultFailure(
                "CheckMovOpen",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel()
        viewModel.initial("1.00")
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações completas de falha
        assertEquals( true,
            // Padronizado (substituído assertTrue)
            state.status.flagDialog
        )
        assertEquals( "SplashViewModel.initial -> CheckMovOpen -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return false and check data if processInitial execute successfully`() = runTest {
        whenever(
            adjustConfig("1.00")
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            deleteMovSent()
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            checkMovOpen()
        ).thenReturn(
            Result.success(false) // Movimento não aberto
        )
        val viewModel = getViewModel()
        viewModel.initial("1.00")
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações completas de sucesso
        assertEquals( false,
            // Padronizado (substituído assertFalse)
            state.status.flagDialog
        )
        assertEquals( true,
            // Padronizado (substituído assertTrue)
            state.status.flagAccess
        )
        assertEquals( false, // Resultado esperado do checkMovOpen
            // Padronizado (substituído assertFalse)
            state.flagMovOpen
        )
        
    }

    @Test
    fun `Check return true and check data if processInitial execute successfully`() = runTest {
        whenever(
            adjustConfig("1.00")
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            deleteMovSent()
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            checkMovOpen()
        ).thenReturn(
            Result.success(true) // Movimento aberto
        )
        val viewModel = getViewModel()
        viewModel.initial("1.00")
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações completas de sucesso
        assertEquals( false,
            // Padronizado (substituído assertFalse)
            state.status.flagDialog
        )
        assertEquals( true,
            // Padronizado (substituído assertTrue)
            state.status.flagAccess
        )
        assertEquals( true, // Resultado esperado do checkMovOpen
            // Padronizado (substituído assertTrue)
            state.flagMovOpen
        )
        
    }
}
