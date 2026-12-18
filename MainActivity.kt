package com.example.mononoir

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MonoNoirTheme { MonoNoirApp() } }
    }
}

private enum class Screen { GALLERY, PREVIEW, ICONS }

@Composable
fun MonoNoirApp() {
    var screen by remember { mutableStateOf(Screen.GALLERY) }
    var selected by remember { mutableStateOf(WallpaperRepository().items().first()) }
    var target by remember { mutableStateOf(WallpaperTarget.BOTH) }
    val context = LocalContext.current
    val applyManager = remember { WallpaperApplyManager(context) }
    Scaffold(containerColor = Color.Black, bottomBar = {
        NavigationBar(containerColor = Color(0xFF090909), contentColor = Color.White) {
            NavigationBarItem(selected = screen == Screen.GALLERY, onClick = { screen = Screen.GALLERY }, icon = { Text("◧") }, label = { Text("Wallpapers") })
            NavigationBarItem(selected = screen == Screen.PREVIEW, onClick = { screen = Screen.PREVIEW }, icon = { Text("▣") }, label = { Text("Preview") })
            NavigationBarItem(selected = screen == Screen.ICONS, onClick = { screen = Screen.ICONS }, icon = { Text("✦") }, label = { Text("Icons") })
        }
    }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).background(Color.Black).padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(20.dp))
            Text("MONO / NOIR", fontSize = 12.sp, letterSpacing = 4.sp, color = Color.LightGray)
            Text(when(screen) { Screen.GALLERY -> "The monochrome suite"; Screen.PREVIEW -> "Theme preview"; Screen.ICONS -> "Icon studio" },
                fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.padding(top = 8.dp, bottom = 18.dp))
            when (screen) {
                Screen.GALLERY -> GalleryScreen(selected.id) { selected = it }
                Screen.PREVIEW -> PreviewScreen(selected)
                Screen.ICONS -> IconScreen()
            }
            if (screen != Screen.ICONS) {
                Text("APPLY TO", color = Color.Gray, fontSize = 11.sp, letterSpacing = 2.sp, modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    WallpaperTarget.values().forEach { option ->
                        FilterChip(selected = target == option, onClick = { target = option }, label = { Text(option.name) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color.White, selectedLabelColor = Color.Black))
                    }
                }
                Button(onClick = {
                    try {
                        applyManager.apply(selected.drawable, target)
                        Toast.makeText(context, "Wallpaper applied", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        Toast.makeText(context, "Could not apply wallpaper: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }, modifier = Modifier.fillMaxWidth().padding(top = 12.dp).height(54.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black),
                    shape = RoundedCornerShape(16.dp)) { Text("APPLY WALLPAPER", fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
                Text("Android may show a system confirmation. No special wallpaper permission is required.",
                    color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp, bottom = 12.dp))
            }
        }
    }
}

@Composable
private fun GalleryScreen(selectedId: String, onSelect: (WallpaperItem) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        WallpaperRepository().items().forEach { item ->
            val selected = item.id == selectedId
            Row(Modifier.fillMaxWidth().border(if (selected) 1.dp else 1.dp, if (selected) Color.White else Color.DarkGray, RoundedCornerShape(18.dp))
                .clickable { onSelect(item) }.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                WallpaperSwatch(item, Modifier.width(105.dp).height(145.dp))
                Column(Modifier.padding(start = 14.dp).weight(1f)) {
                    Text(item.title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                    Text(item.subtitle, color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
                    if (selected) Text("SELECTED", color = Color.White, fontSize = 10.sp, letterSpacing = 2.sp, modifier = Modifier.padding(top = 12.dp))
                }
                Text(if (selected) "✓" else "＋", color = Color.White, fontSize = 22.sp)
            }
        }
    }
}

@Composable
private fun WallpaperSwatch(item: WallpaperItem, modifier: Modifier = Modifier) {
    Box(modifier.background(Color.Black, RoundedCornerShape(12.dp)).border(1.dp, Color.DarkGray, RoundedCornerShape(12.dp))) {
        if (item.id == "tear") {
            Box(Modifier.fillMaxSize().background(Color(0xFFF2F2F2), RoundedCornerShape(12.dp)))
            Box(Modifier.fillMaxWidth().fillMaxHeight(.63f).background(Color.Black, RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)))
            Text("24", Modifier.align(Alignment.Center), color = Color.Black, fontSize = 35.sp, fontWeight = FontWeight.Light)
        } else {
            Text("OLED", Modifier.align(Alignment.Center), color = Color.White, fontSize = 14.sp, letterSpacing = 3.sp)
        }
    }
}

@Composable
private fun PreviewScreen(item: WallpaperItem) {
    Box(Modifier.fillMaxWidth().height(390.dp).background(Color(0xFF090909), RoundedCornerShape(26.dp)).border(1.dp, Color.DarkGray, RoundedCornerShape(26.dp)).padding(18.dp)) {
        Column(Modifier.fillMaxSize()) {
            Text("17:23", Modifier.align(Alignment.CenterHorizontally), color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Medium)
            Text("WED, SEP 24", Modifier.align(Alignment.CenterHorizontally), color = Color.LightGray, fontSize = 11.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(38.dp))
            Text("It's Wednesday.", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("SEPTEMBER", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 5.dp))
            Text("• TEMPERATURE  ·  23°C\n• BATTERY  ·  85%", color = Color.LightGray, fontSize = 10.sp, lineHeight = 19.sp, modifier = Modifier.padding(top = 16.dp))
            Box(Modifier.padding(top = 12.dp).width(70.dp).height(4.dp).background(Color.White, RoundedCornerShape(4.dp)))
            Text("24", color = Color.White, fontSize = 76.sp, fontWeight = FontWeight.Light)
            Spacer(Modifier.weight(1f))
            Text("◉      ◌      ✦      ◈", color = if (item.id == "tear") Color.White else Color.LightGray, fontSize = 27.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        }
    }
    Text("Preview indicators are illustrative. Android does not let ordinary apps install arbitrary lock-screen widgets.",
        color = Color.Gray, fontSize = 11.sp, modifier = Modifier.padding(top = 12.dp))
}

@Composable
private fun IconScreen() {
    val context = LocalContext.current
    val exporter = remember { IconPackExporter(context) }
    var apps by remember { mutableStateOf(emptyList<InstalledApp>()) }
    var loaded by remember { mutableStateOf(false) }
    Column {
        Text("Generate crisp black rounded-square icons with white glyphs. Exported PNGs can be assigned in a supported launcher.",
            color = Color.LightGray, fontSize = 12.sp, lineHeight = 18.sp)
        Button(onClick = { apps = exporter.installedApps(); loaded = true },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black),
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)) { Text("SCAN INSTALLED APPS") }
        if (!loaded) Text("Tap scan to list launchable apps.", color = Color.Gray, fontSize = 12.sp)
        else LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(apps) { app ->
                Row(Modifier.fillMaxWidth().background(Color(0xFF111111), RoundedCornerShape(12.dp)).padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(app.label, color = Color.White, modifier = Modifier.weight(1f), maxLines = 1)
                    Text("EXPORT PNG", color = Color.White, fontSize = 10.sp, modifier = Modifier.clickable {
                        val file = exporter.export(app)
                        Toast.makeText(context, "Saved: ${file.name}", Toast.LENGTH_SHORT).show()
                    }.padding(8.dp))
                }
            }
        }
    }
}
