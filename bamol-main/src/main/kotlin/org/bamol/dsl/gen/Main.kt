package org.bamol.dsl.gen

import org.bamol.dsl.gen.ecore.EPackageInfoLoader
import org.bamol.dsl.gen.textmate.TextMateCreator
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
        File("../."), "org.xtext.example.fowlerdsl.StateMachine",
        "statemachine", "sm", packageInfos, defaultPackage, rootElement)*/

    // ProjectCreator.create(config)

    println(TextMateCreator.create(File("model/state.xtext"), "sm"))
}
