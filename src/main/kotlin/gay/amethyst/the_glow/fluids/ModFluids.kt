package gay.amethyst.the_glow.fluids

import gay.amethyst.the_glow.TheGlow
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.material.FlowingFluid
import net.minecraft.world.level.material.Fluid

object ModFluids {
	val SHIMMER: FlowingFluid = register(
		"shimmer", ShimmerFluid(
			Fluid.Properties.of().bucketItem(ResourceKey.create(Registries.ITEM, TheGlow.id("shimmer_bucket")))
		)
	)

	fun register(id: String, fluid: FlowingFluid) = Registry.register(
		BuiltInRegistries.FLUID, ResourceKey.create(
			Registries.FLUID, TheGlow.id(id)
		), fluid
	)
}