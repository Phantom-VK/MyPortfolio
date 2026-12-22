package com.vikramaditya.portfolio.sections

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import com.vikramaditya.portfolio.utils.theme.Font
import com.vikramaditya.portfolio.utils.theme.Section
import com.vikramaditya.portfolio.utils.theme.Space
import com.vikramaditya.portfolio.utils.theme.ThemeColors
import com.vikramaditya.portfolio.utils.theme.Type
import com.vikramaditya.portfolio.utils.theme.colors
import com.vikramaditya.portfolio.utils.theme.fontFace
import com.vikramaditya.portfolio.utils.theme.textStyle
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px

private data class Experience(
    val role: String,
    val company: String,
    val period: String,
    val location: String,
    val highlights: List<String>,
)

private val experiences = listOf(
    Experience(
        role = "Associate Agentic AI Automation Engineer",
        company = "Emplay Inc.",
        period = "Jun 2026 - Present · Remote",
        location = "Dublin, California, USA",
        highlights = listOf(
            "Worked on RAG and agentic AI fundamentals, then built AI agents and workflows into Emplay's internal software.",
            "Built a monthly demand-forecasting system for a Fortune 500 telecom company - a per-series model horse-race (ARIMA, SARIMA) forecasting outbound minutes 12 months out to size send-or-pay commitments.",
            "Took ownership of the ML forecasting codebase handed off from a senior engineer - built the UI prototype end-to-end, authored HLD/LLD/database schema docs, and worked directly with the client on requirements.",
        ),
    ),
    Experience(
        role = "Associate Software Engineer - DevOps Intern",
        company = "Better Software",
        period = "Oct 2025 - Feb 2026",
        location = "Rajasthan, India",
        highlights = listOf(
            "Developed and maintained multi-cloud deployment workflows across AWS and DigitalOcean using GitHub Actions for reliable, environment-specific releases.",
            "Independently diagnosed and fixed an iOS/Android CI/CD pipeline (GitHub Actions + Fastlane) broken for months, restoring automated store releases and cutting 30 minutes of manual build time per feature.",
            "Owned end-to-end CI/CD for a React Native project and resolved emergency production issues spanning MongoDB and Kubernetes.",
        ),
    ),
)

/**
 * Timeline rail rather than stacked cards. The continuous hairline carries the
 * sense of a sequence, which two separate boxes did not, and it gives this
 * section a shape no other section on the page uses.
 */
@Composable
fun ExperienceSection() {
    val c = colors(ColorMode.current)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(leftRight = Space.lg, topBottom = Section.gapSm),
        horizontalAlignment = Alignment.Start
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                // The rail itself. Entries hang off it and the node dots sit on it.
                .borderLeft(1.px, LineStyle.Solid, c.border)
        ) {
            experiences.forEachIndexed { index, experience ->
                ExperienceEntry(
                    experience = experience,
                    colors = c,
                    isLast = index == experiences.lastIndex,
                )
            }
        }
    }
}

@Composable
private fun ExperienceEntry(
    experience: Experience,
    colors: ThemeColors,
    isLast: Boolean,
) {
    // A Row, not a Box with an absolutely positioned child: Kobweb's Box lays
    // its children out side by side rather than stacking them, so `position:
    // absolute` on the node never actually took it out of that flow — it just
    // rendered as a normal flex item glued to the heading that followed it.
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .margin(bottom = if (isLast) 0.px else Section.gapSm),
        verticalAlignment = Alignment.Top
    ) {
        // Marker: a fixed-size dot with its own right margin providing the gap
        // to the heading, the same shape as the highlight bullets below. No
        // nested box, no negative offset — both fought the row's own sizing
        // instead of just sitting where they were put.
        Box(
            modifier = Modifier
                .flexShrink(0)
                .margin(top = Space.sm, right = Space.lg)
                .size(9.px)
                .borderRadius(50.percent)
                .backgroundColor(colors.accent)
        )

        Column(modifier = Modifier.fillMaxWidth()) {
            SpanText(
                text = experience.role,
                modifier = Modifier
                    .textStyle(Type.Title)
                    .fontFace(Font.DISPLAY)
                    .color(colors.textPrimary)
            )

            SpanText(
                text = experience.company,
                modifier = Modifier
                    .margin(top = Space.xs)
                    .textStyle(Type.Body)
                    .fontFace(Font.BODY)
                    .color(colors.accent)
            )

            // Meta row: mono, small, quiet. Wraps rather than overlapping on narrow screens.
            Row(
                modifier = Modifier
                    .margin(top = Space.sm)
                    .fillMaxWidth()
                    .styleModifier {
                        property("flex-wrap", "wrap")
                        property("gap", "4px 16px")
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Marks the role I'm in right now, so "what and where currently"
                // reads at a glance instead of being inferred from a date range.
                if (experience.period.contains("Present")) {
                    SpanText(
                        text = "CURRENT",
                        modifier = Modifier
                            .textStyle(Type.Micro)
                            .fontFace(Font.DISPLAY)
                            .color(colors.accent)
                            .border(1.px, LineStyle.Solid, colors.accent)
                            .borderRadius(4.px)
                            .padding(topBottom = 1.px, leftRight = 6.px)
                    )
                }
                SpanText(
                    text = experience.period,
                    modifier = Modifier
                        .textStyle(Type.Micro)
                        .fontFace(Font.BODY)
                        .color(colors.textSecondary)
                )
                SpanText(
                    text = experience.location,
                    modifier = Modifier
                        .textStyle(Type.Micro)
                        .fontFace(Font.BODY)
                        .color(colors.textSecondary)
                )
            }

            Column(modifier = Modifier.margin(top = Space.lg).fillMaxWidth()) {
                experience.highlights.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .margin(bottom = Space.sm),
                        verticalAlignment = Alignment.Top
                    ) {
                        // A short accent rule reads as a list marker without
                        // needing a bullet glyph in the text stream.
                        Box(
                            modifier = Modifier
                                .margin(top = 10.px, right = Space.md)
                                .width(10.px)
                                .height(1.px)
                                .flexShrink(0)
                                .backgroundColor(colors.borderStrong)
                        )
                        SpanText(
                            text = item,
                            modifier = Modifier
                                .textStyle(Type.Small)
                                .fontFace(Font.BODY)
                                .color(colors.textSecondary)
                        )
                    }
                }
            }
        }
    }
}
