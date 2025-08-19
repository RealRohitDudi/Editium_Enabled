package com.videoedit.pro.presentation.main

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.videoedit.pro.domain.entities.MediaClip
import com.google.accompanist.placeholder.material.placeholder
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.exoplayer2.ui.PlayerView

@Composable
fun TimelineEditorScreen(
    viewModel: TimelineEditorViewModel = hiltViewModel()
) {
    val clips by viewModel.clips.collectAsState()
    val selectedClip by viewModel.selectedClip.collectAsState()
    val context = LocalContext.current
    var trimStart by remember { mutableStateOf(0L) }
    var trimEnd by remember { mutableStateOf(0L) }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Video Preview
        selectedClip?.let { clip ->
            val exoPlayer = remember {
                ExoPlayer.Builder(context).build().apply {
                    setMediaItem(MediaItem.fromUri(Uri.parse(clip.sourceUri)))
                    prepare()
                }
            }
            DisposableEffect(clip.sourceUri) {
                onDispose { exoPlayer.release() }
            }
            AndroidView(
                factory = { PlayerView(context).apply { player = exoPlayer } },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )
        }
        // Timeline Thumbnails
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(8.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            clips.forEach { clip ->
                val painter = rememberAsyncImagePainter(clip.metadata)
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(64.dp)
                        .background(if (clip == selectedClip) MaterialTheme.colorScheme.primary.copy(alpha = 0.2f) else Color.Transparent)
                        .clickable { viewModel.selectClip(clip) }
                ) {
                    Image(
                        painter = painter,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
        // Trimming Controls
        selectedClip?.let { clip ->
            trimStart = clip.trimStart
            trimEnd = clip.trimEnd
            Text("Trim Clip", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Start: ${trimStart / 1000}s")
                Slider(
                    value = trimStart.toFloat(),
                    onValueChange = { trimStart = it.toLong() },
                    valueRange = 0f..(clip.endTime - clip.startTime).toFloat(),
                    modifier = Modifier.weight(1f)
                )
                Text("End: ${trimEnd / 1000}s")
                Slider(
                    value = trimEnd.toFloat(),
                    onValueChange = { trimEnd = it.toLong() },
                    valueRange = 0f..(clip.endTime - clip.startTime).toFloat(),
                    modifier = Modifier.weight(1f)
                )
            }
            Button(
                onClick = { viewModel.trimSelectedClip(trimStart, trimEnd) },
                modifier = Modifier.align(Alignment.End).padding(16.dp)
            ) { Text("Apply Trim") }
        }
    }
}
