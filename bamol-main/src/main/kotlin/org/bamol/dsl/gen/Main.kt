package org.bamol.dsl.gen

import org.bamol.dsl.gen.ecore.EPackageInfoLoader
import org.bamol.dsl.gen.textmate.TextMateCreator
import org.bamol.dsl.gen.textmate.util.GrammarLoader
import org.bamol.dsl.gen.vscode.ExtensionProjectGenerator
import org.bamol.dsl.gen.xtext.ProjectCreator
import org.bamol.dsl.gen.xtext.entity.XtextConfiguration
import org.eclipse.xtext.xtext.wizard.EPackageInfo
import java.io.File


fun main() {
/*    val packageInfos = EPackageInfoLoader.createEPackageInfosFromGenModel(File("model/Statemachine.genmodel"))
    val defaultPackage: EPackageInfo =
        EPackageInfoLoader.findEPackageInfoByName(packageInfos, "statemachine")!!
    val rootElement = EPackageInfoLoader.findEClassByName(defaultPackage, "Statemachine")!!

    val config = XtextConfiguration(
        File("../."), "org.eclipse.xtext.example.fowlerdsl.StateMachine",
        "statemachine", listOf("sm", "statemachine"), packageInfos, defaultPackage, rootElement)

    ProjectCreator.create(config)*/

    val grammar = GrammarLoader.load(File("model/state.xtext"))

    val generator = ExtensionProjectGenerator(grammar, listOf("sm", "statemachine"), "test",
        File("C:\\Users\\Pom\\Documents\\ISEP\\Thesis\\projects\\statemachine.parent\\statemachine.ide\\build\\libs\\statemachine.ide-1.0.0-SNAPSHOT-ls.jar"));
    generator.generate()
}
