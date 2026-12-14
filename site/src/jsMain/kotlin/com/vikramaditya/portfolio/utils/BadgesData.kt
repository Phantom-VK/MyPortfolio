package com.vikramaditya.portfolio.utils

/**
 * A single lightweight credential tile: no carousel caption, no issuer-year
 * line split — just enough to label the image. See [Recognition] for the
 * richer card model used by Achievements/Certifications.
 *
 * A tile's image may be a single badge or a collage of several from the same
 * issuer; [label] then names what the collage contains.
 */
data class Badge(
    val id: String,
    val label: String,
    val issuer: String,
    val imageUrl: String,
    val intrinsicWidth: Int? = null,
    val intrinsicHeight: Int? = null,
)

/**
 * Lighter-weight credentials: job simulations, skill-test badges, workshop and
 * short-course completions, coding-streak badges. Shown in their own compact
 * grid below [CertificationsData], deliberately not mixed into that carousel —
 * these carry less weight than an exam-based certification and shouldn't
 * compete with it for the same attention.
 *
 * Same-issuer badges are merged into one collage image per group, so 19 small
 * badges read as 7 tiles instead of a wall. Collages are built from the originals
 * in `~/Documents/vikram/certificates/`; they are proof thumbnails, not meant to
 * be read certificate-by-certificate.
 */
object BadgesData {
    val items: List<Badge> = listOf(
        Badge(
            id = "hack2skill-solution-challenge",
            label = "GDG on Campus Solution Challenge",
            issuer = "Hack2skill",
            imageUrl = "images/badges/hack2skill-solution-challenge.webp",
            intrinsicWidth = 700,
            intrinsicHeight = 525,
        ),
        Badge(
            id = "langgraph-dspy",
            label = "LangGraph & DSPy: Build Controllable AI Agents with Tools",
            issuer = "Udemy",
            imageUrl = "images/badges/langgraph-dspy.webp",
            intrinsicWidth = 700,
            intrinsicHeight = 505,
        ),
        Badge(
            id = "group-forage",
            label = "AWS Solutions Architecture, JPMorgan Software Engineering, Tata GenAI Analytics",
            issuer = "Forage job simulations",
            imageUrl = "images/badges/group-forage.webp",
            intrinsicWidth = 900,
            intrinsicHeight = 726,
        ),
        Badge(
            id = "group-scaler",
            label = "DSA with Java, Java Fundamentals, Keras & TensorFlow",
            issuer = "Scaler Topics",
            imageUrl = "images/badges/group-scaler.webp",
            intrinsicWidth = 900,
            intrinsicHeight = 598,
        ),
        Badge(
            id = "group-hackerrank",
            label = "Java, Python and Problem Solving (Basic), Python 5-star",
            issuer = "HackerRank",
            imageUrl = "images/badges/group-hackerrank.webp",
            intrinsicWidth = 900,
            intrinsicHeight = 714,
        ),
        Badge(
            id = "group-leetcode",
            label = "50 & 100-day streak badges, 2024 and 2025 · 415+ problems solved",
            issuer = "LeetCode",
            imageUrl = "images/badges/group-leetcode.webp",
            intrinsicWidth = 900,
            intrinsicHeight = 320,
        ),
        Badge(
            id = "group-courses",
            label = "Python Bootcamp (Udemy), Stock Market using AI (SpringPad), GenAI Literacy (Simplilearn)",
            issuer = "Courses & workshops",
            imageUrl = "images/badges/group-courses.webp",
            intrinsicWidth = 900,
            intrinsicHeight = 622,
        ),
    )
}
