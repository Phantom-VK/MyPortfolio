package com.vikramaditya.portfolio.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.await
import org.w3c.fetch.Headers
import org.w3c.fetch.RequestInit
import kotlin.random.Random

private const val VisitFlagKey = "visit_notified_v1"
private const val VisitSessionIdKey = "visit_session_id_v1"
private const val VisitorIdKey = "visit_visitor_id_v1"
private const val VisitCountKey = "visit_count_v1"
private const val VisitCountedKey = "visit_counted_v1"
private const val SelfFlagKey = "visit_self_v1"
private const val SrcKey = "visit_src_v1"
private const val RefKey = "visit_ref_v1"

/** Same alphabet the backend accepts; anything else is dropped rather than sent. */
private val TagPattern = Regex("^[A-Za-z0-9._-]{1,64}$")

@Composable
fun VisitReporter(colorMode: ColorMode) {
    LaunchedEffect(colorMode) {
        runCatching {
            val storage = window.sessionStorage
            captureTagsAndSelfFlag()
            if (isOwnBrowser()) return@runCatching
            if (storage.getItem(VisitFlagKey) != null) {
                return@runCatching
            }

            val apiBaseUrl = resolveApiBaseUrl()
            if (apiBaseUrl == null) {
                console.warn("[VisitReporter] no API base URL resolved, aborting")
                return@runCatching
            }

            val sessionId = storage.getItem(VisitSessionIdKey) ?: generateSessionId().also {
                storage.setItem(VisitSessionIdKey, it)
            }

            val payload = js("({})")
            payload.path = window.location.pathname
            payload.referrer = document.referrer.takeIf { it.isNotBlank() }
            payload.userAgent = js("window.navigator.userAgent")
            payload.language = js("window.navigator.language")
            payload.viewportWidth = window.innerWidth
            payload.viewportHeight = window.innerHeight
            payload.timezone = resolveTimezone()
            payload.screenWidth = window.screen.width
            payload.screenHeight = window.screen.height
            payload.colorMode = colorMode.name.lowercase()
            payload.sessionId = sessionId
            payload.src = storage.getItem(SrcKey)
            payload.ref = storage.getItem(RefKey)
            payload.visitorId = visitorId()
            payload.visitCount = visitCountForThisSession()

            val jsonBody = js("JSON.stringify(payload)") as String

            val response = window.fetch(
                input = "$apiBaseUrl/api/visit",
                init = RequestInit(
                    method = "POST",
                    headers = Headers().apply { append("Content-Type", "application/json") },
                    body = jsonBody,
                )
            ).await()

            if (response.ok) {
                // Only mark as reported after a confirmed successful response
                storage.setItem(VisitFlagKey, "1")
            } else {
                val body = response.text().await()
                console.warn("[VisitReporter] non-OK response ${response.status}: $body")
            }
        }.onFailure { err ->
            console.error("[VisitReporter] uncaught error: ${err.message}")
        }
    }
}

/**
 * Fire-and-forget report of a deliberate click (resume, email, social links).
 * Never throws and never blocks the click: a failed report is only a console line.
 */
fun reportAction(action: String) {
    runCatching {
        if (isOwnBrowser()) return
        val apiBaseUrl = resolveApiBaseUrl() ?: return
        val session = window.sessionStorage

        val payload = js("({})")
        payload.action = action
        payload.path = window.location.pathname
        payload.sessionId = session.getItem(VisitSessionIdKey) ?: return
        payload.src = session.getItem(SrcKey)
        payload.ref = session.getItem(RefKey)
        payload.visitorId = visitorId()
        val jsonBody = js("JSON.stringify(payload)") as String

        val init = RequestInit(
            method = "POST",
            headers = Headers().apply { append("Content-Type", "application/json") },
            body = jsonBody,
        )
        // keepalive lets the request finish even if the click navigates away.
        init.asDynamic().keepalive = true
        window.fetch(input = "$apiBaseUrl/api/action", init = init)
    }.onFailure { err ->
        console.warn("[VisitReporter] action report failed: ${err.message}")
    }
}

/**
 * Reads `?src=`, `?ref=` and `?me=` once per page load. Tags are kept in
 * sessionStorage so they still travel with later clicks after the URL changes.
 * `?me=1` marks this browser as the owner's (localStorage, persistent); `?me=0` undoes it.
 */
private fun captureTagsAndSelfFlag() {
    val params = runCatching {
        js("new URLSearchParams(window.location.search)")
    }.getOrNull() ?: return
    // `params` is already `dynamic`, so asDynamic() would be emitted as a real JS call and throw.
    fun param(name: String): String? = (params.get(name) as? String)?.trim()

    val session = window.sessionStorage
    param("src")?.takeIf { TagPattern.matches(it) }?.let { session.setItem(SrcKey, it) }
    param("ref")?.takeIf { TagPattern.matches(it) }?.let { session.setItem(RefKey, it) }

    when (param("me")) {
        "1" -> runCatching { window.localStorage.setItem(SelfFlagKey, "1") }
        "0" -> runCatching { window.localStorage.removeItem(SelfFlagKey) }
    }
}

private fun isOwnBrowser(): Boolean =
    runCatching { window.localStorage.getItem(SelfFlagKey) != null }.getOrDefault(false)

/** Stable per-browser id. Falls back to a throwaway one when localStorage is blocked. */
private fun visitorId(): String = runCatching {
    val storage = window.localStorage
    storage.getItem(VisitorIdKey) ?: generateSessionId().also { storage.setItem(VisitorIdKey, it) }
}.getOrElse { generateSessionId() }

/** Number of sessions this browser has opened. Incremented once per session, not per page load. */
private fun visitCountForThisSession(): Int = runCatching {
    val session = window.sessionStorage
    val local = window.localStorage
    val current = local.getItem(VisitCountKey)?.toIntOrNull() ?: 0
    if (session.getItem(VisitCountedKey) == null) {
        session.setItem(VisitCountedKey, "1")
        local.setItem(VisitCountKey, (current + 1).toString())
        current + 1
    } else {
        current.coerceAtLeast(1)
    }
}.getOrDefault(1)

private fun resolveApiBaseUrl(): String? {
    val configured = document
        .querySelector("meta[name='visit-notify-api-base-url']")
        ?.getAttribute("content")
        ?.trim()
        ?.removeSuffix("/")
    if (!configured.isNullOrEmpty()) return configured

    return when (window.location.hostname) {
        "localhost", "127.0.0.1" -> "http://localhost:8787"
        else -> null
    }
}

private fun resolveTimezone(): String? {
    return runCatching {
        js("Intl.DateTimeFormat().resolvedOptions().timeZone") as String
    }.getOrNull()
}

private fun generateSessionId(): String {
    val cryptoUuid = runCatching {
        js("window.crypto && window.crypto.randomUUID ? window.crypto.randomUUID() : null") as String?
    }.getOrNull()
    if (!cryptoUuid.isNullOrBlank()) return cryptoUuid
    val randomPart = (1..4).joinToString("") { Random.nextInt(0, 65536).toString(16).padStart(4, '0') }
    return "session-$randomPart"
}
