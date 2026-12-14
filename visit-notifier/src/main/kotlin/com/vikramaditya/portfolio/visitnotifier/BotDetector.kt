package com.vikramaditya.portfolio.visitnotifier

/**
 * Cheap user-agent screen for crawlers and link-preview fetchers. Not a security
 * boundary: a bot can lie. It only keeps the obvious ones out of the inbox.
 */
object BotDetector {
    private val pattern = Regex(
        "bot|crawl|spider|slurp|preview|headless|lighthouse|facebookexternalhit|" +
            "whatsapp|telegram|discord|curl/|wget/|python-requests|httpclient|monitor|uptime",
        RegexOption.IGNORE_CASE,
    )

    fun isBot(userAgent: String?): Boolean = userAgent.isNullOrBlank() || pattern.containsMatchIn(userAgent)
}
