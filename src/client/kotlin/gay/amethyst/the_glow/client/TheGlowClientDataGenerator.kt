package gay.amethyst.the_glow.client

import gay.amethyst.the_glow.client.datagen.ModEnglishLangProvider
import gay.amethyst.the_glow.client.datagen.ModModelProvider
import gay.amethyst.the_glow.datagen.ModBlockTagProvider
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object TheGlowClientDataGenerator : DataGeneratorEntrypoint {
	override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
		val pack = fabricDataGenerator.createPack()

		pack.addProvider(::ModEnglishLangProvider)
		pack.addProvider(::ModModelProvider)
	}
}