package gay.amethyst.the_glow.client.datagen

import gay.amethyst.the_glow.items.ModItems
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.minecraft.client.data.models.BlockModelGenerators
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ModelTemplates

class ModModelProvider(output: FabricPackOutput): FabricModelProvider(output) {
	override fun generateBlockStateModels(blockModelGenerators: BlockModelGenerators) {

	}

	override fun generateItemModels(itemModelGenerators: ItemModelGenerators) {
		ModItems.items.forEach { [item, data] ->
			when (data.model) {
				ModItems.ItemModel.ITEM -> itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM)
				ModItems.ItemModel.HANDHELD -> itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM)
				ModItems.ItemModel.NONE -> {}
			}
		}
	}
}