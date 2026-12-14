pluginManagement {
    repositories {
        google()
        // Espejo oficial de Google de Maven Central: evita fallas cuando Maven Central
        // limita las descargas (error 429) en los servidores de GitHub Actions.
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        // Espejo oficial de Google de Maven Central: evita fallas cuando Maven Central
        // limita las descargas (error 429) en los servidores de GitHub Actions.
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
    }
}

rootProject.name = "PueblosMagicosHidalgo"
include(":app")
