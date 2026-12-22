package com.vikramaditya.portfolio.utils



object Res {


    object Icon {
        const val EMAIL_LIGHT = "images/icons/mail.svg"
        const val EMAIL_DARK = "images/icons/mail_dark.svg"
        const val GITHUB = "images/icons/github.svg"
        const val GITHUB_LIGHT = "images/icons/github_light.svg"
        const val INSTAGRAM = "images/icons/instagram.svg"
        const val INSTAGRAM_LIGHT = "images/icons/instagram_light.svg"
        const val LINKEDIN = "images/icons/linkedin.svg"
        const val LINKEDIN_LIGHT = "images/icons/linkedin_light.svg"
        const val SUN = "images/icons/sun.svg"
        const val MOON = "images/icons/moon.svg"
        const val DEV = "images/icons/dev.svg"
        const val HEXAWEB = "images/icons/hexaweb.svg"
        const val CUBOID = "images/icons/cuboid.svg"

    }

    object Image {
        const val PROFILE_PHOTO_GREEN = "mypfpgreen.webp"
        const val PROFILE_PHOTO_REGULAR = "mypfpregular.webp"


    }
    object Logo{
        const val GITHUB_LOGO = "images/tools/GitHub.svg"
        const val GIT_LOGO = "images/tools/Git.svg"
        const val JAVA_LOGO = "images/skills/Java.svg"
        const val KOTLIN_LOGO = "images/skills/Kotlin.svg"
        const val PYTHON_LOGO = "images/skills/python.svg"
        const val MYSQL_LOGO = "images/skills/mysql.svg"
        const val CPP_LOGO = "images/skills/Cpp.svg"
        const val C_LOGO = "images/skills/C.svg"
        const val DJANGO_LOGO = "images/skills/Django.svg"
        const val KOBWEB_LOGO = "images/tools/kobweb.png"
        const val PYTORCH_LOGO = "images/tools/PyTorch.svg"
        const val LANGGRAPH_LOGO = "images/tools/langgraph-color.svg"
        const val POSTGRESQL_LOGO = "images/tools/postgre.png"
        const val REACT_LOGO = "images/skills/React.svg"
        const val TYPESCRIPT_LOGO = "images/skills/TypeScript.svg"
        const val FASTAPI_LOGO = "images/tools/FastAPI.svg"
        const val VITE_LOGO = "images/tools/Vite.svg"
        const val DEEPSEEK_LOGO = "images/tools/DeepSeek.svg"

        // devicon (MIT). AWS wordmark text and Linux are recoloured white: the cube faces
        // are dark, same as the white GitHub logo above.
        const val TENSORFLOW_LOGO = "images/tools/TensorFlow.svg"
        const val KERAS_LOGO = "images/tools/Keras.svg"
        const val SCIKIT_LEARN_LOGO = "images/tools/ScikitLearn.svg"
        const val SPRING_BOOT_LOGO = "images/tools/SpringBoot.svg"
        const val AWS_LOGO = "images/tools/AWS.svg"
        const val DOCKER_LOGO = "images/tools/Docker.svg"
        const val GITHUB_ACTIONS_LOGO = "images/tools/GitHubActions.svg"
        const val JUPYTER_LOGO = "images/tools/Jupyter.svg"
        const val POSTMAN_LOGO = "images/tools/Postman.svg"
        const val LINUX_LOGO = "images/tools/Linux.svg"
    }

    object String {
        const val NAME = "Vikramaditya"
        const val MY_EMAIL = "mailto:vikramadityakhupse@gmail.com"
        // Relative to the site root, like the image paths above, so it resolves under the
        // /MyPortfolio base path on GitHub Pages. The PDF has the phone number redacted.
        const val RESUME_URL = "resume/Vikramaditya-Khupse-Resume.pdf"
        const val PYTHON_CODE = """class Profile:
    def __init__(self):
        self.name = "Vikramaditya Khupse"
        self.focus = ["Full Stack", "AI/ML", "DevOps & Cloud"]
        self.primary_stack = ["Python", "LangGraph", "TensorFlow", "FastAPI"]
        self.secondary = ["Java", "Kotlin", "Docker", "GitHub Actions", "AWS"]

    def ship(self):
        return "Build ML-heavy products, automate pipelines, deliver to cloud."

me = Profile()
print(me.ship())"""
        const val JAVA_CODE = """public record Experience(
    String role,
    String company,
    String period,
    String[] highlights
) {
    public static Experience current() {
        return new Experience(
            "Associate Agentic AI Automation Engineer",
            "Emplay Inc.",
            "Jun 2026 – Present",
            new String[]{
                "RAG and agentic AI workflows in internal software",
                "12-month demand forecasting for a Fortune 500 telecom",
                "HLD/LLD docs and client requirements"
            }
        );
    }
}"""
        const val KOBWEB_CODE = """
data class Project(val name: String, val impact: String)

val projects = listOf(
    Project("ADlyser", "Multi-agent ad-break engine, live on AWS"),
    Project("Phishing Detection", "97% accuracy, CI/CD retraining to AWS"),
    Project("Vyom Assist", "₹1L PSB iDEA hackathon win")
)

fun headline() = "Full-stack + AI/ML builder shipping to production."
"""



    }



}
