package gay.amethyst.the_glow.datagen

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.blocks.ModBlocks
import gay.amethyst.the_glow.items.ModItems
import gay.amethyst.the_glow.items.ModItems.key
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import java.util.concurrent.CompletableFuture

class ModItemTagProvider(output: FabricPackOutput, registriesFuture: CompletableFuture<HolderLookup.Provider>) :
	FabricTagsProvider.ItemTagsProvider(output, registriesFuture) {
	val tags: MutableMap<TagKey<Item>, MutableSet<Identifier>> = mutableMapOf()

	override fun addTags(registries: HolderLookup.Provider) {
		tags.clear()

		ModItems.items.forEach { [item, data] ->
			data.tags.forEach {
				tags.getOrPut(it) { mutableSetOf() }.add(item.key)
			}
		}

		ModBlocks.blocks.forEach { [block, data] ->
			data.itemTags.forEach {
				tags.getOrPut(it) { mutableSetOf() }.add(block.asItem().key)
			}
		}

		tags.forEach { [tag, itemKeys] ->
			builder(tag)
				.add(*itemKeys.map { ResourceKey.create(Registries.ITEM, it) }.toTypedArray())
				.setReplace(false)

		}
	}
}