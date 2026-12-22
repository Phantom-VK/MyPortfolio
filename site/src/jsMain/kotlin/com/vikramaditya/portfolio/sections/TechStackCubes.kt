package com.vikramaditya.portfolio.sections

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.css.Height
import com.varabyte.kobweb.compose.css.JustifyItems
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.height
import com.varabyte.kobweb.compose.ui.modifiers.justifyItems
import com.varabyte.kobweb.compose.ui.modifiers.padding
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.vikramaditya.portfolio.utils.Res
import com.vikramaditya.portfolio.widgets.Cube3D
import org.jetbrains.compose.web.css.cssRem

@Composable
fun TechStackCubes(){

    SimpleGrid(
        modifier = Modifier
            .fillMaxWidth()
            .height(Height.FitContent)
            .justifyItems(JustifyItems.Center)
            .padding(topBottom = 2.cssRem)
            // Row gap matters most in the single-column mobile layout, where the
            // three cubes would otherwise stack with only their own internal
            // padding between them.
            .styleModifier {
                property("row-gap", "56px")
                property("column-gap", "24px")
            },
        numColumns = numColumns(base = 1, sm = 1, lg = 3)

    ) {
        // Every face is a skill listed in the resume's Technical Skills section (tools
        // like IDEs are left out on purpose). Three cubes of six, grouped by theme.
        Cube3D(
            icons = listOf(
                Res.Logo.PYTHON_LOGO to "Python",
                Res.Logo.LANGGRAPH_LOGO to "LangGraph",
                Res.Logo.TENSORFLOW_LOGO to "TensorFlow",
                Res.Logo.KERAS_LOGO to "Keras",
                Res.Logo.SCIKIT_LEARN_LOGO to "scikit-learn",
                Res.Logo.JUPYTER_LOGO to "Jupyter",
            )
        )

        Cube3D(
            icons = listOf(
                Res.Logo.JAVA_LOGO to "Java",
                Res.Logo.KOTLIN_LOGO to "Kotlin",
                Res.Logo.FASTAPI_LOGO to "FastAPI",
                Res.Logo.DJANGO_LOGO to "Django",
                Res.Logo.SPRING_BOOT_LOGO to "Spring Boot",
                Res.Logo.POSTGRESQL_LOGO to "PostgreSQL",
            )
        )

        Cube3D(
            icons = listOf(
                Res.Logo.AWS_LOGO to "AWS",
                Res.Logo.DOCKER_LOGO to "Docker",
                Res.Logo.GITHUB_ACTIONS_LOGO to "GitHub Actions",
                Res.Logo.LINUX_LOGO to "Linux",
                Res.Logo.GIT_LOGO to "Git",
                Res.Logo.POSTMAN_LOGO to "Postman",
            )
        )
    }

}
