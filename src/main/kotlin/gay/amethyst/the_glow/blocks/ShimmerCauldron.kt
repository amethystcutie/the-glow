package gay.amethyst.the_glow.blocks

import gay.amethyst.the_glow.items.ModItems
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.cauldron.CauldronInteractions
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.util.Prediction
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.AbstractCauldronBlock
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.shapes.Shapes

class ShimmerCauldron(props: BlockBehaviour.Properties) : AbstractCauldronBlock(props, CauldronInteractions.EMPTY) {
	val SHAPE_INSIDE = Block.column(12.0, 4.0, 15.0)
	val FILLED_SHAPE = Shapes.or(AbstractCauldronBlock.SHAPE, SHAPE_INSIDE)

	override fun isFull(state: BlockState) = true
	override fun getContentHeight(state: BlockState) = 0.9375
	override fun getEntityInsideCollisionShape(
		state: BlockState, level: BlockGetter, pos: BlockPos, entity: Entity
	) = FILLED_SHAPE

	override fun getAnalogOutputSignal(
		state: BlockState, level: Level, pos: BlockPos, direction: Direction
	) = 3

	override fun useItemOn(
		itemStack: ItemStack,
		state: BlockState,
		level: Level,
		pos: BlockPos,
		player: Player,
		hand: InteractionHand,
		hitResult: BlockHitResult
	): InteractionResult {
		if (itemStack.`is`(Items.BUCKET)) {
			if (!level.isClientSide) {
				level.setBlockAndUpdate(pos, Blocks.CAULDRON.defaultBlockState())
				if (!player.abilities.instabuild) {
					itemStack.shrink(1)
					val filledStack = ItemStack(ModItems.SHIMMER_BUCKET)
					if (!player.inventory.add(filledStack)) {
						player.drop(filledStack, false, Prediction.SERVER_ONLY)
					}
				}
				level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1f, 1f)
			}
			return InteractionResult.SUCCESS
		}
		return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult)
	}
}