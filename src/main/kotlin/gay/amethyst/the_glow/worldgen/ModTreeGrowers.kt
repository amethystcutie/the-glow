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
}