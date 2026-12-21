package gay.amethyst.the_glow.blocks

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.fluids.ModFluids
import gay.amethyst.the_glow.items.ModItems.addToTab
import gay.amethyst.the_glow.worldgen.ModTreeGrowers
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.references.BlockItemId
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.TagKey
import net.minecraft.util.ColorRGBA
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.*
import net.minecraft.world.level.block.sounds.BlockSoundSets
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.material.MapColor
import net.minecraft.world.level.material.PushReaction

object ModBlocks {
	val blocks = mutableMapOf<Block, BlockData>()

	// . ݁✨ ۶ৎ ݁˖❄️. ݁ ~blocks here~ =^. .^= .🎀˚❆ .˚
	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	val GLITTER =
		register("glitter", { props -> ColoredFallingBlock(ColorRGBA(0xE5C2E1), props) }, Blocks.SAND).addToTab(
			CreativeModeTabs.NATURAL_BLOCKS
		).tag("minecraft:mineable/shovel")
	val PEARLSLATE =
		register("pearlslate", Blocks.STONE).addToTab(CreativeModeTabs.NATURAL_BLOCKS).tag("minecraft:mineable/pickaxe")
	val GLITTERING_PEARLSLATE =
		register("glittering_pearlslate", Blocks.AMETHYST_BLOCK).addToTab(CreativeModeTabs.NATURAL_BLOCKS)
			.tag("minecraft:mineable/pickaxe")
	val KYANITE_ORE = register("kyanite_ore", Blocks.IRON_ORE).addToTab(CreativeModeTabs.NATURAL_BLOCKS)
		.tag("minecraft:mineable/pickaxe", "minecraft:needs_iron_tool")

	val RED_NEON =
		register("red_neon", Blocks.GLOWSTONE).set { translucent = true }.addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val ORANGE_NEON =
		register("orange_neon", Blocks.GLOWSTONE).set { translucent = true }.addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val YELLOW_NEON =
		register("yellow_neon", Blocks.GLOWSTONE).set { translucent = true }.addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val GREEN_NEON =
		register("green_neon", Blocks.GLOWSTONE).set { translucent = true }.addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val BLUE_NEON =
		register("blue_neon", Blocks.GLOWSTONE).set { translucent = true }.addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val PURPLE_NEON =
		register("purple_neon", Blocks.GLOWSTONE).set { translucent = true }.addToTab(CreativeModeTabs.NATURAL_BLOCKS)

	val NEON_LOG = register("neon_log", ::RotatedPillarBlock, Blocks.OAK_LOG).noModel()
		.addToTab(CreativeModeTabs.NATURAL_BLOCKS)
		.tag("minecraft:logs", "minecraft:mineable/axe")
	val NEON_PLANKS = register("neon_planks", Blocks.OAK_PLANKS).noModel()
		.addToTab(CreativeModeTabs.NATURAL_BLOCKS)
		.tagItem("minecraft:planks")
		.tag("minecraft:planks", "minecraft:mineable/axe")

