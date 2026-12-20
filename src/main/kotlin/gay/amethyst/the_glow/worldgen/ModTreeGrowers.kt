package gay.amethyst.the_glow.worldgen

import net.minecraft.util.random.WeightedList
import net.minecraft.world.level.block.grower.TreeGrower

object ModTreeGrowers {
	val RED_NEON_TREE = TreeGrower(
		WeightedList.of(ModWorldFeatures.RED_NEON_TREE_KEY),
		WeightedList.of(),
		WeightedList.of(),
		ModWorldFeatures.RED_NEON_TREE_KEY
	)
	val ORANGE_NEON_TREE = TreeGrower(
		WeightedList.of(ModWorldFeatures.ORANGE_NEON_TREE_KEY),
		WeightedList.of(),
		WeightedList.of(),
		ModWorldFeatures.ORANGE_NEON_TREE_KEY
	)
	val YELLOW_NEON_TREE = TreeGrower(
		WeightedList.of(ModWorldFeatures.YELLOW_NEON_TREE_KEY),
		WeightedList.of(),
		WeightedList.of(),
		ModWorldFeatures.YELLOW_NEON_TREE_KEY
	)
	val GREEN_NEON_TREE = TreeGrower(
		WeightedList.of(ModWorldFeatures.GREEN_NEON_TREE_KEY),
		WeightedList.of(),
		WeightedList.of(),
		ModWorldFeatures.GREEN_NEON_TREE_KEY
	)
	val BLUE_NEON_TREE = TreeGrower(
		WeightedList.of(ModWorldFeatures.BLUE_NEON_TREE_KEY),
		WeightedList.of(),
		WeightedList.of(),
		ModWorldFeatures.BLUE_NEON_TREE_KEY
	)
	val PURPLE_NEON_TREE = TreeGrower(
		WeightedList.of(ModWorldFeatures.PURPLE_NEON_TREE_KEY),
		WeightedList.of(),
		WeightedList.of(),
		ModWorldFeatures.PURPLE_NEON_TREE_KEY
	)

}