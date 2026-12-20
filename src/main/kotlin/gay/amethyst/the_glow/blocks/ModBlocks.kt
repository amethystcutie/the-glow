package gay.amethyst.the_glow.blocks

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.items.ModItems.ItemData
import gay.amethyst.the_glow.items.ModItems.ItemModel
import gay.amethyst.the_glow.items.ModItems.addToTab
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.references.BlockItemId
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour

object ModBlocks {

	// . ݁✨ ۶ৎ ݁˖❄️. ݁ ~blocks here~ =^. .^= .🎀˚❆ .˚
	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	val GLITTER = register("glitter").addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val PEARLSLATE = register("pearlslate").addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val GLITTERING_PEARLSLATE = register("glittering_pearlslate").addToTab(CreativeModeTabs.NATURAL_BLOCKS)
	val KYANITE_ORE = register("kyanite_ore").addToTab(CreativeModeTabs.NATURAL_BLOCKS)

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
			Registry.register(BuiltInRegistries.ITEM, BlockItemId.create(id).item, item)
		} else {
			val key = createBlockId(id)
			block = Registry.register(BuiltInRegistries.BLOCK, key, factory(props.setId(key)))
		}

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

	fun createBlockItemId(id: String) = BlockItemId.create(TheGlow.id(id), TheGlow.id(id))
	fun createBlockId(id: String) = ResourceKey.create(Registries.BLOCK, TheGlow.id(id))

	fun Block.addToTab(tab: ResourceKey<CreativeModeTab>, alsoModTab: Boolean = true) = this.also {
		this.asItem().addToTab(tab, alsoModTab)
	}

}