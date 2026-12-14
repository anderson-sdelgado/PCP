package br.com.usinasantafe.pcp.presenter.configuration.config

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.config.GetConfigInternal
import br.com.usinasantafe.pcp.domain.usecases.config.UpdateConfig
import br.com.usinasantafe.pcp.domain.usecases.config.SetFinishUpdateAllTable
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableChave
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableColab
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableEquip
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableFluxo
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableLocal
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableLocalTrab
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableRLocalFluxo
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableTerceiro
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableVisitante
import br.com.usinasantafe.pcp.lib.Errors
import br.com.usinasantafe.pcp.utils.percentage
import br.com.usinasantafe.pcp.presenter.model.*
import br.com.usinasantafe.pcp.presenter.view.configuration.config.ConfigState
import br.com.usinasantafe.pcp.presenter.view.configuration.config.ConfigViewModel
import br.com.usinasantafe.pcp.utils.UiStatusStateUpdate
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever


@ExperimentalCoroutinesApi
class ConfigViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getConfigInternal = mock<GetConfigInternal>()
    private val updateConfig = mock<UpdateConfig>()
    private val updateTableChave = mock<UpdateTableChave>()
    private val updateTableColab = mock<UpdateTableColab>()
    private val updateTableEquip = mock<UpdateTableEquip>()
    private val updateTableFluxo = mock<UpdateTableFluxo>()
    private val updateTableLocal = mock<UpdateTableLocal>()
    private val updateTableLocalTrab = mock<UpdateTableLocalTrab>()
    private val updateTableRLocalFluxo = mock<UpdateTableRLocalFluxo>()
    private val updateTableTerceiro = mock<UpdateTableTerceiro>()
    private val updateTableVisitante = mock<UpdateTableVisitante>()
    private val setFinishUpdateAllTable = mock<SetFinishUpdateAllTable>()
    private val sizeAll = 28f
    private var contWhenever = 0f
    private var contResult = 0f
    private var contUpdate = 0f

    private fun getViewModel() = ConfigViewModel(
        getConfigInternal = getConfigInternal,
        updateConfig = updateConfig,
        updateTableChave = updateTableChave,
        updateTableColab = updateTableColab,
        updateTableEquip = updateTableEquip,
        updateTableFluxo = updateTableFluxo,
        updateTableLocal = updateTableLocal,
        updateTableLocalTrab = updateTableLocalTrab,
        updateTableRLocalFluxo = updateTableRLocalFluxo,
        updateTableTerceiro = updateTableTerceiro,
        updateTableVisitante = updateTableVisitante,
        setFinishUpdateAllTable = setFinishUpdateAllTable,
    )

    @Test
    fun `Check return null if don't have Config table internal`() = runTest {
        whenever(
            getConfigInternal()
        ).thenReturn(
            Result.success(null)
        )
        val viewModel = getViewModel()
        viewModel.recoverDataConfig()
        assertEquals(
            "",
            viewModel.uiState.value.number
        )
        assertEquals(
            "",
            viewModel.uiState.value.password
        )
    }

    @Test
    fun `Check return data if have Config table internal`() = runTest {
        val configModel = ConfigModel(
            number = "16997417840",
            password = "12345"
        )
        whenever(
            getConfigInternal()
        ).thenReturn(
            Result.success(configModel)
        )
        val viewModel = getViewModel()
        viewModel.recoverDataConfig()
        assertEquals(
            "16997417840",
            viewModel.uiState.value.number
        )
        assertEquals(
            "12345",
            viewModel.uiState.value.password
        )
    }

    @Test
    fun `Check return msg when field empty`() = runTest {
        val viewModel = getViewModel()
        viewModel.onSaveAndUpdate().join()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            Errors.FIELD_EMPTY,
            viewModel.uiState.value.status.errors
        )
    }

    @Test
    fun `Check return failure if UpdateConfig emits failure`() = runTest {
        whenever(
            updateConfig(
                number = "16997417840",
                password = "12345",
                version = "6.00",
                sizeAll = 3f,
                count = 1f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagDialog = true,
                    flagFailure = true,
                    errors = Errors.TOKEN,
                    failure = "UpdateConfig -> ConfigRepository.send -> java.lang.Exception"
                )
            )
        )
        val viewModel = getViewModel()
        viewModel.onNumberChanged("16997417840")
        viewModel.onPasswordChanged("12345")
        viewModel.onVersionChanged("6.00")
        viewModel.onSaveAndUpdate().join()
        val status = viewModel.uiState.value.status
        assertEquals(true, status.flagDialog)
        assertEquals(true, status.flagFailure)
        assertEquals(Errors.TOKEN, status.errors)
        assertEquals(
            "ConfigViewModel.onSaveAndUpdate -> UpdateConfig -> ConfigRepository.send -> java.lang.Exception",
            status.failure
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateChave`() = runTest {
        whenever(
            updateTableChave(
                sizeAll = sizeAll,
                count = 1f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(1f, sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanChave -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(2, result.count())
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(1f, sizeAll)
                )
            ),
            result[0]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanChave -> java.lang.NullPointerException"
                )
            ),
            result[1]
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateColab`() = runTest {
        val qtdBefore = 1f
        wheneverSuccessChave()
        whenever(
            updateTableColab(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanColab -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(
            ((qtdBefore * 3) + 2).toInt(),
            result.count()
        )
        checkResultUpdateChave(result)
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                )
            ),
            result[(qtdBefore * 3).toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException"
                )
            ),
            result[((qtdBefore * 3) + 1).toInt()]
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateEquip`() = runTest {
        val qtdBefore = 2f
        wheneverSuccessChave()
        wheneverSuccessColab()
        whenever(
            updateTableEquip(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanEquip -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(
            ((qtdBefore * 3) + 2).toInt(),
            result.count()
        )
        checkResultUpdateChave(result)
        checkResultUpdateColab(result)
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                )
            ),
            result[(qtdBefore * 3).toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanEquip -> java.lang.NullPointerException"
                )
            ),
            result[((qtdBefore * 3) + 1).toInt()]
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateFluxo`() = runTest {
        val qtdBefore = 3f
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        whenever(
            updateTableFluxo(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanFluxo -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(
            ((qtdBefore * 3) + 2).toInt(),
            result.count()
        )
        checkResultUpdateChave(result)
        checkResultUpdateColab(result)
        checkResultUpdateEquip(result)
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                )
            ),
            result[(qtdBefore * 3).toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanFluxo -> java.lang.NullPointerException"
                )
            ),
            result[((qtdBefore * 3) + 1).toInt()]
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateLocal`() = runTest {
        val qtdBefore = 4f
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        wheneverSuccessFluxo()
        whenever(
            updateTableLocal(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanLocal -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(
            ((qtdBefore * 3) + 2).toInt(),
            result.count()
        )
        checkResultUpdateChave(result)
        checkResultUpdateColab(result)
        checkResultUpdateEquip(result)
        checkResultUpdateFluxo(result)
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                )
            ),
            result[(qtdBefore * 3).toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanLocal -> java.lang.NullPointerException"
                )
            ),
            result[((qtdBefore * 3) + 1).toInt()]
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateLocalTrab`() = runTest {
        val qtdBefore = 5f
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        wheneverSuccessFluxo()
        wheneverSuccessLocal()
        whenever(
            updateTableLocalTrab(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanLocalTrab -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(((qtdBefore * 3) + 2).toInt(), result.count())
        checkResultUpdateChave(result)
        checkResultUpdateColab(result)
        checkResultUpdateEquip(result)
        checkResultUpdateFluxo(result)
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                )
            ),
            result[(qtdBefore * 3).toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanLocalTrab -> java.lang.NullPointerException"
                )
            ),
            result[((qtdBefore * 3) + 1).toInt()]
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateRLocalFluxo`() = runTest {
        val qtdBefore = 6f
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        wheneverSuccessFluxo()
        wheneverSuccessLocal()
        wheneverSuccessLocalTrab()
        whenever(
            updateTableRLocalFluxo(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanRLocalFluxo -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(((qtdBefore * 3) + 2).toInt(), result.count())
        checkResultUpdateChave(result)
        checkResultUpdateColab(result)
        checkResultUpdateEquip(result)
        checkResultUpdateFluxo(result)
        checkResultUpdateLocal(result)
        checkResultUpdateLocalTrab(result)
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                )
            ),
            result[(qtdBefore * 3).toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanRLocalFluxo -> java.lang.NullPointerException"
                )
            ),
            result[((qtdBefore * 3) + 1).toInt()]
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateTerceiro`() = runTest {
        val qtdBefore = 7f
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        wheneverSuccessFluxo()
        wheneverSuccessLocal()
        wheneverSuccessLocalTrab()
        wheneverSuccessRLocalFluxo()
        whenever(
            updateTableTerceiro(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanTerceiro -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(((qtdBefore * 3) + 2).toInt(), result.count())
        checkResultUpdateChave(result)
        checkResultUpdateColab(result)
        checkResultUpdateEquip(result)
        checkResultUpdateFluxo(result)
        checkResultUpdateLocal(result)
        checkResultUpdateLocalTrab(result)
        checkResultUpdateRLocalFluxo(result)
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                )
            ),
            result[(qtdBefore * 3).toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanTerceiro -> java.lang.NullPointerException"
                )
            ),
            result[((qtdBefore * 3) + 1).toInt()]
        )
    }

    @Test
    fun `Check return failure usecase if have error in usecase UpdateVisitante`() = runTest {
        val qtdBefore = 8f
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        wheneverSuccessFluxo()
        wheneverSuccessLocal()
        wheneverSuccessLocalTrab()
        wheneverSuccessRLocalFluxo()
        wheneverSuccessTerceiro()
        whenever(
            updateTableVisitante(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanVisitante -> java.lang.NullPointerException",
                )
            )
        )
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(((qtdBefore * 3) + 2).toInt(), result.count())
        checkResultUpdateChave(result)
        checkResultUpdateColab(result)
        checkResultUpdateEquip(result)
        checkResultUpdateFluxo(result)
        checkResultUpdateLocal(result)
        checkResultUpdateLocalTrab(result)
        checkResultUpdateRLocalFluxo(result)
        checkResultUpdateTerceiro(result)
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                )
            ),
            result[(qtdBefore * 3).toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    flagProgress = true,
                    currentProgress = 1f,
                    failure = "ConfigViewModel.updateAllDatabase -> CleanVisitante -> java.lang.NullPointerException"
                )
            ),
            result[((qtdBefore * 3) + 1).toInt()]
        )
    }

    @Test
    fun `Check return failure if SetFinishUpdateAllTable fails`() = runTest {
        wheneverSuccessUpdateConfig()
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        wheneverSuccessFluxo()
        wheneverSuccessLocal()
        wheneverSuccessLocalTrab()
        wheneverSuccessRLocalFluxo()
        wheneverSuccessTerceiro()
        wheneverSuccessVisitante()
        whenever(
            setFinishUpdateAllTable()
        ).thenReturn(
            resultFailure(
                "ISetFinishUpdateAllTable",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel()
        viewModel.onNumberChanged("16997417840")
        viewModel.onPasswordChanged("12345")
        viewModel.onVersionChanged("6.00")
        viewModel.onSaveAndUpdate().join()
        val status = viewModel.uiState.value.status
        assertEquals(true, status.flagDialog)
        assertEquals(true, status.flagFailure)
        assertEquals(Errors.UPDATE, status.errors)
        assertEquals(
            "ConfigViewModel.onSaveAndUpdate -> ConfigViewModel.updateState -> ISetFinishUpdateAllTable -> java.lang.Exception",
            status.failure
        )
    }

    @Test
    fun `check return success if all update run correctly`() = runTest {
        val qtdBefore = 9f
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        wheneverSuccessFluxo()
        wheneverSuccessLocal()
        wheneverSuccessLocalTrab()
        wheneverSuccessRLocalFluxo()
        wheneverSuccessTerceiro()
        wheneverSuccessVisitante()
        val viewModel = getViewModel()
        val result = viewModel.updateAllDatabase().toList()
        assertEquals((qtdBefore * 3).toInt(), result.count())
        checkResultUpdateChave(result)
        checkResultUpdateColab(result)
        checkResultUpdateEquip(result)
        checkResultUpdateFluxo(result)
        checkResultUpdateLocal(result)
        checkResultUpdateLocalTrab(result)
        checkResultUpdateRLocalFluxo(result)
        checkResultUpdateTerceiro(result)
        checkResultUpdateVisitante(result)
    }

    @Test
    fun `check return success if save and update all database succeeds`() = runTest {
        wheneverSuccessUpdateConfig()
        wheneverSuccessChave()
        wheneverSuccessColab()
        wheneverSuccessEquip()
        wheneverSuccessFluxo()
        wheneverSuccessLocal()
        wheneverSuccessLocalTrab()
        wheneverSuccessRLocalFluxo()
        wheneverSuccessTerceiro()
        wheneverSuccessVisitante()
        whenever(setFinishUpdateAllTable()).thenReturn(Result.success(Unit))
        val viewModel = getViewModel()
        viewModel.onNumberChanged("16997417840")
        viewModel.onPasswordChanged("12345")
        viewModel.onVersionChanged("6.00")
        viewModel.onSaveAndUpdate().join()
        assertEquals(false, viewModel.uiState.value.status.flagAccess)
        assertEquals(true, viewModel.uiState.value.status.flagDialog)
    }

    private fun wheneverSuccessUpdateConfig() = runTest {
        whenever(
            updateConfig(
                number = "16997417840",
                password = "12345",
                version = "6.00",
                sizeAll = 3f,
                count = 1f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 3f)),
                UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 3f)),
                UiStatusStateUpdate(flagProgress = true, currentProgress = 1f)
            )
        )
    }

    private fun wheneverSuccessChave() =
        runTest {
            whenever(
                updateTableChave(
                    sizeAll = sizeAll,
                    count = ++contUpdate
                )
            ).thenReturn(
                flowOf(
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contWhenever, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contWhenever, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contWhenever, sizeAll)
                    ),
                )
            )
        }

    private fun checkResultUpdateChave(result: List<ConfigState>) =
        runTest {
            assertEquals(
                ConfigState(
                    status = UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contResult, sizeAll)
                    )
                ),
                result[contResult.toInt()]
            )
            assertEquals(
                ConfigState(
                    status = UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contResult, sizeAll)
                    )
                ),
                result[contResult.toInt()]
            )
            assertEquals(
                ConfigState(
                    status = UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contResult, sizeAll)
                    )
                ),
                result[contResult.toInt()]
            )
        }

    private fun wheneverSuccessColab() = runTest {
        whenever(
            updateTableColab(
                sizeAll = sizeAll,
                count = ++contUpdate
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
            )
        )
    }

    private fun checkResultUpdateColab(result: List<ConfigState>) =
        runTest {
            assertEquals(
                ConfigState(
                    status = UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contResult, sizeAll)
                    )
                ),
                result[contResult.toInt()]
            )
            assertEquals(
                ConfigState(
                    status = UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contResult, sizeAll)
                    )
                ),
                result[contResult.toInt()]
            )
            assertEquals(
                ConfigState(
                    status = UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(++contResult, sizeAll)
                    )
                ),
                result[contResult.toInt()]
            )
        }

    private fun wheneverSuccessEquip() = runTest {
        whenever(
            updateTableEquip(
                sizeAll = sizeAll,
                count = ++contUpdate
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
            )
        )
    }

    private fun checkResultUpdateEquip(result: List<ConfigState>) = runTest {
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
    }

    private fun wheneverSuccessFluxo() = runTest {
        whenever(
            updateTableFluxo(
                sizeAll = sizeAll,
                count = ++contUpdate
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
            )
        )
    }

    private fun checkResultUpdateFluxo(result: List<ConfigState>) = runTest {
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
    }

    private fun wheneverSuccessLocal() = runTest {
        whenever(
            updateTableLocal(
                sizeAll = sizeAll,
                count = ++contUpdate
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
            )
        )
    }

    private fun checkResultUpdateLocal(result: List<ConfigState>) = runTest {
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
    }

    private fun wheneverSuccessLocalTrab() = runTest {
        whenever(
            updateTableLocalTrab(
                sizeAll = sizeAll,
                count = ++contUpdate
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
            )
        )
    }

    private fun checkResultUpdateLocalTrab(result: List<ConfigState>) = runTest {
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
    }

    private fun wheneverSuccessRLocalFluxo() = runTest {
        whenever(
            updateTableRLocalFluxo(
                sizeAll = sizeAll,
                count = ++contUpdate
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
            )
        )
    }

    private fun checkResultUpdateRLocalFluxo(result: List<ConfigState>) = runTest {
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
    }

    private fun wheneverSuccessTerceiro() = runTest {
        whenever(
            updateTableTerceiro(
                sizeAll = sizeAll,
                count = ++contUpdate
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
            )
        )
    }

    private fun checkResultUpdateTerceiro(result: List<ConfigState>) = runTest {
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
    }

    private fun wheneverSuccessVisitante() = runTest {
        whenever(
            updateTableVisitante(
                sizeAll = sizeAll,
                count = ++contUpdate
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contWhenever, sizeAll)
                ),
            )
        )
    }

    private fun checkResultUpdateVisitante(result: List<ConfigState>) = runTest {
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
        assertEquals(
            ConfigState(
                status = UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(++contResult, sizeAll)
                )
            ),
            result[contResult.toInt()]
        )
    }

}
