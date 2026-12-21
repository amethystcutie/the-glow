package gay.amethyst.the_glow.fluids

import gay.amethyst.the_glow.blocks.ModBlocks
import net.fabricmc.fabric.api.block.v1.fluid.FabricFluid
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.particles.ParticleOptions
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.sounds.SoundSource
import net.minecraft.util.RandomSource
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.LevelAccessor
import net.minecraft.world.level.LevelReader
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.LiquidBlock
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.gamerules.GameRules
import net.minecraft.world.level.material.FlowingFluid
import net.minecraft.world.level.material.FluidState
import net.minecraft.world.phys.Vec3
import java.util.Optional

class ShimmerFluid(properties: Properties) : FlowingFluid(properties.drag(.9f)) {
	override fun animateTick(level: Level, pos: BlockPos, state: FluidState, random: RandomSource) {
		if (!state.isSource && !state.isFalling) {
			if (random.nextInt(64) == 0) {
				level.playLocalSound(
					pos.x + 0.5,
					pos.y + 0.5,
					pos.z + 0.5,
					SoundEvents.ICE_BLOCK_AMBIENT,
					SoundSource.AMBIENT,
					random.nextFloat() * 0.25F + 0.05F,
					random.nextFloat() * 0.6F,
					false
				)
			}
		} else if (random.nextInt(10) == 0) {
			level.addParticle(
				ParticleTypes.PORTAL,
				pos.x + random.nextDouble(),
				pos.y + random.nextDouble(),
				pos.z + random.nextDouble(),
				0.0,
				0.0,
				0.0
			)
		}
	}

	override fun getDripParticle() = ParticleTypes.PORTAL

	override fun canConvertToSource(level: ServerLevel) = level.gameRules.get(GameRules.LAVA_SOURCE_CONVERSION)

	override fun beforeDestroyingBlock(level: LevelAccessor, pos: BlockPos, state: BlockState) {
		val blockEntity = if (state.hasBlockEntity()) level.getBlockEntity(pos) else null
		Block.dropResources(state, level, pos, blockEntity)
	}

	override fun getExplosionResistance() = 100f

	override fun getPickupSound() = Optional.of(SoundEvents.AMETHYST_BLOCK_CHIME)

	override fun getSlopeFindDistance(level: LevelReader) = 4

	override fun getDropOff(level: LevelReader) = 3

	override fun canBeReplacedWith(
		state: FluidState, level: BlockGetter, pos: BlockPos, other: FluidState, direction: Direction
	) = direction == Direction.DOWN && !other.`is`(ModFluids.SHIMMER)

	override fun getTickDelay(level: LevelReader) = 8

	override fun handleEntityTravelInFluid(
		entity: LivingEntity,
		input: Vec3,
		baseGravity: Double,
		isFalling: Boolean,
		oldY: Double
	): Boolean {
		FabricFluid.travelLikeInWater(entity, ModFluids.SHIMMER, input, baseGravity, isFalling, oldY)
		return true
	}

	override fun getFallDistanceMultiplier() = 0f

	override fun createLegacyBlock(fluidState: FluidState) =
		ModBlocks.SHIMMER.defaultBlockState().setValue(LiquidBlock.LEVEL, getLegacyLevel(fluidState))
}