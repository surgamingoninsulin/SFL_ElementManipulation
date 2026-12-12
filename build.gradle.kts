import org.gradle.api.tasks.compile.JavaCompile
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.3.21"
    id("com.gradleup.shadow") version "9.3.0"
    id("de.eldoria.plugin-yml.bukkit") version "0.8.0"
    id("xyz.jpenilla.run-paper") version "3.0.2"
}

group = "me.gamingoninslin"
description = "SF_ElementManipulation - chemistry-themed Slimefun addon (Paper 1.21.11+ - 26.3)"

val mainPackage = "me.gamingoninslin.sf_elementmanipulation"
val paperApiVersion = providers.gradleProperty("paperApiVersion").orElse("1.21.11-R0.1-SNAPSHOT")
// JitPack cannot build wickidcow/Slimefun-Legacy (its jitpack.yml still runs a Maven
// install step against a Gradle-only repo), so the API jar is pulled straight from
// the GitHub release asset instead of a JitPack coordinate.


val slimefunReleaseTag = providers.gradleProperty("slimefunReleaseTag").orElse("v4.1.51")
val slimefunReleaseVersion = providers.gradleProperty("slimefunReleaseVersion").orElse("4.1.51")
val targetJvm = providers.gradleProperty("targetJvm").orElse("21").get().toInt()
version = providers.gradleProperty("buildVersion").orElse("1.1.0").get()

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://central.sonatype.com/repository/maven-snapshots/")
    maven("https://repo.alessiodp.com/releases/")
    maven("https://jitpack.io")
    ivy {
        url = uri("https://github.com/wickidcow/Slimefun-Legacy/releases/download/${slimefunReleaseTag.get()}")
        patternLayout { artifact("[module]-Legacy[revision].[ext]") }
        metadataSources { artifact() }
    }
}

dependencies {
    compileOnly(kotlin("stdlib"))
    compileOnly(kotlin("reflect"))
    compileOnly("io.papermc.paper:paper-api:${paperApiVersion.get()}")
    compileOnly("Slimefun:Slimefun:${slimefunReleaseVersion.get()}")
    compileOnly("com.github.schntgaispock:SlimeHUD:1.3.0")
    implementation("org.bstats:bstats-bukkit:3.1.0")
}

java {
    disableAutoTargetJvm()
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    sourceCompatibility = JavaVersion.toVersion(targetJvm)
    targetCompatibility = JavaVersion.toVersion(targetJvm)
}

tasks.withType<JavaCompile>().configureEach { options.release.set(targetJvm) }

kotlin {
    jvmToolchain(25)
    compilerOptions {
        javaParameters = true
        jvmTarget = JvmTarget.fromTarget(targetJvm.toString())
    }
}

// Do not leave a second thin JAR in build/libs where packaging automation could
// accidentally select it over the shaded one.
tasks.named("jar") {
    enabled = false
}

tasks.shadowJar {
    fun doRelocate(from: String, to: String? = null) {
        val last = to ?: from.split(".").last()
        relocate(from, "$mainPackage.libs.$last")
    }
    doRelocate("org.bstats")
    minimize()
    archiveClassifier = ""
    archiveFileName.set("SF_ElementManipulation-${project.version}.jar")
}

tasks.build {
    dependsOn(tasks.shadowJar)
}

bukkit {
    name = "SF_ElementManipulation"
    main = "$mainPackage.SFElementManipulation"
    apiVersion = "1.21"
    authors = listOf("GamingOnInsulin")
    description = "Manipulate chemical elements to create new materials - Kotlin port of lucasGithuber/Element-Manipulation for Slimefun Legacy"
    website = "https://github.com/surgamingoninsulin/SF_ElementManipulation"
    depend = listOf("Slimefun")
    softDepend = listOf("SlimeHUD")
}

tasks {
    runServer {
        jvmArgs("-Dcom.mojang.eula.agree=true")
        minecraftVersion("26.3")
    }
}