package ru.fdev.kinopoiskfilms.utils

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri
import ru.fdev.kinopoiskfilms.R

object IntentActionUtils {
    fun openUrl(context: Context, url: String) {
        val webIntent = Intent.createChooser(
            Intent(Intent.ACTION_VIEW).apply {
                data = url.toUri()
            },
            context.getString(R.string.open_with)
        ).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS
        }

        if (webIntent.resolveActivity(context.applicationContext.packageManager) != null) {
            context.startActivity(webIntent)
        } else {
            Toast.makeText(
                context,
                context.getString(R.string.no_browser_apps),
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}