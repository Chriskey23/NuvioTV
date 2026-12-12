package com.nuvio.tv.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PluginResultMetadataTest {
    @Test
    fun `description shows only metadata supplied by scraper`() {
        val result = LocalScraperResult(
            title = "Episode",
            name = "AnimeToast",
            url = "https://cdn.example/video.m3u8",
            quality = "1080p • HLS",
            language = "Deutsch",
            format = "m3u8",
            resolution = "1080p",
            duration = "24 min"
        )

        assertEquals("1080p • HLS • 24 min • Deutsch", result.toDisplayDescription())
    }

    @Test
    fun `hoster urls do not get mislabeled as website format`() {
        val result = LocalScraperResult(
            title = "Episode",
            url = "https://voe.sx/e/example",
            format = "url"
        )

        assertNull(result.toDisplayDescription())
    }
}
