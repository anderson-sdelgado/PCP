package br.com.usinasantafe.pcp.presenter.view.veiculo.foto

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import br.com.usinasantafe.pcp.R
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.presenter.theme.MsgErrors
import br.com.usinasantafe.pcp.presenter.theme.PCPTheme
import br.com.usinasantafe.pcp.presenter.theme.TextButtonDesign
import br.com.usinasantafe.pcp.presenter.theme.TitleDesign
import br.com.usinasantafe.pcp.utils.UiStatusState
import coil.compose.AsyncImage
import java.io.File

@Composable
fun FotoScreen(
    viewModel: FotoViewModel = hiltViewModel(),
    onNavObs: () -> Unit,
    onNavMovEquipList: () -> Unit,
    onNavDetalhe: () -> Unit
) {
    PCPTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(Unit) {
                viewModel.recoverData()
            }

            FotoContent(
                flowApp = uiState.flowApp,
                fotos = uiState.fotos,
                newFotos = uiState.newFoto,
                addFoto = viewModel::addFoto,
                removeFoto = viewModel::removeFoto,
                setNewFoto = viewModel::setNewFoto,
                save = viewModel::save,
                onCloseDialog = viewModel::onCloseDialog,
                status = uiState.status,
                onNavObs = onNavObs,
                onNavMovEquipList = onNavMovEquipList,
                onNavDetalhe = onNavDetalhe,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
fun FotoContent(
    flowApp: FlowApp,
    fotos: List<String>,
    newFotos: String?,
    addFoto: (String) -> Unit,
    removeFoto: (String) -> Unit,
    setNewFoto: (String) -> Unit,
    save: () -> Unit,
    onCloseDialog: () -> Unit,
    status: UiStatusState,
    onNavObs: () -> Unit,
    onNavMovEquipList: () -> Unit,
    onNavDetalhe: () -> Unit,
    modifier: Modifier = Modifier
) {

    val context = LocalContext.current
    val currentNewPhoto by rememberUpdatedState(newFotos)

    val takePictureLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.TakePicture()
        ) { success ->

            if (success) {
                currentNewPhoto?.let { path ->
                    addFoto(path)
                }
            }

        }

    val cameraPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                currentNewPhoto?.let { path ->
                    val file = File(path)
                    if (!file.exists()) return@let
                    val uri = FileProvider.getUriForFile(
                        context,
                        "${context.packageName}.provider",
                        file
                    )
                    takePictureLauncher.launch(uri)
                }
            }
        }

    Column(
        modifier = modifier.padding(16.dp)
    ) {
        TitleDesign(text = stringResource(id = R.string.text_title_photo))
        Spacer(modifier = Modifier.height(16.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(fotos) { path ->
                Box(
                    modifier = Modifier.aspectRatio(1f)
                ) {

                    AsyncImage(
                        model = path,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .size(32.dp)
                            .background(
                                color = Color.Black.copy(alpha = 0.7f),
                                shape = CircleShape
                            )
                            .clickable {
                                removeFoto(path)
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = stringResource(id = R.string.text_delete_photo),
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        val prefix = stringResource(id = R.string.text_name_photo)
        val suffix = stringResource(id = R.string.text_extension_photo)
        Button(
            enabled = fotos.size < MAX_FOTOS,
            modifier = Modifier
                .fillMaxWidth(),
            onClick = {
                try {
                    val photoDir = File(context.filesDir, "fotos")

                    if (!photoDir.exists()) {
                        photoDir.mkdirs()
                    }

                    val file = File.createTempFile(
                        prefix,
                        suffix,
                        photoDir
                    )

                    val uri = FileProvider.getUriForFile(
                        context,
                        "${context.packageName}.provider",
                        file
                    )

                    setNewFoto(file.absolutePath)
                    if (
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {
                        takePictureLauncher.launch(uri)
                    } else {

                        cameraPermissionLauncher.launch(
                            Manifest.permission.CAMERA
                        )

                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        ) {
            Text(
                text = stringResource(id = R.string.text_take_photo),
                fontSize = 20.sp,
                modifier = Modifier
                    .padding(vertical = 10.dp)
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.Center,
        ) {
            Button(
                onClick = onNavObs,
                modifier = Modifier.weight(1f)
            ) {
                TextButtonDesign(
                    text = stringResource(id = R.string.text_pattern_return)
                )
            }
            Button(
                onClick = save,
                modifier = Modifier.weight(1f),
            ) {
                TextButtonDesign(
                    text = stringResource(id = R.string.text_pattern_ok)
                )
            }
        }
        BackHandler {}

        if (status.flagDialog) {
            MsgErrors(status.errors, onCloseDialog, status.failure)
        }
    }

    LaunchedEffect(status.flagAccess) {
        if (status.flagAccess) {
            when (flowApp) {
                FlowApp.ADD -> onNavMovEquipList()
                FlowApp.CHANGE -> onNavDetalhe()
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun FotoPagePreview() {
    PCPTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            FotoContent(
                flowApp = FlowApp.ADD,
                fotos = emptyList(),
                newFotos = null,
                addFoto = {},
                setNewFoto = {},
                removeFoto = {},
                save = {},
                onCloseDialog = {},
                status = UiStatusState(),
                onNavObs = {},
                onNavMovEquipList = {},
                onNavDetalhe = {},
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}