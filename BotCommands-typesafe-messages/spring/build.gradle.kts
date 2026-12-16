import dev.freya02.botcommands.plugins.configureJarArtifact
import dev.freya02.botcommands.utils.configureTests
import dev.freya02.botcommands.utils.setMainJvmTarget
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.ReturnValueCheckerMode

plugins {
    id("kotlin-conventions")
    id("publish-conventions")
}

dependencies {
    // -------------------- CORE DEPENDENCIES --------------------

    api(projects.botCommandsCore)
    api(projects.botCommandsSpring)
    api(projects.botCommandsTypesafeMessages.core)

    // Logging
    implementation(libs.kotlinLogging)

    implementation(libs.springBoot)
    implementation(libs.springBoot.autoconfigure)

    // -------------------- TEST DEPENDENCIES --------------------

    testImplementation(libs.bundles.test)

    testImplementation(libs.jda)

    testImplementation(libs.mockk)
    testImplementation(libs.logbackClassic)

    testImplementation(projects.botCommandsSpring)
    testImplementation(libs.springBoot.starter.test)

    testImplementation(projects.botCommandsLocalization)
}

setMainJvmTarget(target = 24)

kotlin {
    compilerOptions {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        returnValueCheckerMode = ReturnValueCheckerMode.Full

        optIn.add("dev.freya02.botcommands.typesafe.messages.api.annotations.ExperimentalTypesafeMessagesApi")
    }
}

configureTests(libs.bytebuddy.agent)

publishedProjectEnvironment {
    configureJarArtifact(
        artifactId = "BotCommands-typesafe-messages-spring",
        description = "Easily define functions to retrieve (localized) messages, improving safety and convenience. Spring version.",
        url = "https://github.com/freya022/BotCommands/tree/3.X/BotCommands-typesafe-messages/spring",
    )
}
