import dev.freya02.botcommands.plugins.configureJarArtifact
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.ReturnValueCheckerMode

plugins {
    id("kotlin-conventions")
    id("publish-conventions")
    id("dokka-conventions")
}

dependencies {
    api(libs.kotlin.reflect)
    api(libs.kotlinx.coroutines.core)

    api(libs.jspecify)
}

kotlin {
    compilerOptions {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        returnValueCheckerMode = ReturnValueCheckerMode.Full
    }
}

publishedProjectEnvironment {
    configureJarArtifact(
        artifactId = "BotCommands-method-accessors-core",
        description = "Provides an API to call methods reflectively.",
        url = "https://github.com/freya022/BotCommands/tree/3.X/BotCommands-method-accessors/core",
    )
}
