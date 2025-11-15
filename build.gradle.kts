// build.gradle.kts (nível raiz do projeto)
plugins {
    // Plugins do Android e Kotlin
    id("com.android.application") version "8.2.0" apply false
    id("com.android.library") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.10" apply false

    // Plugin do Google Services (Firebase)
    id("com.google.gms.google-services") version "4.4.4" apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
