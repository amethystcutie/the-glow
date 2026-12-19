package gay.amethyst.the_glow

import gay.amethyst.the_glow.datagen.ModRegistryDataProvider
import gay.amethyst.the_glow.worldgen.ModDimensions
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator
import net.minecraft.core.RegistrySetBuilder
import net.minecraft.core.registries.Registries

object TheGlowDataGenerator : DataGeneratorEntrypoint {
	override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
		val pack = fabricDataGenerator.createPack()

		pack.addProvider(::ModRegistryDataProvider)
	}

	override fun buildRegistry(registryBuilder: RegistrySetBuilder) {
		registryBuilder.add(Registries.LEVEL_STEM, ModDimensions::bootstrapStem)
		registryBuilder.add(Registries.DIMENSION_TYPE, ModDimensions::bootstrapType)
	}
}