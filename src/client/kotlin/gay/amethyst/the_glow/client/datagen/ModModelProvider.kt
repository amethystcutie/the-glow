package gay.amethyst.the_glow.client.datagen

import gay.amethyst.the_glow.blocks.ModBlocks
import gay.amethyst.the_glow.items.ModItems
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.minecraft.client.data.models.BlockModelGenerators
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ModelTemplates
import net.minecraft.client.data.models.model.TexturedModel

class ModModelProvider(output: FabricPackOutput): FabricModelProvider(output) {
	override fun generateBlockStateModels(blockModelGenerators: BlockModelGenerators) {
		ModBlocks.blocks.forEach { [block, data] ->
			blockModelGenerators.createTrivialBlock(block,
			when (data.model) {
				ModBlocks.BlockModel.CUBE -> TexturedModel.CUBE
				ModBlocks.BlockModel.CUBE_INNER_FACES -> TexturedModel.CUBE_INNER_FACES
				ModBlocks.BlockModel.CUBE_MIRRORED -> TexturedModel.CUBE_MIRRORED
				ModBlocks.BlockModel.COLUMN -> TexturedModel.COLUMN
				ModBlocks.BlockModel.COLUMN_HORIZONTAL -> TexturedModel.COLUMN_HORIZONTAL
				ModBlocks.BlockModel.CUBE_BOTTOM_TOP -> TexturedModel.CUBE_BOTTOM_TOP
				ModBlocks.BlockModel.CUBE_BOTTOM_TOP_INDENTED -> TexturedModel.CUBE_BOTTOM_TOP_INDENTED
				ModBlocks.BlockModel.ORIENTABLE_ONLY_TOP -> TexturedModel.ORIENTABLE_ONLY_TOP
				ModBlocks.BlockModel.ORIENTABLE -> TexturedModel.ORIENTABLE
				ModBlocks.BlockModel.CARPET -> TexturedModel.CARPET
				ModBlocks.BlockModel.MOSSY_CARPET_SIDE -> TexturedModel.MOSSY_CARPET_SIDE
				ModBlocks.BlockModel.FLOWERBED_1 -> TexturedModel.FLOWERBED_1
				ModBlocks.BlockModel.FLOWERBED_2 -> TexturedModel.FLOWERBED_2
				ModBlocks.BlockModel.FLOWERBED_3 -> TexturedModel.FLOWERBED_3
				ModBlocks.BlockModel.FLOWERBED_4 -> TexturedModel.FLOWERBED_4
				ModBlocks.BlockModel.LEAF_LITTER_1 -> TexturedModel.LEAF_LITTER_1
				ModBlocks.BlockModel.LEAF_LITTER_2 -> TexturedModel.LEAF_LITTER_2
				ModBlocks.BlockModel.LEAF_LITTER_3 -> TexturedModel.LEAF_LITTER_3
				ModBlocks.BlockModel.LEAF_LITTER_4 -> TexturedModel.LEAF_LITTER_4
				ModBlocks.BlockModel.GLAZED_TERRACOTTA -> TexturedModel.GLAZED_TERRACOTTA
				ModBlocks.BlockModel.CORAL_FAN -> TexturedModel.CORAL_FAN
				ModBlocks.BlockModel.ANVIL -> TexturedModel.ANVIL
				ModBlocks.BlockModel.LEAVES -> TexturedModel.LEAVES
				ModBlocks.BlockModel.LANTERN -> TexturedModel.LANTERN
				ModBlocks.BlockModel.HANGING_LANTERN -> TexturedModel.HANGING_LANTERN
				ModBlocks.BlockModel.CHAIN -> TexturedModel.CHAIN
				ModBlocks.BlockModel.SEAGRASS -> TexturedModel.SEAGRASS
				ModBlocks.BlockModel.COLUMN_ALT -> TexturedModel.COLUMN_ALT
				ModBlocks.BlockModel.COLUMN_HORIZONTAL_ALT -> TexturedModel.COLUMN_HORIZONTAL_ALT
				ModBlocks.BlockModel.TOP_BOTTOM_WITH_WALL -> TexturedModel.TOP_BOTTOM_WITH_WALL
				ModBlocks.BlockModel.COLUMN_WITH_WALL -> TexturedModel.COLUMN_WITH_WALL
			})
		}


	}

	override fun generateItemModels(itemModelGenerators: ItemModelGenerators) {
		ModItems.items.forEach { [item, data] ->
			when (data.model) {
				ModItems.ItemModel.ITEM -> itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_ITEM)
				ModItems.ItemModel.HANDHELD -> itemModelGenerators.generateFlatItem(item, ModelTemplates.FLAT_HANDHELD_ITEM)
				ModItems.ItemModel.NONE -> {}
			}
		}
	}
}