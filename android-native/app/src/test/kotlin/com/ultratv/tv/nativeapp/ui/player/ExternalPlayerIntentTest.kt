package com.ultratv.tv.nativeapp.ui.player

import android.content.Intent
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = android.app.Application::class)
class ExternalPlayerIntentTest {
    @Test fun titre_et_entetes_dans_les_deux_conventions() {
        val i = ExternalPlayerIntent.build(
            "http://h.example/live/1.ts", "Chaîne", linkedMapOf("User-Agent" to "UA/1", "Referer" to "http://r.example/"),
        )
        assertEquals(Intent.ACTION_VIEW, i.action)
        assertEquals("video/*", i.type)
        assertEquals("http://h.example/live/1.ts", i.dataString)
        assertEquals("Chaîne", i.getStringExtra("title"))
        assertEquals("Chaîne", i.getStringExtra(Intent.EXTRA_TITLE))
        val bundle = i.getBundleExtra("http-headers")!!
        assertEquals("UA/1", bundle.getString("User-Agent"))
        assertEquals("http://r.example/", bundle.getString("Referer"))
        assertArrayEquals(arrayOf("User-Agent", "UA/1", "Referer", "http://r.example/"), i.getStringArrayExtra("headers"))
    }

    @Test fun sans_entetes_ni_titre_pas_d_extras() {
        val i = ExternalPlayerIntent.build("http://h.example/a.m3u8", null, emptyMap())
        assertFalse(i.hasExtra("title"))
        assertFalse(i.hasExtra("http-headers"))
        assertFalse(i.hasExtra("headers"))
    }
}
