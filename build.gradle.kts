import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.nio.file.Files

plugins {
	id("net.fabricmc.fabric-loom")
	`maven-publish`
	id("org.jetbrains.kotlin.jvm") version "2.5.0"
}

repositories {
	maven {
		url = uri("https://api.modrinth.com/maven")
	}
}

loom {
	splitEnvironmentSourceSets()

	accessWidenerPath = file("src/main/resources/the_glow.accesswidener")

	mods {
		register("the_glow") {
			sourceSet(sourceSets.main.get())
			sourceSet(sourceSets.getByName("client"))
		}
	}
}

fabricApi {
	configureDataGeneration {
		client = true
		modId = "the_glow"
	}
}

dependencies {
	// To change the versions see the gradle.properties file
	minecraft("com.mojang:minecraft:${providers.gradleProperty("minecraft_version").get()}")
	implementation("net.fabricmc:fabric-loader:${providers.gradleProperty("loader_version").get()}")

	// Fabric API. This is technically optional, but you probably want it anyway.
	implementation("net.fabricmc.fabric-api:fabric-api:${providers.gradleProperty("fabric_api_version").get()}")
    implementation("net.fabricmc:fabric-language-kotlin:${providers.gradleProperty("fabric_kotlin_version").get()}")

	localRuntime("maven.modrinth:sodium:mc26.4-0.9.4-fabric")
	localRuntime("maven.modrinth:iris:1.12.5+26.4.1-fabric")
	localRuntime("maven.modrinth:rei:26.4.827+fabric")
	localRuntime("maven.modrinth:cloth-config:26.4.173+fabric")
	localRuntime("maven.modrinth:architectury-api:23.3.4+fabric")
	localRuntime("maven.modrinth:jade:26.4.3+fabric")
	localRuntime("maven.modrinth:modmenu:22.0.0-rc.1")

}

tasks.processResources {
	val version = version
	inputs.property("version", version)

	filesMatching("fabric.mod.json") {
		expand("version" to version)
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
}

tasks.named("runDatagen") {
	val targetDir = layout.projectDirectory.dir("run/saves/New World/dimensions/the_glow/the_glow")
		.asFile.toPath()

	doLast {
		if (Files.exists(targetDir)) {
			Files.walk(targetDir).sorted(Comparator.reverseOrder()).forEach { path -> Files.deleteIfExists(path) }

			logger.lifecycle("Deleted stale dimension folder in $targetDir")
		}
	}
}

kotlin {
	compilerOptions {
		jvmTarget = JvmTarget.JVM_25
	}
}

java {
	// Loom will automatically attach sourcesJar to a RemapSourcesJar task and to the "build" task
	// if it is present.
	// If you remove this line, sources will not be generated.
	withSourcesJar()

	sourceCompatibility = JavaVersion.VERSION_25
	targetCompatibility = JavaVersion.VERSION_25
}

tasks.jar {
	val projectName = project.name
	inputs.property("projectName", projectName)

	from("LICENSE") {
		rename { "${it}_$projectName" }
	}
}

// configure the maven publication
publishing {
	publications {
		register<MavenPublication>("mavenJava") {
			from(components["java"])
		}
	}

	// See https://docs.gradle.org/current/userguide/publishing_maven.html for information on how to set up publishing.
	repositories {
		// Add repositories to publish to here.
		// Notice: This block does NOT have the same function as the block in the top level.
		// The repositories here will be used for publishing your artifact, not for
		// retrieving dependencies.
	}
}
