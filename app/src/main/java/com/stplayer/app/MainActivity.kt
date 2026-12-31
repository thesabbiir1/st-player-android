package com.stplayer.app

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import org.videolan.libvlc.LibVLC
import org.videolan.libvlc.Media
import org.videolan.libvlc.MediaPlayer
import org.videolan.libvlc.util.VLCVideoLayout

private val Background = Color(0xFF090B0F)
private val Panel = Color(0xFF151922)
private val Gold = Color(0xFFD7B46A)
private val Muted = Color(0xFF9299A7)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme(
                background = Background,
                surface = Panel,
                primary = Gold,
                onPrimary = Color(0xFF111318),
                onBackground = Color(0xFFF4F1E9),
                onSurface = Color(0xFFF4F1E9)
            )) {
                STPlayerApp()
            }
        }
    }
}

@Composable
private fun STPlayerApp() {
    val context = LocalContext.current
    var selectedVideo by remember { mutableStateOf<Uri?>(null) }
    var videoName by remember { mutableStateOf("No video selected") }
    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedVideo = uri
            videoName = uri.lastPathSegment?.substringAfterLast('/') ?: "Selected video"
        }
    }

    BackHandler(enabled = selectedVideo != null) {
        selectedVideo = null
        videoName = "No video selected"
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Background) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(42.dp).background(Gold, RoundedCornerShape(13.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.Black)
                }
                Column(modifier = Modifier.padding(start = 12.dp)) {
                    Text("ST PLAYER", fontSize = 19.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    Text("YOUR CINEMA. YOUR CONTROL.", fontSize = 9.sp, color = Muted, letterSpacing = 1.4.sp)
                }
            }

            if (selectedVideo != null) {
                Text("NOW PLAYING", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                VLCPlayer(uri = selectedVideo!!, modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f))
                Text(videoName, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Button(
                    onClick = { selectedVideo = null; videoName = "No video selected" },
                    colors = ButtonDefaults.buttonColors(containerColor = Panel)
                ) { Text("Back to library", color = Color.White) }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("EVERY FRAME,\nMORE IMMERSIVE.", fontSize = 31.sp, lineHeight = 36.sp, fontWeight = FontWeight.Bold)
                    Text("A clean, powerful home for your media.", color = Muted, fontSize = 14.sp)
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Icon(Icons.Default.Movie, contentDescription = null, tint = Gold, modifier = Modifier.size(30.dp))
                        Text("Ready for your next film?", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Text("Choose a video stored on your device. ST Player will open it with the LibVLC engine.", color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
                        Button(
                            onClick = { picker.launch(arrayOf("video/*")) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Gold),
                            shape = RoundedCornerShape(13.dp)
                        ) {
                            Icon(Icons.Default.FolderOpen, contentDescription = null)
                            Text("  Browse videos", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    FeatureCard("LOCAL MEDIA", "Your files", Modifier.weight(1f))
                    FeatureCard("PLAYBACK", "LibVLC engine", Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.weight(1f))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.VideoLibrary, contentDescription = null, tint = Gold, modifier = Modifier.size(17.dp))
                    Text("  ST PLAYER  •  VERSION 0.1.0", color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(title, color = Gold, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text(subtitle, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun VLCPlayer(uri: Uri, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val libVLC = remember { LibVLC(context, arrayListOf("--no-drop-late-frames", "--no-skip-frames")) }
    val mediaPlayer = remember { MediaPlayer(libVLC) }

    DisposableEffect(mediaPlayer) {
        onDispose {
            mediaPlayer.stop()
            mediaPlayer.detachViews()
            mediaPlayer.release()
            libVLC.release()
        }
    }

    AndroidView(
        modifier = modifier.background(Color.Black, RoundedCornerShape(14.dp)),
        factory = { viewContext ->
            VLCVideoLayout(viewContext).also { layout ->
                mediaPlayer.attachViews(layout, null, false, false)
                val media = Media(libVLC, uri)
                mediaPlayer.media = media
                media.release()
                mediaPlayer.play()
            }
        },
        update = { }
    )
}
