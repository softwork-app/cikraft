import org.gradle.api.plugins.internal.JavaConfigurationVariantMapping

plugins {
    id("kotlinMPPSetup")
    id("java-test-fixtures")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }

    sourceSets {
        commonMain {
            dependencies {
                api(libs.serialization.core)
            }
        }

        jvmMain {
            dependencies {
                compileOnly(libs.sapci.generic.api)
            }
        }
        jvmTest {
            dependencies {
                implementation(libs.sapci.generic.api)
            }
        }
    }

    publishing {
        adhocSoftwareComponent {
            addVariantsFromConfiguration(
                configurations.testFixturesApiElements.get(),
                JavaConfigurationVariantMapping("compile", true, configurations.testFixturesCompileClasspath.get()),
            )
            addVariantsFromConfiguration(
                configurations.testFixturesRuntimeElements.get(),
                JavaConfigurationVariantMapping("runtime", true, configurations.testFixturesRuntimeClasspath.get()),
            )
        }
    }
}

dependencies {
    testFixturesApi(libs.sapci.generic.api)
}
