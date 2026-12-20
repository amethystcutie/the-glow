package gay.amethyst.the_glow.client.datagen

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.blocks.BlockModel
import gay.amethyst.the_glow.blocks.BlockModelType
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
			val model = when (data.model) {
				BlockModel.NONE -> { return@forEach }
				BlockModel.CUBE -> TexturedModel.CUBE
				BlockModel.CUBE_INNER_FACES -> TexturedModel.CUBE_INNER_FACES
				BlockModel.CUBE_MIRRORED -> TexturedModel.CUBE_MIRRORED
				BlockModel.COLUMN -> TexturedModel.COLUMN
				BlockModel.COLUMN_HORIZONTAL -> TexturedModel.COLUMN_HORIZONTAL
				BlockModel.CUBE_BOTTOM_TOP -> TexturedModel.CUBE_BOTTOM_TOP
				BlockModel.CUBE_BOTTOM_TOP_INDENTED -> TexturedModel.CUBE_BOTTOM_TOP_INDENTED
				BlockModel.ORIENTABLE_ONLY_TOP -> TexturedModel.ORIENTABLE_ONLY_TOP
				BlockModel.ORIENTABLE -> TexturedModel.ORIENTABLE
				BlockModel.CARPET -> TexturedModel.CARPET
				BlockModel.MOSSY_CARPET_SIDE -> TexturedModel.MOSSY_CARPET_SIDE
				BlockModel.FLOWERBED_1 -> TexturedModel.FLOWERBED_1
				BlockModel.FLOWERBED_2 -> TexturedModel.FLOWERBED_2
				BlockModel.FLOWERBED_3 -> TexturedModel.FLOWERBED_3
				BlockModel.FLOWERBED_4 -> TexturedModel.FLOWERBED_4
				BlockModel.LEAF_LITTER_1 -> TexturedModel.LEAF_LITTER_1
				BlockModel.LEAF_LITTER_2 -> TexturedModel.LEAF_LITTER_2
				BlockModel.LEAF_LITTER_3 -> TexturedModel.LEAF_LITTER_3
				BlockModel.LEAF_LITTER_4 -> TexturedModel.LEAF_LITTER_4
				BlockModel.GLAZED_TERRACOTTA -> TexturedModel.GLAZED_TERRACOTTA
				BlockModel.CORAL_FAN -> TexturedModel.CORAL_FAN
				BlockModel.ANVIL -> TexturedModel.ANVIL
				BlockModel.LEAVES -> TexturedModel.LEAVES
				BlockModel.LANTERN -> TexturedModel.LANTERN
				BlockModel.HANGING_LANTERN -> TexturedModel.HANGING_LANTERN
				BlockModel.CHAIN -> TexturedModel.CHAIN
				BlockModel.SEAGRASS -> TexturedModel.SEAGRASS
				BlockModel.COLUMN_ALT -> TexturedModel.COLUMN_ALT
				BlockModel.COLUMN_HORIZONTAL_ALT -> TexturedModel.COLUMN_HORIZONTAL_ALT
				BlockModel.TOP_BOTTOM_WITH_WALL -> TexturedModel.TOP_BOTTOM_WITH_WALL
				BlockModel.COLUMN_WITH_WALL -> TexturedModel.COLUMN_WITH_WALL
			}

			if (data.translucent) {
				model.updateTexture { it.forceAllTranslucent() }
			}

			when (data.modelType) {
				BlockModelType.ACTIVE_RAIL -> blockModelGenerators.createActiveRail(block)
				BlockModelType.AIR_LIKE_BLOCK -> blockModelGenerators.createAirLikeBlock(block, block.asItem())
				BlockModelType.ANVIL -> blockModelGenerators.createAnvil(block)
				BlockModelType.AXIS_ALIGNED_PILLAR_BLOCK -> blockModelGenerators.createAxisAlignedPillarBlock(block, model)
//				BlockModelType.AXIS_ALIGNED_PILLAR_BLOCK_CUSTOM_MODEL -> blockModelGenerators.createAxisAlignedPillarBlockCustomModel(block)
				BlockModelType.AZALEA -> blockModelGenerators.createAzalea(block)
//				BlockModelType.BANNER -> blockModelGenerators.createBanner()
//				BlockModelType.BARS -> blockModelGenerators.createBars(block)
				BlockModelType.BARS_AND_ITEM -> blockModelGenerators.createBarsAndItem(block)
//				BlockModelType.BED -> blockModelGenerators.createBed()
//				BlockModelType.BEE_NEST -> blockModelGenerators.createBeeNest(block)
				BlockModelType.BRUSHABLE_BLOCK -> blockModelGenerators.createBrushableBlock(block)
//				BlockModelType.CAMPFIRES -> blockModelGenerators.createCampfires(block)
//				BlockModelType.CANDLE_AND_CANDLE_CAKE -> blockModelGenerators.createCandleAndCandleCake(block)
//				BlockModelType.CHEST -> blockModelGenerators.createChest(block)
//				BlockModelType.COLORED_BLOCK_WITH_RANDOM_ROTATIONS -> blockModelGenerators.createColoredBlockWithRandomRotations(block)
//				BlockModelType.COLORED_BLOCK_WITH_STATE_ROTATIONS -> blockModelGenerators.createColoredBlockWithStateRotations(block)
				BlockModelType.COMMAND_BLOCK -> blockModelGenerators.createCommandBlock(block)
				BlockModelType.COPPER_BULB -> blockModelGenerators.createCopperBulb(block)
//				BlockModelType.COPPER_CHAIN -> blockModelGenerators.createCopperChain(block)
//				BlockModelType.COPPER_CHAIN_ITEM -> blockModelGenerators.createCopperChainItem(block)
//				BlockModelType.COPPER_GOLEM_STATUE -> blockModelGenerators.createCopperGolemStatue(block)
//				BlockModelType.COPPER_LANTERN -> blockModelGenerators.createCopperLantern(block)
//				BlockModelType.CORAL -> blockModelGenerators.createCoral(block)
//				BlockModelType.CORAL_FANS -> blockModelGenerators.createCoralFans(block)
				BlockModelType.CRACKING_ICE -> blockModelGenerators.createCrackingIce(block)
//				BlockModelType.CRAFTING_TABLE_LIKE -> blockModelGenerators.createCraftingTableLike(block)
				BlockModelType.CREAKING_HEART -> blockModelGenerators.createCreakingHeart(block)
//				BlockModelType.CREAKING_HEART_MODEL -> blockModelGenerators.createCreakingHeartModel(block)
//				BlockModelType.CROP_BLOCK -> blockModelGenerators.createCropBlock(block)
//				BlockModelType.CROSS_BLOCK -> blockModelGenerators.createCrossBlock(block)
//				BlockModelType.CROSS_BLOCK_WITH_DEFAULT_ITEM -> blockModelGenerators.createCrossBlockWithDefaultItem(block)
				BlockModelType.CRYSTAL_CLUSTER -> blockModelGenerators.createCrystalCluster(block)
				BlockModelType.DISPENSER_BLOCK -> blockModelGenerators.createDispenserBlock(block)
				BlockModelType.DOOR -> blockModelGenerators.createDoor(block)
//				BlockModelType.DOUBLE_BLOCK -> blockModelGenerators.createDoubleBlock(block)
//				BlockModelType.DOUBLE_PLANT -> blockModelGenerators.createDoublePlant(block)
//				BlockModelType.DOUBLE_PLANT_WITH_DEFAULT_ITEM -> blockModelGenerators.createDoublePlantWithDefaultItem(block)
//				BlockModelType.DOUBLE_SLAB -> blockModelGenerators.createDoubleSlab(block)
//				BlockModelType.FARMLAND -> blockModelGenerators.createFarmland(block)
				BlockModelType.FLOOR_FIRE_MODELS -> blockModelGenerators.createFloorFireModels(block)
				BlockModelType.FLOWER_BED -> blockModelGenerators.createFlowerBed(block)
//				BlockModelType.FULL_AND_CARPET_BLOCKS -> blockModelGenerators.createFullAndCarpetBlocks(block)
				BlockModelType.FURNACE -> blockModelGenerators.createFurnace(block, model)
//				BlockModelType.GLASS_BLOCKS -> blockModelGenerators.createGlassBlocks(block)
//				BlockModelType.GRASS_LIKE_BLOCK -> blockModelGenerators.createGrassLikeBlock(block)
//				BlockModelType.GROWING_PLANT -> blockModelGenerators.createGrowingPlant(block)
				BlockModelType.HANGING_MOSS -> blockModelGenerators.createHangingMoss(block)
//				BlockModelType.HEAD -> blockModelGenerators.createHead(block)
				BlockModelType.HORIZONTALLY_ROTATED_BLOCK -> blockModelGenerators.createHorizontallyRotatedBlock(block, model)
				BlockModelType.LANTERN -> blockModelGenerators.createLantern(block)
				BlockModelType.LEAF_LITTER -> blockModelGenerators.createLeafLitter(block)
//				BlockModelType.LIGHTNING_ROD -> blockModelGenerators.createLightningRod(block)
				BlockModelType.MOSSY_CARPET -> blockModelGenerators.createMossyCarpet(block)
				BlockModelType.MULTIFACE -> blockModelGenerators.createMultiface(block)
				BlockModelType.MULTIFACE_BLOCK_STATES -> blockModelGenerators.createMultifaceBlockStates(block)
				BlockModelType.MUSHROOM_BLOCK -> blockModelGenerators.createMushroomBlock(block)
//				BlockModelType.NETHER_ROOTS -> blockModelGenerators.createNetherRoots(block)
				BlockModelType.NON_TEMPLATE_HORIZONTAL_BLOCK -> blockModelGenerators.createNonTemplateHorizontalBlock(block)
				BlockModelType.NON_TEMPLATE_MODEL_BLOCK -> blockModelGenerators.createNonTemplateModelBlock(block)
//				BlockModelType.NORMAL_TORCH -> blockModelGenerators.createNormalTorch(block)
				BlockModelType.NYLIUM_BLOCK -> blockModelGenerators.createNyliumBlock(block)
				BlockModelType.ORIENTABLE_TRAPDOOR -> blockModelGenerators.createOrientableTrapdoor(block)
				BlockModelType.PARTICLE_ONLY_BLOCK -> blockModelGenerators.createParticleOnlyBlock(block)
//				BlockModelType.PARTICLE_ONLY_BLOCK_MODEL -> blockModelGenerators.createParticleOnlyBlockModel(block)
				BlockModelType.PASSIVE_RAIL -> blockModelGenerators.createPassiveRail(block)
//				BlockModelType.PISTON_VARIANT -> blockModelGenerators.createPistonVariant(block)
//				BlockModelType.PLANT -> blockModelGenerators.createPlant(block)
//				BlockModelType.PLANT_WITH_DEFAULT_ITEM -> blockModelGenerators.createPlantWithDefaultItem(block)
				BlockModelType.POTTED_AZALEA -> blockModelGenerators.createPottedAzalea(block)
//				BlockModelType.PUMPKIN_VARIANT -> blockModelGenerators.createPumpkinVariant(block)
				BlockModelType.ROTATABLE_COLUMN -> blockModelGenerators.createRotatableColumn(block)
				BlockModelType.ROTATED_MIRRORED_VARIANT_BLOCK -> blockModelGenerators.createRotatedMirroredVariantBlock(block)
//				BlockModelType.ROTATED_PILLAR_WITH_HORIZONTAL_VARIANT -> blockModelGenerators.createRotatedPillarWithHorizontalVariant(block)
				BlockModelType.ROTATED_VARIANT_BLOCK -> blockModelGenerators.createRotatedVariantBlock(block)
//				BlockModelType.SEGMENTED_BLOCK -> blockModelGenerators.createSegmentedBlock(block)
				BlockModelType.SHELF -> blockModelGenerators.createShelf(block, block)
//				BlockModelType.SHULKER_BOX -> blockModelGenerators.createShulkerBox(block)
				BlockModelType.SIDE_FIRE_MODELS -> blockModelGenerators.createSideFireModels(block)
				BlockModelType.SPELEOTHEM -> blockModelGenerators.createSpeleothem(block)
//				BlockModelType.SPELEOTHEM_VARIANT -> blockModelGenerators.createSpeleothemVariant(block)
//				BlockModelType.STEMS -> blockModelGenerators.createStems(block)
//				BlockModelType.SUFFIXED_VARIANT -> blockModelGenerators.createSuffixedVariant(block)
				BlockModelType.TINTED_DOUBLE_PLANT -> blockModelGenerators.createTintedDoublePlant(block)
//				BlockModelType.TINTED_LEAVES -> blockModelGenerators.createTintedLeaves(block, model)
				BlockModelType.TOP_FIRE_MODELS -> blockModelGenerators.createTopFireModels(block)
				BlockModelType.TRAPDOOR -> blockModelGenerators.createTrapdoor(block)
				BlockModelType.TRIVIAL_BLOCK -> blockModelGenerators.createTrivialBlock(block, model)
				BlockModelType.TRIVIAL_CUBE -> blockModelGenerators.createTrivialCube(block)
//				BlockModelType.TWO_LAYERED_ITEM_MODEL -> blockModelGenerators.createTwoLayeredItemModel(block)
//				BlockModelType.WEIGHTED_PRESSURE_PLATE -> blockModelGenerators.createWeightedPressurePlate(block)
				else -> { TheGlow.LOGGER.warn("Block model type for ${data.modelType} is not implemented!") }
			}
		}

		// . ݁✨ ۶ৎ ݁˖❄️. ݁ ~custom blocks~ =^. .^= .🎀˚❆ .˚
		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

		blockModelGenerators.createPlantWithDefaultItem(ModBlocks.RED_NEON_SAPLING, ModBlocks.POTTED_RED_NEON_SAPLING,
														BlockModelGenerators.PlantType.NOT_TINTED)
		blockModelGenerators.createPlantWithDefaultItem(ModBlocks.ORANGE_NEON_SAPLING, ModBlocks.POTTED_ORANGE_NEON_SAPLING,
														BlockModelGenerators.PlantType.NOT_TINTED)
		blockModelGenerators.createPlantWithDefaultItem(ModBlocks.YELLOW_NEON_SAPLING, ModBlocks.POTTED_YELLOW_NEON_SAPLING,
														BlockModelGenerators.PlantType.NOT_TINTED)
		blockModelGenerators.createPlantWithDefaultItem(ModBlocks.GREEN_NEON_SAPLING, ModBlocks.POTTED_GREEN_NEON_SAPLING,
														BlockModelGenerators.PlantType.NOT_TINTED)
		blockModelGenerators.createPlantWithDefaultItem(ModBlocks.BLUE_NEON_SAPLING, ModBlocks.POTTED_BLUE_NEON_SAPLING,
														BlockModelGenerators.PlantType.NOT_TINTED)
		blockModelGenerators.createPlantWithDefaultItem(ModBlocks.PURPLE_NEON_SAPLING, ModBlocks.POTTED_PURPLE_NEON_SAPLING,
														BlockModelGenerators.PlantType.NOT_TINTED)


		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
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