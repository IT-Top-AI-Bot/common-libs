plugins {
    `java-library`
    `maven-publish`
}

group = "com.aquadev"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
    withSourcesJar()
    withJavadocJar()
}

repositories {
    mavenCentral()
}

publishing {
    publications {
        create<MavenPublication>("gpr") {
            from(components["java"])
            artifactId = "common-libs"

            pom {
                name.set("Common Libraries")
                description.set("Shared libraries for IT-Top-AI-Bot")
                url.set("https://github.com/IT-Top-AI-Bot/common-libs")

                licenses {
                    license {
                        name.set("The Apache License, Version 2.0")
                        url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                    }
                }

                developers {
                    developer {
                        id.set("aquadevv")
                    }
                }

                scm {
                    connection.set("scm:git:git://github.com/IT-Top-AI-Bot/common-libs.git")
                    developerConnection.set("scm:git:ssh://github.com/IT-Top-AI-Bot/common-libs.git")
                    url.set("https://github.com/IT-Top-AI-Bot/common-libs")
                }
            }
        }
    }

    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/IT-Top-AI-Bot/common-libs")

            credentials {
                username = System.getenv("GITHUB_ACTOR") ?: project.findProperty("gpr.user")?.toString()
                password = System.getenv("GITHUB_TOKEN") ?: project.findProperty("gpr.key")?.toString()
            }
        }
    }
}