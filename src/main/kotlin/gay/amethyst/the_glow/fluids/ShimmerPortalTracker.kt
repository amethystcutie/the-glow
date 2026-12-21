package gay.amethyst.the_glow.fluids

import gay.amethyst.the_glow.worldgen.ModDimensions
import net.minecraft.core.BlockPos
import net.minecraft.server.level.ServerLevel
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.level.levelgen.Heightmap
import net.minecraft.world.level.portal.TeleportTransition
import net.minecraft.world.phys.Vec3
import java.util.UUID

object ShimmerPortalTracker {
	val ticksSubmerged = mutableMapOf<UUID, Int>()

	fun findSurface(level: ServerLevel, x: Double, z: Double): Vec3 {
		val blockX = x.toInt()
		val blockZ = z.toInt()

		val chunk = level.getChunk(blockX shr 4, blockZ shr 4)
		val topY = chunk.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, blockX and 15, blockZ and 15)

		val safeY = topY.coerceIn(level.minY + 1, level.maxY - 2)
		return Vec3(blockX + .5, safeY.toDouble(), blockZ + .5)
	}

	fun tick(player: ServerPlayer) {
		val eyePos = BlockPos.containing(player.x, player.eyeY, player.z)
		val isSubmerged = player.level().getFluidState(eyePos).`is`(ModFluids.SHIMMER)

		if (isSubmerged) {
			val count = (ticksSubmerged[player.uuid] ?: 0) + 1
			ticksSubmerged[player.uuid] = count

			if (count > 80) {
				val dim = player.level().dimension()
				if (dim == ModDimensions.THE_GLOW_LEVEL_KEY) {
					player.teleport(player.findRespawnPositionAndUseSpawnBlock(
						false, TeleportTransition.PLAY_PORTAL_SOUND
					))
				} else {
					val targetLevel = player.level().server.getLevel(ModDimensions.THE_GLOW_LEVEL_KEY) ?: return
					val surfacePos = findSurface(targetLevel, player.x, player.z)

					player.teleport(TeleportTransition(
						targetLevel,
						surfacePos, Vec3.ZERO,
						player.xRot, player.yRot,
						TeleportTransition.PLAY_PORTAL_SOUND
					))
				}
			}
		} else {
			ticksSubmerged.remove(player.uuid)
		}
	}
}