package com.example.foodorderingsystem

import android.view.View
import android.content.Context
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

// 9.76 -> "$9.76"
fun Double.asMoney(): String = String.format(Locale.US, "\$%.2f", this)

// Keeps content out from under the status bar / gesture bar (edge-to-edge screens).
// If a bottom bar is given, it gets the bottom inset so its background reaches the screen edge.
fun applySystemBarInsets(root: View, bottomBar: View? = null) {
    ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        if (bottomBar != null) {
            v.setPadding(bars.left, bars.top, bars.right, 0)
            bottomBar.setPadding(0, 0, 0, bars.bottom)
        } else {
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
        }
        insets
    }
}

/** Honest informational screens for demo-only navigation destinations. */
fun showFeatureInfo(context: Context, title: String, message: String) {
    AlertDialog.Builder(context)
        .setTitle(title)
        .setMessage(message)
        .setPositiveButton("OK", null)
        .show()
}
