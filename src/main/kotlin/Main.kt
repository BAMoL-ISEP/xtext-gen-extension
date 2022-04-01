import org.bamol.dsl.ecore.EPackageInfoLoader
import org.eclipse.emf.common.util.URI
import org.eclipse.xtext.util.JUnitVersion
import org.eclipse.xtext.util.JavaVersion
import org.eclipse.xtext.xtext.wizard.*
import org.eclipse.xtext.xtext.wizard.cli.CliProjectsCreator
import java.io.File

val targetDir: File = File("../.")
const val languageName: String = "pt.isep.atb.Ucusdsl"
const val baseName: String = "ucusdsl"
const val fileExtension: String = "ucus"
const val genModel: String = "model/test.genmodel"
const val defaultPackageName: String = "test"
const val rootElementClassName: String = "Model"

fun main() {
  val config = createProjectConfig()
  val projectsCreator = CliProjectsCreator()

  projectsCreator.lineDelimiter = config.lineDelimiter
  projectsCreator.createProjects(config)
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

  // Setting up the ecore2Xtext property
  val infos = EPackageInfoLoader.createEPackageInfosFromGenModel(URI.createFileURI(genModel))
  config.ecore2Xtext.ePackageInfos.addAll(infos)
  config.ecore2Xtext.defaultEPackageInfo =
      EPackageInfoLoader.findEPackageInfoByName(infos, defaultPackageName)
  config.ecore2Xtext.rootElementClass =
      EPackageInfoLoader.findEClassByName(config.ecore2Xtext.defaultEPackageInfo, rootElementClassName)

  //
  val languageDescriptor = config.language
  languageDescriptor.name = languageName
  languageDescriptor.fileExtensions = LanguageDescriptor.FileExtensions.fromString(fileExtension)

  // Setting activated projects
  config.uiProject.isEnabled = true
  config.runtimeProject.isEnabled = true
  config.ideProject.isEnabled = true

  return config
}