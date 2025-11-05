package com.azeemi.petscan.ui

import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.azeemi.petscan.PetScanViewModel
import com.azeemi.petscan.presentation.CameraCaptureScreen

@RequiresApi(Build.VERSION_CODES.Q)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetScanScreen(viewModel: PetScanViewModel = viewModel()) {
    val context = LocalContext.current
    val result by viewModel.result.collectAsState()
    var capturedImageUri by remember { mutableStateOf<Uri?>(null) }
    var showCamera by remember { mutableStateOf(false) }

    // Gallery Picker
    val galleryLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        capturedImageUri = uri
        uri?.let {
            val thumbnail = context.contentResolver.loadThumbnail(uri, android.util.Size(160, 160), null)
            val bitmap = BitmapFactory.decodeStream(context.contentResolver.openInputStream(uri))
            viewModel.classifyBitmap(bitmap!!)
        }
    }

    // Camera View
    if (showCamera) {
        CameraCaptureScreen(
            onPhotoCaptured = { uri, bmp ->
                capturedImageUri = uri
                viewModel.classifyBitmap(bmp)
                showCamera = false
            },
            onCancel = { showCamera = false }
        )
    } else {
        Scaffold(
            topBar = { TopAppBar(title = { Text("PetScan") }) }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (capturedImageUri != null) {
                    Image(
                        painter = rememberAsyncImagePainter(capturedImageUri),
                        contentDescription = null,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No photo selected yet")
                    }
                }

                Spacer(Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { galleryLauncher.launch("image/*") }) {
                        Text("Choose from Gallery")
                    }
                    Button(onClick = { showCamera = true }) {
                        Text("Open Camera")
                    }
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    text = when {
                        result.contains("Dog", ignoreCase = true) -> "🐶 Dog"
                        result.contains("Cat", ignoreCase = true) -> "🐱 Cat"
                        else -> result
                    },
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }
    }
}


