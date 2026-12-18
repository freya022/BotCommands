import dev.freya02.botcommands.plugins.configureJarArtifact
import dev.freya02.botcommands.utils.setMainJvmTarget
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.ReturnValueCheckerMode

plugins {
    id("kotlin-conventions")
    id("publish-conventions")
}

dependencies {
    api(projects.botCommandsMethodAccessors.core)
    implementation(projects.botCommandsCore)
}

setMainJvmTarget(target = 24)

kotlin {
    compilerOptions {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        returnValueCheckerMode = ReturnValueCheckerMode.Full
    }
}

publishedProjectEnvironment {
    configureJarArtifact(
        artifactId = "BotCommands-method-accessors-classfile",
        description = "Provides support to call methods reflectively, using generated accessors.",
        url = "https://github.com/freya022/BotCommands/tree/3.X/BotCommands-method-accessors/classfile",
    )
}
