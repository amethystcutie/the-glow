package gay.amethyst.the_glow

import gay.amethyst.the_glow.datagen.ModBlockLootTableProvider
import gay.amethyst.the_glow.datagen.ModBlockTagProvider
import gay.amethyst.the_glow.datagen.ModItemTagProvider
import gay.amethyst.the_glow.datagen.ModRegistryDataProvider
import gay.amethyst.the_glow.datagen.ModWorldgenProvider
import gay.amethyst.the_glow.worldgen.ModDimensions
import gay.amethyst.the_glow.worldgen.ModWorldFeatures
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator
import net.minecraft.core.RegistrySetBuilder
import net.minecraft.core.registries.Registries

object TheGlowDataGenerator : DataGeneratorEntrypoint {
	override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
		val pack = fabricDataGenerator.createPack()

		pack.addProvider(::ModRegistryDataProvider)
		pack.addProvider(::ModWorldgenProvider)
		pack.addProvider(::ModItemTagProvider)
		pack.addProvider(::ModBlockTagProvider)
		pack.addProvider(::ModBlockLootTableProvider)
	}

	override fun buildRegistry(registryBuilder: RegistrySetBuilder) {
		registryBuilder.add(Registries.LEVEL_STEM, ModDimensions::bootstrapStem)
		registryBuilder.add(Registries.DIMENSION_TYPE, ModDimensions::bootstrapType)
		registryBuilder.add(Registries.FEATURE, ModWorldFeatures::configure)
	}
}