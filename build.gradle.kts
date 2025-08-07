plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "1.9.21"
    id("org.jetbrains.intellij") version "1.17.4"
}

group = "net.zero9178"
version = "2023.3.8"

repositories {
    mavenCentral()
}

dependencies {
    implementation( "org.jetbrains.kotlin:kotlin-stdlib-jdk8")
    implementation( "com.beust:klaxon:5.5")
    implementation( "org.jetbrains.kotlin:kotlin-reflect:1.3.21")
    testImplementation( group = "junit", name = "junit", version = "4.12")
}

//tasks.withType<JavaCompile>().configureEach {
//    options.compilerArgs.addAll(listOf("-Xlint:deprecation", "-Xlint:unchecked"))
//}

tasks.jar {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

// Configure Gradle IntelliJ Plugin
// Read more: https://plugins.jetbrains.com/docs/intellij/tools-gradle-intellij-plugin.html
intellij {
    version.set("2023.1.7")
    type.set("CL") // Target IDE Platform

    plugins.set(listOf("com.intellij.clion", "hg4idea", "Git4Idea" /* Plugin Dependencies */))
}

tasks {
    // Set the JVM compatibility versions
    withType<JavaCompile> {
        sourceCompatibility = "17"
        targetCompatibility = "17"
    }
    withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        kotlinOptions.jvmTarget = "17"
    }

    patchPluginXml {
        sinceBuild.set("231")
        untilBuild.set("241.*")
    }

    signPlugin {
        certificateChain.set(System.getenv("CERTIFICATE_CHAIN"))
        privateKey.set(System.getenv("PRIVATE_KEY"))
        password.set(System.getenv("PRIVATE_KEY_PASSWORD"))
    }

    publishPlugin {
        token.set(System.getenv("PUBLISH_TOKEN"))
    }
}
