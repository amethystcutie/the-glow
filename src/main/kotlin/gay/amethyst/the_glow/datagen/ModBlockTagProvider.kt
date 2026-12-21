package gay.amethyst.the_glow.datagen

import gay.amethyst.the_glow.blocks.ModBlocks
import gay.amethyst.the_glow.blocks.ModBlocks.key
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.TagKey
import net.minecraft.world.level.block.Block
import java.util.concurrent.CompletableFuture

class ModBlockTagProvider(output: FabricPackOutput, registriesFuture: CompletableFuture<HolderLookup.Provider>) :
	FabricTagsProvider.BlockTagsProvider(output, registriesFuture) {
	val tags: MutableMap<TagKey<Block>, MutableSet<Identifier>> = mutableMapOf()

	override fun addTags(registries: HolderLookup.Provider) {
		tags.clear()

		ModBlocks.blocks.forEach { [block, data] ->
			data.blockTags.forEach {
				tags.getOrPut(it) { mutableSetOf() }.add(block.key)
			}
		}

		tags.forEach { [tag, blockKeys] ->
			builder(tag)
				.add(*blockKeys.map { ResourceKey.create(Registries.BLOCK, it) }.toTypedArray())
				.setReplace(false)

		}
	}
}