package gay.amethyst.the_glow.worldgen

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.blocks.ModBlocks
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BlockStateProviders
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.util.valueproviders.ConstantInt
import net.minecraft.world.level.levelgen.feature.Feature
import net.minecraft.world.level.levelgen.feature.TreeFeature
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer

object ModWorldFeatures {
	val KYANITE_VEIN_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("kyanite_vein"))

	val RED_NEON_TREE_KEY = ResourceKey.create(Registries.FEATURE, TheGlow.id("red_neon_tree"))

	fun configure(context: BootstrapContext<Feature>) {
		val redNeonTree = TreeFeature.Builder(
			BlockStateProvider.of(ModBlocks.NEON_LOG), ForkingTrunkPlacer(4, 2, 0),
			BlockStateProvider.of(ModBlocks.RED_NEON), FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),

			TwoLayersFeatureSize(0, 0, 0),
			context.lookup(Registries.BLOCK_STATE_PROVIDER).getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE)
		).build()

		context.register(RED_NEON_TREE_KEY, redNeonTree)
	}
}