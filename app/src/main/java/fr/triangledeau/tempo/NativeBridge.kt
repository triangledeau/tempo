package fr.triangledeau.tempo

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.webkit.JavascriptInterface
import org.json.JSONArray
import java.io.File

/** Fonctions natives appelées par la page (window.TempoNative). */
class NativeBridge(private val activity: MainActivity) {

    private val vibrator: Vibrator? by lazy {
        if (Build.VERSION.SDK_INT >= 31) {
            (activity.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            activity.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
    }

    /** Même format que navigator.vibrate : une durée, ou une liste vibration/pause/vibration… */
    @JavascriptInterface
    fun vibrate(json: String) {
        val v = vibrator ?: return
        if (!v.hasVibrator()) return
        val pattern: LongArray = try {
            val t = json.trim()
            if (t.startsWith("[")) {
                val a = JSONArray(t)
                LongArray(a.length()) { a.optLong(it) }
            } else {
                longArrayOf(t.toDouble().toLong())
            }
        } catch (e: Exception) {
            return
        }
        if (pattern.isEmpty() || pattern.all { it <= 0L }) {
            v.cancel(); return
        }
        if (pattern.size == 1) {
            v.vibrate(VibrationEffect.createOneShot(pattern[0], VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            // navigator.vibrate commence par une vibration, Android par une pause.
            v.vibrate(VibrationEffect.createWaveform(longArrayOf(0L) + pattern, -1))
        }
    }

    @JavascriptInterface
    fun keepAwake(on: Boolean) = activity.keepAwake(on)

    /** Copie de sauvegarde de chaque partie terminée : files/parties/<id>.json (pour les futures statistiques). */
    @JavascriptInterface
    fun saveGame(id: String, json: String) {
        val safe = id.replace(Regex("[^A-Za-z0-9_-]"), "")
        if (safe.isEmpty()) return
        try {
            val dir = File(activity.filesDir, "parties").apply { mkdirs() }
            File(dir, "$safe.json").writeText(json)
        } catch (e: Exception) {
        }
    }
}
