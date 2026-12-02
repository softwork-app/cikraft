package app.softwork.cikraft.gradle

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.attributes.Usage
import org.gradle.features.annotations.BindsProjectFeature
import org.gradle.features.binding.ProjectFeatureApplicationContext
import org.gradle.features.binding.ProjectFeatureApplyAction
import org.gradle.features.binding.ProjectFeatureBinding
import org.gradle.features.binding.ProjectFeatureBindingBuilder
import org.gradle.features.dsl.bindProjectFeature
import org.gradle.features.file.ProjectFeatureLayout
import org.gradle.features.registration.ConfigurationRegistrar
import org.gradle.features.registration.TaskRegistrar
import javax.inject.Inject

@BindsProjectFeature(InfrastructureFeature::class)
public abstract class InfrastructureFeature :
    Plugin<Project>,
    ProjectFeatureBinding {
    override fun apply(project: Project) {}
    override fun bind(builder: ProjectFeatureBindingBuilder) {
        builder.bindProjectFeature("infrastructure", ApplyAction::class)
            .withBuildModelImplementationType(DefaultSAPCIInfrastructureBuildModel::class.java)
    }

    protected abstract class ApplyAction :
        ProjectFeatureApplyAction<SAPCIInfrastructureDefinition, SAPCIInfrastructureBuildModel, CiKraftBaseDefinition> {
        @get:Inject
        protected abstract val configurations: ConfigurationRegistrar

        @get:Inject
        protected abstract val tasks: TaskRegistrar

        @get:Inject
        protected abstract val layout: ProjectFeatureLayout

        override fun apply(
            context: ProjectFeatureApplicationContext,
            definition: SAPCIInfrastructureDefinition,
            buildModel: SAPCIInfrastructureBuildModel,
            parentDefinition: CiKraftBaseDefinition,
        ) {
            buildModel as DefaultSAPCIInfrastructureBuildModel
            buildModel.suffix.set(definition.suffix)
            buildModel.httpSuffix.set(definition.httpNamespace.zip(buildModel.suffix.orElse("")) { a, b -> "$a$b" })

            buildModel.stages.registerBinding(ApiStage::class.java, ApiStage::class.java)
            buildModel.stages.registerBinding(TransportStage::class.java, TransportStage::class.java)

            buildModel.apiStages.addAll(definition.apiStages)
            buildModel.transportStages.addAll(definition.transportStages)

            // workaround until Gradle provider migration for Test.environment
            val writeStages = tasks.register("writeStages", WriteStages::class.java) {
                it.runtimeStages.putAll(
                    buildModel.apiStages.elements.map {
                        it.associate {
                            it.name to it.httpServer.get()
                        }
                    },
                )
                it.runtimeStages.putAll(
                    buildModel.transportStages.elements.map {
                        it.associate {
                            it.name to it.httpServer.get()
                        }
                    },
                )
                it.virtualApiHosts.putAll(
                    buildModel.apiStages.elements.map {
                        it.associate {
                            it.name to it.apiVirtualHosts.associate { it.name to it.apiHttpServer.get() }
                        }
                    },
                )
                it.virtualApiHosts.putAll(
                    buildModel.transportStages.elements.map {
                        it.associate {
                            it.name to it.apiVirtualHosts.associate { it.name to it.apiHttpServer.get() }
                        }
                    },
                )
                it.httpSuffix.set(buildModel.httpSuffix)
                it.output.set(layout.contextBuildDirectory.map { it.file("cikraft/stages.properties") })
            }

            configurations.consumable("apiStages") {
                it.attributes {
                    it.attribute(Usage.USAGE_ATTRIBUTE, it.named(Usage::class.java, SAPCI_USAGE))
                    it.attribute(SAPCI.attribute, it.named(SAPCI::class.java, SAPCI.STAGES))
                }
                it.outgoing {
                    it.artifact(writeStages)
                }
            }
        }
    }
}
