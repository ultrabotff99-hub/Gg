package com.example.mononoir

import android.app.WallpaperManager as AndroidWallpaperManager
import android.content.Context
import android.os.Build

enum class WallpaperTarget(val flag: Int) {
    HOME(AndroidWallpaperManager.FLAG_SYSTEM),
    LOCK(AndroidWallpaperManager.FLAG_LOCK),
    BOTH(AndroidWallpaperManager.FLAG_SYSTEM or AndroidWallpaperManager.FLAG_LOCK)
}

data class WallpaperItem(val id: String, val title: String, val subtitle: String, val drawable: Int)

class WallpaperRepository {
    fun items() = listOf(
        WallpaperItem("oled", "Absolute Zero", "Pure OLED black", R.drawable.wallpaper_oled),
        WallpaperItem("tear", "Paper Divide", "Ripped monochrome", R.drawable.wallpaper_tear)
    )
}

class WallpaperApplyManager(private val context: Context) {
    fun apply(drawableRes: Int, target: WallpaperTarget) {
        val manager = AndroidWallpaperManager.getInstance(context)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            manager.setResource(drawableRes, target.flag)
        } else {
            manager.setResource(drawableRes)
        }
    }
}
