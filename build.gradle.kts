plugins {
    id("net.fabricmc.fabric-loom") version "1.14-SNAPSHOT"
    `maven-publish`
}

group = "dev.leivur"
version = "${property("mod.version")}+${property("deps.minecraft")}"
base.archivesName = "cosmetics"

repositories {
    mavenCentral()
}

dependencies {
    minecraft("com.mojang:minecraft:${property("deps.minecraft")}")
    implementation("net.fabricmc:fabric-loader:${property("deps.fabric_loader")}")
    implementation("net.fabricmc.fabric-api:fabric-api:${property("deps.fabric_api")}")
    implementation("me.lucko:fabric-permissions-api:0.7.2")
    include("me.lucko:fabric-permissions-api:0.7.2")
    testImplementation(platform("org.junit:junit-bom:5.11.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test { useJUnitPlatform() }

java {
    withSourcesJar()
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.processResources {
    inputs.property("version", project.version)
    filesMatching("fabric.mod.json") { expand("version" to project.version) }
}
