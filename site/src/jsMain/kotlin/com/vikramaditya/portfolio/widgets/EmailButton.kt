package com.vikramaditya.portfolio.widgets

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.thenIf
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.colors.ColorMode
import com.vikramaditya.portfolio.styles.IconButtonStyle
import com.vikramaditya.portfolio.utils.Res
import com.vikramaditya.portfolio.utils.reportAction
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.attributes.*
import org.jetbrains.compose.web.dom.A

/**
 * Header shortcut to email. Same footprint as [ThemeSwitchButton] so the two sit
 * together in the nav row. A real `mailto:` anchor rather than a click handler:
 * it works with middle-click, long-press and screen readers, and on phones it
 * hands off to the mail app without opening a blank tab.
 *
 * Only two mail icons exist (white, neon green). Dark mode takes the green one;
 * light mode takes the white one knocked to black, as [ContactIconStyle] does.
 */
@Composable
fun EmailButton(colorMode: ColorMode) {
    A(
        href = Res.String.MY_EMAIL,
        attrs = IconButtonStyle.toModifier()
            .then(ThemeSwitchStyle.toModifier())
            .display(DisplayStyle.Flex)
            .ariaLabel("Send me an email")
            .toAttrs {
                attr("title", "Email me")
                onClick { reportAction("email_click") }
            }
    ) {
        Image(
            modifier = ThemeSwitchIconStyle.toModifier()
                .thenIf(!colorMode.isDark) {
                    Modifier.styleModifier { property("filter", "brightness(0)") }
                },
            src = if (colorMode.isDark) Res.Icon.EMAIL_DARK else Res.Icon.EMAIL_LIGHT,
            alt = ""
        )
    }
}
