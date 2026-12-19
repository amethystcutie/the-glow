package gay.amethyst.the_glow.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import java.util.concurrent.CompletableFuture

class ModRegistryDataProvider(output: FabricPackOutput, registryLookup: CompletableFuture<HolderLookup.Provider>) :
	FabricDynamicRegistryProvider(output, registryLookup) {
	override fun configure(
		registries: HolderLookup.Provider, entries: Entries
	) {
		entries.addAll(registries.lookupOrThrow(Registries.DIMENSION_TYPE))
		entries.addAll(registries.lookupOrThrow(Registries.LEVEL_STEM))
	}

	override fun getName(): String = "The Glow Data Provider"
}