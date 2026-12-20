package gay.amethyst.the_glow.worldgen

import gay.amethyst.the_glow.TheGlow
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.BlockTags
import net.minecraft.tags.TimelineTags
import net.minecraft.util.ARGB
import net.minecraft.util.valueproviders.ConstantInt
import net.minecraft.world.attribute.EnvironmentAttribute
import net.minecraft.world.attribute.EnvironmentAttributeMap
import net.minecraft.world.attribute.EnvironmentAttributes
import net.minecraft.world.clock.WorldClocks
import net.minecraft.world.level.CardinalLighting
import net.minecraft.world.level.biome.Biomes
import net.minecraft.world.level.biome.FixedBiomeSource
import net.minecraft.world.level.dimension.DimensionType
import net.minecraft.world.level.dimension.LevelStem
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings
import java.util.Optional

object ModDimensions {
	val THE_GLOW_KEY = ResourceKey.create(Registries.LEVEL_STEM, TheGlow.id("the_glow"))
	val THE_GLOW_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION, TheGlow.id("the_glow"))
	val THE_GLOW_TYPE = ResourceKey.create(Registries.DIMENSION_TYPE, TheGlow.id("the_glow_type"))

	fun bootstrapType(context: BootstrapContext<DimensionType>) {
		val timelines = context.lookup(Registries.TIMELINE)
		val clocks = context.lookup(Registries.WORLD_CLOCK)
		val blocks = context.lookup(Registries.BLOCK)

		context.register(THE_GLOW_TYPE, DimensionType(
			false,
			true,
			false,
			false,
			1.0,
			0,
			256,
			256,
			blocks.getOrThrow(BlockTags.INFINIBURN_OVERWORLD),
			.3f,
			DimensionType.MonsterSettings(ConstantInt.of(0), 0),
			DimensionType.Skybox.OVERWORLD,
			CardinalLighting.Type.DEFAULT,
			EnvironmentAttributeMap.builder()
				.set(EnvironmentAttributes.AMBIENT_LIGHT_COLOR, ARGB.vector3fFromRGB24(0xffe3ea))
				.set(EnvironmentAttributes.SKY_COLOR, ARGB.vector3fFromRGB24(0xd2a1ff))
				.build(),
			timelines.getOrThrow(TimelineTags.UNIVERSAL),
			Optional.of(clocks.getOrThrow(WorldClocks.OVERWORLD))
		))
	}

	fun bootstrapStem(context: BootstrapContext<LevelStem>) {
		val biomeRegistry = context.lookup(Registries.BIOME)
		val dimTypes = context.lookup(Registries.DIMENSION_TYPE)
		val noiseGenSettings = context.lookup(Registries.NOISE_SETTINGS)

		val chunkGenerator = NoiseBasedChunkGenerator(
			FixedBiomeSource(biomeRegistry.getOrThrow(Biomes.CHERRY_GROVE)),
			noiseGenSettings.getOrThrow(NoiseGeneratorSettings.FLOATING_ISLANDS)
		)

		val stem = LevelStem(dimTypes.getOrThrow(THE_GLOW_TYPE), chunkGenerator)

		context.register(THE_GLOW_KEY, stem)
	}
}