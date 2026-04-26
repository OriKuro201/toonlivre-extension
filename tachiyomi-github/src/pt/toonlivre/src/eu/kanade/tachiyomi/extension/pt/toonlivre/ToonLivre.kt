package pt.toonlivre

import eu.kanade.tachiyomi.network.GET
import eu.kanade.tachiyomi.network.interceptor.rateLimit
import eu.kanade.tachiyomi.source.model.FilterList
import eu.kanade.tachiyomi.source.model.MangasPage
import eu.kanade.tachiyomi.source.model.Page
import eu.kanade.tachiyomi.source.model.SChapter
import eu.kanade.tachiyomi.source.model.SManga
import eu.kanade.tachiyomi.source.online.ParsedHttpSource
import okhttp3.Headers
import okhttp3.OkHttpClient
import okhttp3.Request
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import java.util.concurrent.TimeUnit

class ToonLivre : ParsedHttpSource() {

    override val name = "ToonLivre"

    override val baseUrl = "https://toonlivre.net"

    override val lang = "pt-BR"

    override val supportsLatest = true

    override val client: OkHttpClient = network.cloudflareClient.newBuilder()
        .rateLimit(1, 2, TimeUnit.SECONDS)
        .build()

    override fun headersBuilder(): Headers.Builder = Headers.Builder()
        .add("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
        .add("Referer", baseUrl)

    // ============================== Popular ===============================
    override fun popularMangaRequest(page: Int): Request {
        return GET("$baseUrl/mangas?page=$page", headers)
    }

    override fun popularMangaSelector(): String = "div.manga-item, div.manga, div.post-item, article.manga"

    override fun popularMangaFromElement(element: Element): SManga {
        return SManga.create().apply {
            val link = element.selectFirst("a")!!
            setUrlWithoutDomain(link.attr("href"))
            title = element.selectFirst("h3, h2, .title, .manga-title")?.text() ?: link.attr("title")
            thumbnail_url = element.selectFirst("img")?.attr("src")?.let {
                if (it.startsWith("http")) it else baseUrl + it
            }
        }
    }

    override fun popularMangaNextPageSelector(): String = "a.next, .pagination .next, a[rel='next']"

    // ============================== Latest ===============================
    override fun latestUpdatesRequest(page: Int): Request {
        return GET("$baseUrl/mangas?order=latest&page=$page", headers)
    }

    override fun latestUpdatesSelector(): String = popularMangaSelector()

    override fun latestUpdatesFromElement(element: Element): SManga = popularMangaFromElement(element)

    override fun latestUpdatesNextPageSelector(): String = popularMangaNextPageSelector()

    // ============================== Search ===============================
    override fun searchMangaRequest(page: Int, query: String, filters: FilterList): Request {
        return GET("$baseUrl/search?q=$query&page=$page", headers)
    }

    override fun searchMangaSelector(): String = popularMangaSelector()

    override fun searchMangaFromElement(element: Element): SManga = popularMangaFromElement(element)

    override fun searchMangaNextPageSelector(): String = popularMangaNextPageSelector()

    // ============================== Manga Details ===============================
    override fun mangaDetailsParse(document: Document): SManga {
        return SManga.create().apply {
            title = document.selectFirst("h1, .manga-title, .title")?.text() ?: ""
            description = document.selectFirst(".description, .manga-description, .summary, p")?.text()
            thumbnail_url = document.selectFirst(".manga-cover img, .manga-poster img, .cover img")?.attr("src")?.let {
                if (it.startsWith("http")) it else baseUrl + it
            }
            author = document.selectFirst(".author, .manga-author")?.text()
            artist = document.selectFirst(".artist, .manga-artist")?.text()
            status = when (document.selectFirst(".status, .manga-status")?.text()?.lowercase()) {
                "ongoing", "em andamento" -> SManga.ONGOING
                "completed", "completo", "finalizado" -> SManga.COMPLETED
                else -> SManga.UNKNOWN
            }
            genre = document.select(".genre, .manga-genre, .tags a").joinToString { it.text() }
        }
    }

    // ============================== Chapters ===============================
    override fun chapterListSelector(): String = ".chapter-list .chapter-item, .chapters-list .chapter, .chapter"

    override fun chapterFromElement(element: Element): SChapter {
        return SChapter.create().apply {
            val link = element.selectFirst("a")!!
            setUrlWithoutDomain(link.attr("href"))
            name = link.text().trim()
            date_upload = try {
                element.selectFirst(".date, .chapter-date, time")?.text()?.let {
                    parseChapterDate(it)
                } ?: 0L
            } catch (_: Exception) {
                0L
            }
            chapter_number = name.substringAfterLast("Capítulo ").substringAfterLast("Cap. ").substringAfterLast("#").toFloatOrNull() ?: 0f
        }
    }

    private fun parseChapterDate(date: String): Long {
        // Implementação básica - ajuste conforme o formato do site
        return 0L
    }

    // ============================== Pages ===============================
    override fun pageListParse(document: Document): List<Page> {
        return document.select(".reader-img img, .page-image img, .manga-page img, .reader-page img").mapIndexed { index, element ->
            Page(index, imageUrl = element.attr("src").let {
                if (it.startsWith("http")) it else baseUrl + it
            })
        }
    }

    override fun imageUrlParse(document: Document): String = throw UnsupportedOperationException()

    // ============================== Filters ===============================
    override fun getFilterList(): FilterList {
        return FilterList()
    }
}
