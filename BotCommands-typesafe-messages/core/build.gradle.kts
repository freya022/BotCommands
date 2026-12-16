import dev.freya02.botcommands.plugins.configureJarArtifact
import dev.freya02.botcommands.utils.setMainJvmTarget
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.ReturnValueCheckerMode

plugins {
    id("kotlin-conventions")
    id("publish-conventions")
    id("dokka-conventions")
}

dependencies {
    // -------------------- CORE DEPENDENCIES --------------------

    compileOnly(libs.jda)
    api(projects.botCommandsCore)
    implementation(projects.botCommandsLocalization)

    // Logging
    implementation(libs.kotlinLogging)

    // Spring annotations
    compileOnly(libs.springBoot.autoconfigure)

    // -------------------- TEST DEPENDENCIES --------------------

    testImplementation(libs.bundles.test)

    testImplementation(libs.jda)

    testImplementation(libs.mockk)
    testImplementation(libs.logbackClassic)
}

setMainJvmTarget(target = 24)

kotlin {
    compilerOptions {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        returnValueCheckerMode = ReturnValueCheckerMode.Full
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        returnValueCheckerModeForTests = ReturnValueCheckerMode.Disabled

        optIn.add("dev.freya02.botcommands.typesafe.messages.api.annotations.ExperimentalTypesafeMessagesApi")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

publishedProjectEnvironment {
    configureJarArtifact(
        artifactId = "BotCommands-typesafe-messages-core",
        description = "Easily define functions to retrieve (localized) messages, improving safety and convenience.",
        url = "https://github.com/freya022/BotCommands/tree/3.X/BotCommands-typesafe-messages/core",
    )
}
