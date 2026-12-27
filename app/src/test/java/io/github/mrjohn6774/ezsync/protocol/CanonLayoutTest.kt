package io.github.mrjohn6774.ezsync.protocol

import io.github.mrjohn6774.ezsync.core.model.FileKind
import io.github.mrjohn6774.ezsync.core.protocol.ezshare.EzSharePhotoParser
import okhttp3.HttpUrl.Companion.toHttpUrl
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.ZoneOffset

/**
 * SYNTHETIC page, not a hardware capture. It follows the Canon-style URLs shown in SPEC.md §5.3
 * and in Nelson Minar's ez Share notes (`fdir=100CANON`, `download?fname=..&fdir=..&ftype=0&time=..`).
 * It only checks that Canon folder and file naming (IMG_xxxx.JPG next to IMG_xxxx.CR2, plus the
 * EOSMISC folder) is handled; it says nothing about what a real EOS 550D + ez Share card returns.
 */
class CanonLayoutTest {
    private val pageUrl = "http://192.168.4.1/photo?vtype=0&fdir=100CANON&ftype=0&devw=320&devh=356&folderFlag=0".toHttpUrl()

    private val html = """<html><body>
        <input type="hidden" name="fdir" value="100CANON">
        <a href="photo?vtype=0&fdir=EOSMISC&ftype=0&devw=320&devh=356&folderFlag=0">EOSMISC</a>
        <img src="thumbnail?fname=IMG_0001.JPG&fdir=100CANON&ftype=0&time=1391742389">
        <a href="download?fname=IMG_0001.JPG&fdir=100CANON&ftype=0&time=1391742389">Download</a>
        <a href="download?fname=IMG_0001.CR2&fdir=100CANON&ftype=0&time=1391742389">Download</a>
        </body></html>"""

    @Test fun `canon folders and JPEG plus CR2 files are discovered`() {
        val page = EzSharePhotoParser.parse(html, pageUrl, ZoneOffset.UTC)
        assertEquals("100CANON", page.currentFolder)
        assertEquals(listOf("100CANON", "EOSMISC"), page.folders)
        assertEquals(2, page.files.size)
        val jpg = page.files.first { it.name == "IMG_0001.JPG" }
        val raw = page.files.first { it.name == "IMG_0001.CR2" }
        assertEquals("DCIM/100CANON/IMG_0001.JPG", jpg.path)
        assertEquals(FileKind.JPEG, jpg.kind)
        assertEquals(FileKind.RAW, raw.kind)
        assertTrue(jpg.url.startsWith("http://192.168.4.1/download?fname=IMG_0001.JPG&fdir=100CANON"))
    }
}
