jvmApplication {
    toolchain.releaseVersion = 8

    kotlin {
        compilerOptions {
            freeCompilerArgs.add("-Xreturn-value-checker=full")
        }
        serialization {

        }
    }

    dependencies {
        implementation(libs.serialization.json)
    }

    cikraft {
        infrastructure {
            suffix = providers.gradleProperty("suffix")

            apiStages {
                apiStage("Dev") {
                    apiServer = "foo"
                    authServer = "bar"
                    httpServer = "localhost"
                    web = "localhost/shell/home"
                }
            }

            httpNamespace = "foo"

            integrationArtifacts {
                integrationPackages {
                    integrationPackage("IP_Foo") {
                        description = "Foo test"

                        integrationFlows {
                            integrationFlow("IF_Ba") {
                                description = "Ba test"

                                dependencies {
                                    implementation(projects.app)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
