plugins {
    // Apply the application plugin to add support for building a CLI application in Java.
    application
    id("com.diffplug.spotless") version "8.11.0"
    id("maven-publish")
}

spotless {
    java {
        googleJavaFormat().aosp()

        // Optionally, add other steps
        formatAnnotations()
        removeUnusedImports()
        trimTrailingWhitespace()
        endWithNewline()

        // Specify target files (e.g., all .java files except those in build directory)
        target("src/**/*.java")
        targetExclude("build/**")
    }
}

version = "1.3.0"
group = "dev.joguenco.client"

repositories {
    // Use Maven Central for resolving dependencies.
    mavenCentral()
}

dependencies {
    implementation("com.sun.xml.ws:jaxws-rt:4.0.5")
    implementation("com.thoughtworks.xstream:xstream:1.4.21")
    implementation("commons-io:commons-io:2.22.0")

    testImplementation("org.junit.jupiter:junit-jupiter:5.9.1")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
    // Define the main class for the application.
    mainClass.set("dev.joguenco.Main")
}

tasks.named<Test>("test") {
    // Use JUnit Platform for unit tests.
    useJUnitPlatform()
}

tasks.jar {
    // Customize the JAR file name
    archiveFileName.set("RoQuiClientSri-$version.jar")
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifactId = "RoQuiClientSri"
            from(components["java"])
            pom {
                name.set("RoQuiClientSri")
                description.set("Send and Retrieve XML files to SRI Ecuador Application")
            }
        }
    }
    repositories {
        mavenLocal()
    }
}
