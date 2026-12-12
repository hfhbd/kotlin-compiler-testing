plugins {
    id("maven-publish")
    id("signing")
    id("io.github.hfhbd.mavencentral")
    id("dev.sigstore.sign")
}

publishing {
    publications.withType<MavenPublication>().configureEach {
        pom {
            name = "hfhbd kotlin-compiler-testing"
            description = "hfhbd kotlin-compiler-testing"
            url = "https://github.com/hfhbd/kotlin-compiler-testing"
            licenses {
                license {
                    name = "Apache-2.0"
                    url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                }
            }
            developers {
                developer {
                    id = "hfhbd"
                    name = "Philip Wedemann"
                    email = "mybztg+mavencentral@icloud.com"
                }
            }
            scm {
                connection = "scm:git://github.com/hfhbd/kotlin-compiler-testing.git"
                developerConnection = "scm:git://github.com/hfhbd/kotlin-compiler-testing.git"
                url = "https://github.com/hfhbd/kotlin-compiler-testing"
            }

            distributionManagement {
                repository {
                    id = "github"
                    name = "GitHub hfhbd Apache Maven Packages"
                    url = "https://maven.pkg.github.com/hfhbd/kotlin-compiler-testing"
                }
            }
        }
    }
}

signing {
    useInMemoryPgpKeys(
        providers.gradleProperty("signingKey").orNull,
        providers.gradleProperty("signingPassword").orNull,
    )
    isRequired = providers.gradleProperty("signingKey").isPresent
    sign(publishing.publications)
}
