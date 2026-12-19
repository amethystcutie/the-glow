package gay.amethyst.the_glow.worldgen

import gay.amethyst.the_glow.TheGlow
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.BlockTags
import net.minecraft.tags.TimelineTags
import net.minecraft.util.valueproviders.ConstantInt
import net.minecraft.world.attribute.EnvironmentAttributeMap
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
			false,
			false,
			false, Double.MIN_VALUE,
			0,
			256,
			256,
			blocks.getOrThrow(BlockTags.INFINIBURN_OVERWORLD),
			1f,
			DimensionType.MonsterSettings(ConstantInt.of(0), 0),
			DimensionType.Skybox.OVERWORLD,
			CardinalLighting.Type.DEFAULT,
			EnvironmentAttributeMap.builder()
				.build(),
			timelines.getOrThrow(TimelineTags.IN_OVERWORLD), Optional.of(clocks.getOrThrow(WorldClocks.OVERWORLD))
		))
	}

	fun bootstrapStem(context: BootstrapContext<LevelStem>) {
		val biomeRegistry = context.lookup(Registries.BIOME)
		val dimTypes = context.lookup(Registries.DIMENSION_TYPE)
		val noiseGenSettings = context.lookup(Registries.NOISE_SETTINGS)

		val chunkGenerator = NoiseBasedChunkGenerator(
			FixedBiomeSource(biomeRegistry.getOrThrow(Biomes.CHERRY_GROVE)),
			noiseGenSettings.getOrThrow(NoiseGeneratorSettings.NETHER)
		)

		val stem = LevelStem(dimTypes.getOrThrow(ModDimensions.THE_GLOW_TYPE), chunkGenerator)

		context.register(THE_GLOW_KEY, stem)
	}
}