	val RED_NEON_SAPLING = register("red_neon_sapling", { props ->
		SaplingBlock(
			ModTreeGrowers.RED_NEON_TREE,
			props.mapColor(MapColor.PLANT)
				.noCollision()
				.randomTicks()
				.instabreak()
				.sound(BlockSoundSets.GRASS)
				.pushReaction(PushReaction.POPPED)
		)
	}).noModel().addToTab(
		CreativeModeTabs.NATURAL_BLOCKS
	).tag("minecraft:saplings")
	val POTTED_RED_NEON_SAPLING = register("potted_red_neon_sapling", { props ->
		FlowerPotBlock(
			RED_NEON_SAPLING, props.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)
		)
	}, createItem = false).noModel().tag("minecraft:flower_pots")
	val ORANGE_NEON_SAPLING = register("orange_neon_sapling", { props ->
		SaplingBlock(
			ModTreeGrowers.ORANGE_NEON_TREE,
			props.mapColor(MapColor.PLANT)
				.noCollision()
				.randomTicks()
				.instabreak()
				.sound(BlockSoundSets.GRASS)
				.pushReaction(PushReaction.POPPED)
		)
	}).noModel().addToTab(
		CreativeModeTabs.NATURAL_BLOCKS
	).tag("minecraft:saplings")
	val POTTED_ORANGE_NEON_SAPLING = register("potted_orange_neon_sapling", { props ->
		FlowerPotBlock(
			ORANGE_NEON_SAPLING, props.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)
		)
	}, createItem = false).noModel().tag("minecraft:flower_pots")
	val YELLOW_NEON_SAPLING = register("yellow_neon_sapling", { props ->
		SaplingBlock(
			ModTreeGrowers.YELLOW_NEON_TREE,
			props.mapColor(MapColor.PLANT)
				.noCollision()
				.randomTicks()
				.instabreak()
				.sound(BlockSoundSets.GRASS)
				.pushReaction(PushReaction.POPPED)
		)
	}).noModel().addToTab(
		CreativeModeTabs.NATURAL_BLOCKS
	).tag("minecraft:saplings")
	val POTTED_YELLOW_NEON_SAPLING = register("potted_yellow_neon_sapling", { props ->
		FlowerPotBlock(
			YELLOW_NEON_SAPLING, props.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)
		)
	}, createItem = false).noModel().tag("minecraft:flower_pots")
	val GREEN_NEON_SAPLING = register("green_neon_sapling", { props ->
		SaplingBlock(
			ModTreeGrowers.GREEN_NEON_TREE,
			props.mapColor(MapColor.PLANT)
				.noCollision()
				.randomTicks()
				.instabreak()
				.sound(BlockSoundSets.GRASS)
				.pushReaction(PushReaction.POPPED)
		)
	}).noModel().addToTab(
		CreativeModeTabs.NATURAL_BLOCKS
	).tag("minecraft:saplings")
	val POTTED_GREEN_NEON_SAPLING = register("potted_green_neon_sapling", { props ->
		FlowerPotBlock(
			GREEN_NEON_SAPLING, props.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)
		)
	}, createItem = false).noModel().tag("minecraft:flower_pots")
	val BLUE_NEON_SAPLING = register("blue_neon_sapling", { props ->
		SaplingBlock(
			ModTreeGrowers.BLUE_NEON_TREE,
			props.mapColor(MapColor.PLANT)
				.noCollision()
				.randomTicks()
				.instabreak()
				.sound(BlockSoundSets.GRASS)
				.pushReaction(PushReaction.POPPED)
		)
	}).noModel().addToTab(
		CreativeModeTabs.NATURAL_BLOCKS
	).tag("minecraft:saplings")
	val POTTED_BLUE_NEON_SAPLING = register("potted_blue_neon_sapling", { props ->
		FlowerPotBlock(
			BLUE_NEON_SAPLING, props.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)
		)
	}, createItem = false).noModel().tag("minecraft:flower_pots")
	val PURPLE_NEON_SAPLING = register("purple_neon_sapling", { props ->
		SaplingBlock(
			ModTreeGrowers.PURPLE_NEON_TREE,
			props.mapColor(MapColor.PLANT)
				.noCollision()
				.randomTicks()
				.instabreak()
				.sound(BlockSoundSets.GRASS)
				.pushReaction(PushReaction.POPPED)
		)
	}).noModel().addToTab(
		CreativeModeTabs.NATURAL_BLOCKS
	).tag("minecraft:saplings")
	val POTTED_PURPLE_NEON_SAPLING = register("potted_purple_neon_sapling", { props ->
		FlowerPotBlock(
			PURPLE_NEON_SAPLING, props.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)
		)
	}, createItem = false).noModel().tag("minecraft:flower_pots")

	val SHIMMER = register(
		"shimmer", { LiquidBlock(ModFluids.SHIMMER, it) }, BlockBehaviour.Properties.ofFullCopy(
			Blocks.WATER
		)
	)

	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	fun register(
		id: String,
		factory: (BlockBehaviour.Properties) -> Block = ::Block,
		props: BlockBehaviour.Properties = BlockBehaviour.Properties.of(),
		itemProps: Item.Properties?
	): Block {
		val block: Block

		if (itemProps != null) {
			val key = createBlockItemId(id)
			block = Registry.register(BuiltInRegistries.BLOCK, key.block, factory(props.setId(key.block)))

			val item = BlockItem(block, itemProps)
			Registry.register(BuiltInRegistries.ITEM, key.item, item)
		} else {
			val key = createBlockId(id)
			block = Registry.register(BuiltInRegistries.BLOCK, key, factory(props.setId(key)))
		}

		blocks[block] = BlockData(id)
		return block
	}

	fun register(
		id: String,
		factory: (BlockBehaviour.Properties) -> Block = ::Block,
		props: BlockBehaviour.Properties = BlockBehaviour.Properties.of(),
		createItem: Boolean = true
	) = register(
		id, factory, props, if (createItem) Item.Properties().useBlockDescriptionPrefix().setId(
			ResourceKey.create(Registries.ITEM, TheGlow.id(id))
		) else null
	)

	fun register(id: String, props: BlockBehaviour.Properties, itemProps: Item.Properties?) =
		register(id, ::Block, props, itemProps)

	fun register(id: String, props: BlockBehaviour.Properties, createItem: Boolean = true) =
		register(id, ::Block, props, createItem)

	fun register(
		id: String, factory: (BlockBehaviour.Properties) -> Block, copy: BlockBehaviour, itemProps: Item.Properties?
	) = register(id, factory, BlockBehaviour.Properties.ofFullCopy(copy), itemProps)

	fun register(
		id: String, factory: (BlockBehaviour.Properties) -> Block, copy: BlockBehaviour, createItem: Boolean = true
	) = register(id, factory, BlockBehaviour.Properties.ofFullCopy(copy), createItem)

	fun register(id: String, copy: BlockBehaviour, itemProps: Item.Properties?) = register(id, ::Block, copy, itemProps)

	fun register(id: String, copy: BlockBehaviour, createItem: Boolean = true) = register(id, ::Block, copy, createItem)

	fun createBlockItemId(id: String) = BlockItemId.create(TheGlow.id(id), TheGlow.id(id))
	fun createBlockId(id: String) = ResourceKey.create(Registries.BLOCK, TheGlow.id(id))

	fun Block.addToTab(tab: ResourceKey<CreativeModeTab>, alsoModTab: Boolean = true) = this.also {
		this.asItem().addToTab(tab, alsoModTab)
	}

	val Block.key get() = BuiltInRegistries.BLOCK.getKey(this)

	fun Block.set(data: BlockData.() -> Unit) = this.also { blocks[this]?.data() }

	fun Block.noModel() = this.also { blocks[this]?.model = BlockModel.NONE }

	fun Block.tag(vararg tags: TagKey<Block>) = this.also { blocks[this]?.blockTags?.addAll(tags) }
	fun Block.tagItem(vararg tags: TagKey<Item>) = this.also { blocks[this]?.itemTags?.addAll(tags) }

	fun Block.tag(vararg tags: String) =
		this.tag(*tags.map { TagKey.create(Registries.BLOCK, Identifier.parse(it)) }.toTypedArray())

	fun Block.tagItem(vararg tags: String) =
		this.tagItem(*tags.map { TagKey.create(Registries.ITEM, Identifier.parse(it)) }.toTypedArray())

	data class BlockData(val id: String) {
		var name: String? = null
		var modelType: BlockModelType = BlockModelType.TRIVIAL_BLOCK
		var model: BlockModel = BlockModel.CUBE
		var translucent: Boolean = false
		val itemTags: MutableList<TagKey<Item>> = mutableListOf()
		val blockTags: MutableList<TagKey<Block>> = mutableListOf()
	}
}