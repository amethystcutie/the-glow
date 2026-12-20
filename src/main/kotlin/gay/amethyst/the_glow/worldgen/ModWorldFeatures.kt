package gay.amethyst.the_glow.worldgen

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.blocks.ModBlocks
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BlockStateProviders
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.util.valueproviders.ConstantInt
import net.minecraft.util.valueproviders.UniformInt
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.TreeFeature
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer

object ModWorldFeatures {
	val KYANITE_VEIN_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("kyanite_vein"))

	val RED_NEON_TREE_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("red_neon_tree"))
	val ORANGE_NEON_TREE_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("orange_neon_tree"))
	val YELLOW_NEON_TREE_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("yellow_neon_tree"))
	val GREEN_NEON_TREE_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("green_neon_tree"))
	val BLUE_NEON_TREE_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("blue_neon_tree"))
	val PURPLE_NEON_TREE_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("purple_neon_tree"))

	fun configure(context: BootstrapContext<Feature>) {
		makeNeonTree(RED_NEON_TREE_KEY, ModBlocks.RED_NEON, context)
		makeNeonTree(ORANGE_NEON_TREE_KEY, ModBlocks.ORANGE_NEON, context)
		makeNeonTree(YELLOW_NEON_TREE_KEY, ModBlocks.YELLOW_NEON, context)
		makeNeonTree(GREEN_NEON_TREE_KEY, ModBlocks.GREEN_NEON, context)
		makeNeonTree(BLUE_NEON_TREE_KEY, ModBlocks.BLUE_NEON, context)
		makeNeonTree(PURPLE_NEON_TREE_KEY, ModBlocks.PURPLE_NEON, context)
	}

	fun makeNeonTree(key: ResourceKey<Feature>, leaf: Block, context: BootstrapContext<Feature>) = context.register(
		key, TreeFeature.Builder(
			BlockStateProvider.of(ModBlocks.NEON_LOG),
			ForkingTrunkPlacer(4, 3, 4),
			BlockStateProvider.of(leaf),
			FancyFoliagePlacer(
				UniformInt.of(2, 3),
				ConstantInt(3),
				4
			),

			TwoLayersFeatureSize(0, 0, 0),
			context.lookup(Registries.BLOCK_STATE_PROVIDER).getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE)
		).build()
	)
}