import org.bamol.ecore.createEPackageInfosFromGenModel
import org.eclipse.emf.common.util.URI
import org.eclipse.emf.ecore.EClass
import org.eclipse.emf.ecore.EPackage
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl
import org.eclipse.xtext.util.JUnitVersion
import org.eclipse.xtext.util.JavaVersion
import org.eclipse.xtext.xtext.wizard.*
import org.eclipse.xtext.xtext.wizard.cli.CliProjectsCreator
import java.io.File

val targetDir: File = File("../.")
const val languageName: String = "pt.isep.atb.Ucusdsl"
const val baseName: String = "ucusdsl"
const val fileExtension: String = "ucus"

fun main() {/*
    val config = createProjectConfig()
    val projectsCreator = CliProjectsCreator()

    projectsCreator.lineDelimiter = config.lineDelimiter
    projectsCreator.createProjects(config)*/
    val list = createEPackageInfosFromGenModel(URI.createFileURI("model/test.genmodel"))
    print(list)
}

fun setEcore(config: WizardConfiguration) {
    // Create a resource set.
    val resourceSet = ResourceSetImpl()

    // Register the default resource factory -- only needed for stand-alone!
    resourceSet.resourceFactoryRegistry.extensionToFactoryMap["ecore"] = EcoreResourceFactoryImpl()

    // Get the URI of the model file.
    val fileURI: URI = URI.createFileURI("model/test.ecore")
    val genModelURI: URI = URI.createFileURI("model/test.genmodel")

    // Demand load the resource for this file.
    val resource: Resource = resourceSet.getResource(fileURI, true)

    config.ecore2Xtext.rootElementClass = (resource.contents[0] as EPackage).eClassifiers[0] as EClass
    config.ecore2Xtext.ePackageInfos.add(EPackageInfo(resource.contents[0] as EPackage,
        fileURI, genModelURI, "model/test.ecore", "model/test.ecore"))
    config.ecore2Xtext.defaultEPackageInfo = config.ecore2Xtext.ePackageInfos.first()

    print(config.ecore2Xtext.defaultEPackageInfo)
}

fun createProjectConfig(): WizardConfiguration {
    val config = WizardConfiguration()
    config.rootLocation = targetDir.absolutePath
    config.baseName = baseName
    config.preferredBuildSystem = BuildSystem.GRADLE
    config.sourceLayout = SourceLayout.MAVEN
    config.projectLayout = ProjectLayout.HIERARCHICAL
    config.languageServer = LanguageServer.NONE
    config.javaVersion = JavaVersion.JAVA11
    config.junitVersion = JUnitVersion.JUNIT_5
    config.encoding = Charsets.UTF_8
    config.lineDelimiter = LineDelimiter.UNIX.value

    val languageDescriptor = config.language
    languageDescriptor.name = languageName
    languageDescriptor.fileExtensions = LanguageDescriptor.FileExtensions.fromString(fileExtension)

    // Setting activated projects
    config.uiProject.isEnabled = true
    config.runtimeProject.isEnabled = true
    config.ideProject.isEnabled = true

    setEcore(config)

    return config
}