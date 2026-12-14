package com.vikramaditya.portfolio.visitnotifier

/**
 * Which clicks the site may report, and which of them deserve an email.
 *
 * Resend's free tier is about 100 emails a day, so only the actions that mean
 * "someone is reaching out or taking my resume" send one. The rest are logged
 * (visible in the Render log) and cost nothing.
 */
object ActionPolicy {
    val alerting: Set<String> = setOf("resume_open", "email_click")
    val known: Set<String> = alerting + setOf("github_click", "linkedin_click", "instagram_click")
}
