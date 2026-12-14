package com.vikramaditya.portfolio.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.web.events.SyntheticMouseEvent
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import com.vikramaditya.portfolio.utils.theme.Font
import com.vikramaditya.portfolio.utils.theme.Type
import com.vikramaditya.portfolio.utils.theme.colors
import com.vikramaditya.portfolio.utils.theme.fontFace
import com.vikramaditya.portfolio.utils.theme.textStyle
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.s
import org.jetbrains.compose.web.dom.Button

/**
 * A single navigation entry: a text tab with an underline when its section is in view.
 *
 * The old version was a status dot in a 26–46px circle over a label. Six of those, plus
 * the theme toggle, did not fit on a phone, and the circles carried no information the
 * underline does not. Text-only tabs are narrower, and the tap target comes from
 * padding and a 44px minimum height rather than from a graphic.
 *
 * @param label the full label, shown from the MD breakpoint up.
 * @param shortLabel a shorter label for narrow screens; defaults to [label].
 * @param isActive whether this is the section currently in view.
 */
@Composable
fun HeaderItem(
    label: String,
    shortLabel: String = label,
    isActive: Boolean = false,
    breakpoint: Breakpoint,
    onClick: (SyntheticMouseEvent) -> Unit
) {
    val colorMode by ColorMode.currentState
    val c = colors(colorMode)

    // Comparison ladders, not exact matches: a `when` over exact breakpoints sends
    // viewports below SM into `else` and gives the smallest screens the largest sizes.
    val isLarge = breakpoint >= Breakpoint.LG
    val isMedium = breakpoint >= Breakpoint.MD

    // A real <button>, so it is focusable and activates on Enter/Space for free.
    Button(
        attrs = Modifier
            // Reset the UA button chrome before the underline is applied below.
            .styleModifier {
                property("border", "none")
                property("background", "none")
                property("font", "inherit")
            }
            .backgroundColor(Colors.Transparent)
            .minHeight(44.px)
            .padding(leftRight = if (isLarge) 20.px else if (isMedium) 14.px else 7.px)
            .cursor(Cursor.Pointer)
            .borderBottom(2.px, LineStyle.Solid, if (isActive) c.signal else Colors.Transparent)
            .transition(
                Transition.of("color", 0.25.s),
                Transition.of("border-color", 0.25.s),
            )
            .onClick { evt -> onClick(evt) }
            .toAttrs {
                attr("aria-current", if (isActive) "location" else "false")
            }
    ) {
        SpanText(
            if (isMedium) label else shortLabel,
            modifier = Modifier
                // 12px is the floor of the type scale; the old ladder bottomed out at 5px.
                .textStyle(if (isLarge) Type.Small else Type.Micro)
                .fontFace(Font.DISPLAY)
                .color(if (isActive) c.textPrimary else c.textSecondary)
        )
    }
}
