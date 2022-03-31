package org.bamol.ecore

import com.google.common.collect.Lists
import com.google.common.collect.Maps
import org.eclipse.emf.codegen.ecore.genmodel.GenModel
import org.eclipse.emf.codegen.ecore.genmodel.GenModelPackage
import org.eclipse.emf.codegen.ecore.genmodel.GenPackage
import org.eclipse.emf.common.util.URI
import org.eclipse.emf.ecore.EPackage
import org.eclipse.emf.ecore.EcorePackage
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.emf.ecore.resource.ResourceSet
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl
import org.eclipse.emf.ecore.xmi.impl.EcoreResourceFactoryImpl
import org.eclipse.xtext.xtext.wizard.EPackageInfo

private const val PATH_TO_ECORE_ECORE = "org.eclipse.emf.ecore/model/Ecore.ecore"

fun createEPackageInfosFromGenModel(genModelURI: URI): List<EPackageInfo> {
    val resourceSet: ResourceSet = createResourceSet()
    val resource = resourceSet.getResource(genModelURI, true)
    val ePackageInfos: MutableList<EPackageInfo> = Lists.newArrayList()
    val i = resource.allContents
    while (i.hasNext()) {
        val next = i.next()
        if (next is GenPackage) {
            val genPackage: GenPackage = next
            val ePackage: EPackage = genPackage.ecorePackage
            println(ePackage.eClassifiers)
            val importURI: URI = if (ePackage.eResource() == null) {
                URI.createURI(ePackage.nsURI)
            } else {
                ePackage.eResource().uri
            }
            val ePackageInfo = EPackageInfo(
                ePackage, importURI, genModelURI, genPackage
                    .qualifiedPackageInterfaceName, genPackage.genModel.modelPluginID
            )
            ePackageInfos.add(ePackageInfo)
        } else if (next !is GenModel) {
            i.prune()
        }
    }
    return ePackageInfos
}

private fun createResourceSet(): ResourceSet {
    val resourceSet = ResourceSetImpl()
    val ecorePackageResource = EcorePackage.eINSTANCE.eResource()
    val uriResourceMap: HashMap<URI, Resource> = Maps.newHashMap()
    val ecoreFactory = EcoreResourceFactoryImpl()

    val registry = resourceSet.resourceFactoryRegistry
    val map = registry.extensionToFactoryMap
    map["ecore"] = ecoreFactory
    map["genmodel"] = ecoreFactory

    GenModelPackage.eINSTANCE

    uriResourceMap[URI.createPlatformResourceURI(PATH_TO_ECORE_ECORE, true)]=
        ecorePackageResource
    uriResourceMap[URI.createPlatformPluginURI(PATH_TO_ECORE_ECORE, true)] =
        ecorePackageResource
    resourceSet.uriResourceMap = uriResourceMap
    return resourceSet
}