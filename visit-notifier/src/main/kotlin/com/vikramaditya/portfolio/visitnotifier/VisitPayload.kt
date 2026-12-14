package com.vikramaditya.portfolio.visitnotifier

import kotlinx.serialization.Serializable

@Serializable
data class VisitPayload(
    val path: String,
    val referrer: String? = null,
    val userAgent: String? = null,
    val language: String? = null,
    val viewportWidth: Int? = null,
    val viewportHeight: Int? = null,
    val timezone: String? = null,
    val screenWidth: Int? = null,
    val screenHeight: Int? = null,
    val colorMode: String? = null,
    val sessionId: String,
    /** Channel tag from `?src=` (e.g. github, resume). Sanitised by [VisitValidator]. */
    val src: String? = null,
    /** Per-person tag from `?ref=` (e.g. acme-hr). Sanitised by [VisitValidator]. */
    val ref: String? = null,
    /** Random id kept in the visitor's localStorage so a returning browser is recognisable. */
    val visitorId: String? = null,
    /** How many sessions this browser has opened, counting this one. */
    val visitCount: Int? = null,
)

/** A deliberate click, as opposed to a page view. */
@Serializable
data class ActionPayload(
    val action: String,
    val path: String,
    val sessionId: String,
    val src: String? = null,
    val ref: String? = null,
    val visitorId: String? = null,
)

data class AcceptedAction(
    val payload: ActionPayload,
    val requestMetadata: RequestMetadata,
    val receivedAtIso: String,
)

data class RequestMetadata(
    val ip: String,
    val userAgentHeader: String?,
    val origin: String?,
    val host: String?,
    val forwardedFor: String?,
    val realIp: String?,
)

data class AcceptedVisit(
    val payload: VisitPayload,
    val requestMetadata: RequestMetadata,
    val receivedAtIso: String,
)
