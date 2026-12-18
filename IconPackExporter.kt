package com.example.mononoir

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Build
import java.io.File
import java.io.FileOutputStream

data class InstalledApp(val label: String, val packageName: String, val icon: Drawable)

class IconPackExporter(private val context: Context) {
    @Suppress("DEPRECATION")
    fun installedApps(): List<InstalledApp> {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        return pm.queryIntentActivities(intent, 0).mapNotNull { info ->
            try {
                InstalledApp(info.loadLabel(pm).toString(), info.activityInfo.packageName, info.loadIcon(pm))
            } catch (_: Exception) { null }
        }.distinctBy { it.packageName }.sortedBy { it.label.lowercase() }
    }

    fun export(app: InstalledApp): File {
        val size = 512
        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        paint.color = Color.BLACK
        canvas.drawRoundRect(RectF(12f, 12f, 500f, 500f), 112f, 112f, paint)
        paint.color = Color.WHITE
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 10f
        canvas.drawRoundRect(RectF(18f, 18f, 494f, 494f), 106f, 106f, paint)
        paint.style = Paint.Style.FILL
        paint.textAlign = Paint.Align.CENTER
        paint.typeface = Typeface.create("sans-serif", Typeface.BOLD)
        paint.textSize = 230f
        val glyph = app.label.trim().firstOrNull()?.uppercase() ?: "•"
        canvas.drawText(glyph, 256f, 338f, paint)
        val dir = File(context.getExternalFilesDir(null), "MonoNoir/icons").apply { mkdirs() }
        val file = File(dir, app.packageName.replace('.', '_') + ".png")
        FileOutputStream(file).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        bitmap.recycle()
        return file
    }
}
