package gay.amethyst.the_glow.worldgen

import com.mojang.datafixers.util.Pair
import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.tags.ModTimelineTags
import net.minecraft.core.Holder
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.BlockTags
import net.minecraft.util.ARGB
import net.minecraft.util.valueproviders.ConstantInt
import net.minecraft.world.attribute.AmbientSounds
import net.minecraft.world.attribute.BackgroundMusic
import net.minecraft.world.attribute.BedRule
import net.minecraft.world.attribute.EnvironmentAttributeMap
import net.minecraft.world.attribute.EnvironmentAttributes
import net.minecraft.world.clock.WorldClocks
import net.minecraft.world.level.CardinalLighting
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.biome.Biomes
import net.minecraft.world.level.biome.Climate
import net.minecraft.world.level.biome.FixedBiomeSource
import net.minecraft.world.level.biome.MultiNoiseBiomeSource
import net.minecraft.world.level.dimension.DimensionType
import net.minecraft.world.level.dimension.LevelStem
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings
import java.util.*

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
			0.1f,
			DimensionType.MonsterSettings(ConstantInt.of(0), 0),
			DimensionType.Skybox.OVERWORLD,
			CardinalLighting.Type.DEFAULT,
			EnvironmentAttributeMap.builder()
				.set(EnvironmentAttributes.AMBIENT_LIGHT_COLOR, ARGB.vector3fFromRGB24(0x10071f))
				.set(EnvironmentAttributes.SKY_COLOR, ARGB.vector3fFromRGB24(0xd2a1ff))
				.set(EnvironmentAttributes.CLOUD_HEIGHT, 123F)
				.set(EnvironmentAttributes.BED_RULE, BedRule.CAN_SLEEP_WHEN_DARK)
				.set(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, false)
				.set(EnvironmentAttributes.NETHER_PORTAL_SPAWNS_PIGLINS, false)
				.set(EnvironmentAttributes.AMBIENT_SOUNDS, AmbientSounds.EMPTY)
				.set(EnvironmentAttributes.BACKGROUND_MUSIC, BackgroundMusic.OVERWORLD)
				.build(),
			timelines.getOrThrow(ModTimelineTags.IN_THE_GLOW),
			Optional.of(clocks.getOrThrow(WorldClocks.OVERWORLD))
		))
	}

	fun bootstrapStem(context: BootstrapContext<LevelStem>) {
		val biomeRegistry = context.lookup(Registries.BIOME)
		val dimTypes = context.lookup(Registries.DIMENSION_TYPE)
		val noiseGenSettings = context.lookup(Registries.NOISE_SETTINGS)

		val chunkGenerator = NoiseBasedChunkGenerator(
			MultiNoiseBiomeSource.createFromList(Climate.ParameterList(listOf(
				Pair(Climate.parameters(0.8f, 0.1f, 0.2f, 0.3f, 0f, 0f, 0f),
					 biomeRegistry.getOrThrow(Biomes.DESERT)),
				Pair(Climate.parameters(.5f, .2f, 0.7f, .2f, 0f, 0.2f, 0f),
					 biomeRegistry.getOrThrow(Biomes.CHERRY_GROVE)),
				Pair(Climate.parameters(.5f, .7f, 0f, 0f, 0f, 0f, 0f),
					 biomeRegistry.getOrThrow(Biomes.WARM_OCEAN)),
				Pair(Climate.parameters(.5f, .3f, .4f, .5f, 0f, 0f, 0f),
					 biomeRegistry.getOrThrow(Biomes.WINDSWEPT_HILLS)),
			))),
			noiseGenSettings.getOrThrow(NoiseGeneratorSettings.OVERWORLD)
		)

		val stem = LevelStem(dimTypes.getOrThrow(THE_GLOW_TYPE), chunkGenerator)

		context.register(THE_GLOW_KEY, stem)
	}
}