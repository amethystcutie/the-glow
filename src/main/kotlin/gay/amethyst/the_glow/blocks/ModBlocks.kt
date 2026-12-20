package gay.amethyst.the_glow.blocks

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.items.ModItems.addToTab
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.references.BlockItemId
import net.minecraft.resources.ResourceKey
import net.minecraft.util.ColorRGBA
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.ColoredFallingBlock
import net.minecraft.world.level.block.state.BlockBehaviour

object ModBlocks {
	val blocks = mutableMapOf<Block, BlockData>()

	// . ݁✨ ۶ৎ ݁˖❄️. ݁ ~blocks here~ =^. .^= .🎀˚❆ .˚
	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	val GLITTER = register("glitter", { props -> ColoredFallingBlock(ColorRGBA(0xE5C2E1), props) }, Blocks.SAND).addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val PEARLSLATE = register("pearlslate", Blocks.STONE).addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val GLITTERING_PEARLSLATE = register("glittering_pearlslate", Blocks.AMETHYST_BLOCK).addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val KYANITE_ORE = register("kyanite_ore", Blocks.IRON_ORE).addToTab(CreativeModeTabs.NATURAL_BLOCKS)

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

	fun register(id: String, factory: (BlockBehaviour.Properties) -> Block, copy: BlockBehaviour, itemProps: Item.Properties?) =
		register(id, factory, BlockBehaviour.Properties.ofFullCopy(copy), itemProps)

	fun register(id: String, factory: (BlockBehaviour.Properties) -> Block, copy: BlockBehaviour, createItem: Boolean = true) =
		register(id, factory, BlockBehaviour.Properties.ofFullCopy(copy), createItem)

	fun register(id: String, copy: BlockBehaviour, itemProps: Item.Properties?) =
		register(id, ::Block, copy, itemProps)

	fun register(id: String, copy: BlockBehaviour, createItem: Boolean = true) =
		register(id, ::Block, copy, createItem)

	fun createBlockItemId(id: String) = BlockItemId.create(TheGlow.id(id), TheGlow.id(id))
	fun createBlockId(id: String) = ResourceKey.create(Registries.BLOCK, TheGlow.id(id))

	fun Block.addToTab(tab: ResourceKey<CreativeModeTab>, alsoModTab: Boolean = true) = this.also {
		this.asItem().addToTab(tab, alsoModTab)
	}

	data class BlockData(val id: String) {
		var name: String? = null
		var model: BlockModel = BlockModel.CUBE
	}

	enum class BlockModel {
		CUBE, CUBE_INNER_FACES, CUBE_MIRRORED, COLUMN, COLUMN_HORIZONTAL, CUBE_BOTTOM_TOP,
		CUBE_BOTTOM_TOP_INDENTED, ORIENTABLE_ONLY_TOP, ORIENTABLE, CARPET, MOSSY_CARPET_SIDE,
		FLOWERBED_1, FLOWERBED_2, FLOWERBED_3, FLOWERBED_4, LEAF_LITTER_1, LEAF_LITTER_2,
		LEAF_LITTER_3, LEAF_LITTER_4, GLAZED_TERRACOTTA, CORAL_FAN, ANVIL, LEAVES, LANTERN,
		HANGING_LANTERN, CHAIN, SEAGRASS, COLUMN_ALT, COLUMN_HORIZONTAL_ALT, TOP_BOTTOM_WITH_WALL,
		COLUMN_WITH_WALL
	}
}