package gay.amethyst.the_glow

import gay.amethyst.the_glow.blocks.ModBlocks
import gay.amethyst.the_glow.fluids.ModFluids
import gay.amethyst.the_glow.fluids.ShimmerPortalTracker
import gay.amethyst.the_glow.items.ModItems
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents
import net.minecraft.resources.Identifier
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import util.init

object TheGlow : ModInitializer {
	const val MOD_ID: String = "the_glow"

	val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		ModBlocks.init()
		ModItems.init()
		ModFluids.init()

		ServerTickEvents.END_SERVER_TICK.register { server ->
			for (player in server.playerList.players) {
				ShimmerPortalTracker.tick(player)
			}
		}
	}

	fun id(path: String): Identifier
		= Identifier.fromNamespaceAndPath(MOD_ID, path)
}
