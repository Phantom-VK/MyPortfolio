package com.vikramaditya.portfolio.utils

/**
 * Top certifications, shown alongside felicitations in their own carousel.
 *
 * Empty is a supported state: the section renders its empty panel and the page
 * height does not change when the first entry is added.
 */
object CertificationsData {
    val items: List<Recognition> = listOf(
        Recognition(
            id = "aws-ai-practitioner",
            title = "AIF-C01",
            caption = "AWS Certified AI Practitioner",
            imageUrl = "images/certifications/awsai.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 400,
        ),
        Recognition(
            id = "aws-cloud-practitioner",
            title = "CLF-C02",
            caption = "AWS Certified Cloud Practitioner",
            imageUrl = "images/certifications/awscloudpractitioner.png",
            intrinsicWidth = 960,
            intrinsicHeight = 600,
        ),
        Recognition(
            id = "oci-ai-foundations",
            title = "Oracle Certified Professional",
            caption = "AI Foundations Associate",
            imageUrl = "images/certifications/ociaifoundation.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 494,
        ),
        Recognition(
            id = "oci-data-science",
            title = "Oracle Certified Professional",
            caption = "Data Science Professional",
            imageUrl = "images/certifications/ocids.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 494,
        ),
        Recognition(
            id = "oci-generative-ai",
            title = "Oracle Certified Professional",
            caption = "Generative AI Professional",
            imageUrl = "images/certifications/ocigenai.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 494,
        ),
        Recognition(
            id = "agentic-ai-engineer",
            title = "Agentic AI Engineer",
            caption = "Agentic AI, MCP, AI Agents",
            imageUrl = "images/certifications/agenticai.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 476,
        ),
        Recognition(
            id = "complete-ai-ml",
            title = "Complete AI/ML",
            caption = "Data Science, Machine Learning, Deep Learning, Natural Language Processing",
            imageUrl = "images/certifications/aiml.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 476,
        ),
        Recognition(
            id = "android-development",
            title = "Android Development",
            caption = "Using Jetpack Compose and Kotlin",
            imageUrl = "images/certifications/android.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 476,
        ),
        Recognition(
            id = "glide-level-1",
            title = "Glide Certified",
            caption = "Glide Certification — Level 1",
            imageUrl = "images/certifications/glide-level1.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 390,
        ),
        Recognition(
            id = "glide-level-2",
            title = "Glide Certified",
            caption = "Glide Certification — Level 2",
            imageUrl = "images/certifications/glide-level2.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 378,
        ),
        Recognition(
            id = "glide-level-3",
            title = "Glide Certified",
            caption = "Glide Certification — Level 3",
            imageUrl = "images/certifications/glide-level3.webp",
            intrinsicWidth = 640,
            intrinsicHeight = 376,
        ),
    )
}
