package org.bamol.dsl.gen.textmate

import org.apache.velocity.VelocityContext
import org.apache.velocity.app.VelocityEngine
import org.apache.velocity.runtime.RuntimeConstants
import org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader
import org.bamol.dsl.gen.textmate.entity.GrammarInfo
import org.bamol.dsl.gen.textmate.util.GrammarLoader
import org.bamol.dsl.gen.textmate.util.Utils
import java.io.File
import java.io.StringWriter

/**
 * Object for creation of TextMate files from Xtext files.
 */
object TextMateCreator {
    private const val TEMPLATE_PATH = "templates/language.json.vm"
    private const val GRAMMAR_TEMPLATE_VARIABLE = "grammar"

    private val ve = VelocityEngine()

    init {
        // Setting the VelocityEngine properties to read the template for the resources' folder.
        ve.setProperty(RuntimeConstants.RESOURCE_LOADER, "classpath")
        ve.setProperty("classpath.resource.loader.class", ClasspathResourceLoader::class.java.name)
        ve.init()
    }

    /**
     * Creates the TextMate file from the given Xtext file.
     *
     * @param xtextFile The xtext input file.
     * @param fileExtension The file extension of the dsl.
     * @return The Textmate file created.
     */
    fun create(xtextFile: File, fileExtension: String): String {
        val grammar = GrammarLoader.load(xtextFile)
        val grammarInfo = GrammarInfo.fromGrammar(grammar, fileExtension)

        // Preparing the context for the template.
        val context = VelocityContext()
        context.put(GRAMMAR_TEMPLATE_VARIABLE, grammarInfo)

        // Read template.
        val template = ve.getTemplate(TEMPLATE_PATH)

        // Executing the template with the context.
        val writer = StringWriter()
        template.merge(context, writer)

        return Utils.prettifyTextMateResult(writer.toString())
    }

}