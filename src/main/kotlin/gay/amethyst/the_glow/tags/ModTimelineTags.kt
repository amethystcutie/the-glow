package gay.amethyst.the_glow.tags

import gay.amethyst.the_glow.TheGlow
import net.minecraft.core.registries.Registries
import net.minecraft.tags.TagKey

object ModTimelineTags {
	val IN_THE_GLOW = TagKey.create(Registries.TIMELINE, TheGlow.id("in_the_glow"))
}