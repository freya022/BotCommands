rootProject.name = "BotCommands"

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        mavenCentral()

        exclusiveContent {
            forRepository {
                maven("https://jitpack.io")
            }

            filter {
                includeModule("io.github.freya022", "JDA")
            }
        }
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

include(":test-commons")
include(":BotCommands-core")
include(":BotCommands-rate-limit")
include(":BotCommands-localization")
include(":BotCommands-database")
include(":BotCommands-app-emojis")
include(":BotCommands-commands:core")
include(":BotCommands-commands:text")
include(":BotCommands-commands:app")
include(":BotCommands-autocomplete-caffeine")
include(":BotCommands-components")
include(":BotCommands-modals")
include(":BotCommands-pagination")
include(
    ":BotCommands-method-accessors",
    ":BotCommands-method-accessors:core",
    ":BotCommands-method-accessors:classfile",
    ":BotCommands-method-accessors:kotlin-reflect",
)
include(":BotCommands-jda-ktx")
include(":BotCommands-spring")
include(
    ":BotCommands-typesafe-messages:core",
    ":BotCommands-typesafe-messages:bc",
    ":BotCommands-typesafe-messages:spring",
)
include(":BotCommands-restarter")
include(":test-bot")
