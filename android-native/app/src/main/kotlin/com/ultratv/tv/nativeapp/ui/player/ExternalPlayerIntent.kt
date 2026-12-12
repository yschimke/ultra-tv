package com.ultratv.tv.nativeapp.ui.player

import android.content.Intent
import android.net.Uri
import android.os.Bundle

/**
 * Intent « Ouvrir avec » vers un lecteur externe : titre et en-têtes du flux (user-agent, referrer) suivent l'URL,
 * sinon un fournisseur qui les exige refuse le lecteur externe. Deux conventions, car aucune n'est standard :
 * `http-headers` (Bundle, VLC) et `headers` (tableau clé, valeur, clé, valeur…, MX Player, Just Player).
 */
object ExternalPlayerIntent {
    fun build(url: String, title: String?, headers: Map<String, String>): Intent =
        Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(Uri.parse(url), "video/*")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
            if (!title.isNullOrBlank()) {
                putExtra("title", title)
                putExtra(Intent.EXTRA_TITLE, title)
            }
            if (headers.isNotEmpty()) {
                putExtra("http-headers", Bundle().apply { headers.forEach { (k, v) -> putString(k, v) } })
                putExtra("headers", headers.flatMap { (k, v) -> listOf(k, v) }.toTypedArray())
            }
        }
}
