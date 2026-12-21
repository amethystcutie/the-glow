package gay.amethyst.the_glow.client

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.fluids.ModFluids
import gay.amethyst.the_glow.fluids.ShimmerPortalTracker
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements
import net.minecraft.client.DeltaTracker
import net.minecraft.client.Minecraft
import net.minecraft.client.color.block.BlockTintSources
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.renderer.block.FluidModel
import net.minecraft.client.resources.model.sprite.Material
import net.minecraft.resources.Identifier
import net.minecraft.util.ARGB
import net.minecraft.util.Mth

object TheGlowClient : ClientModInitializer {
	override fun onInitializeClient() {
		FluidRenderingRegistry.register(
			ModFluids.SHIMMER, FluidModel.Unbaked(
				Material(TheGlow.id("block/shimmer_still")),
				Material(TheGlow.id("block/shimmer_flow")),
				Material(Identifier.withDefaultNamespace("block/water_overlay")),
				BlockTintSources.constant(ARGB.color(0.7f,0xDEA3BB))
			)
		)

		HudElementRegistry.attachElementBefore(
			VanillaHudElements.CHAT, TheGlow.id("shimmer_fade"))
		 { graphics ->
			 val partialTick = Minecraft.getInstance().deltaTracker.getGameTimeDeltaPartialTick(false)
			 val player = Minecraft.getInstance().player
			 val ticksSubmerged = ShimmerPortalTracker.ticksSubmerged[player?.uuid] ?: 0

			 if (ticksSubmerged <= 0) return@attachElementBefore

			 val progress = Mth.lerp(partialTick, ticksSubmerged.toFloat(), ticksSubmerged.toFloat() + 1) / 80f

			 graphics.fill(0, 0, graphics.guiWidth(), graphics.guiHeight(), ARGB.color(progress, 0xDEA3BB))
		 }
	}
}