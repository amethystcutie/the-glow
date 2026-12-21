package gay.amethyst.the_glow.items

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.fluids.ModFluids
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.TextColor
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.TagKey
import net.minecraft.world.item.*

object ModItems {
	val THE_GLOW_TAB_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), TheGlow.id("creative_tab"))
	val THE_GLOW_TAB = FabricCreativeModeTab.builder()
		.icon { ItemStack(RAW_KYANITE) }
		.title(Component.translatable("creativeTab.the_glow").withColor(TextColor.LIGHT_PURPLE))
		.build()

	val items = mutableMapOf<Item, ItemData>()
	private val tabRegistry = mutableMapOf<ResourceKey<CreativeModeTab>, MutableList<Item>>()

	// . ݁✨ ۶ৎ ݁˖❄️. ݁ ~items here~ =^. .^= .🎀˚❆ .˚
	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	val RAW_KYANITE = register("raw_kyanite").addToTab(CreativeModeTabs.INGREDIENTS).tag("c:raw_materials")
	val KYANITE = register("kyanite").addToTab(CreativeModeTabs.INGREDIENTS)

	val SHIMMER_BUCKET = register(
		"shimmer_bucket",
		{ BucketItem(ModFluids.SHIMMER, it) },
		Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)
	).addToTab(CreativeModeTabs.TOOLS_AND_UTILITIES).tag("c:buckets")

	// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~

	fun register(
		id: String, factory: (Item.Properties) -> Item = ::Item, props: Item.Properties = Item.Properties()
	): Item {
		val key = createId(id)
		val item = factory(props.setId(key))
		Registry.register(BuiltInRegistries.ITEM, key, item)
		items[item] = ItemData(id)
		return item
	}

	fun register(id: String, props: Item.Properties = Item.Properties()) = register(id, ::Item, props)

	val Item.id get() = BuiltInRegistries.ITEM.getKey(this)
	val Item.key get() = ResourceKey.create(Registries.ITEM, id)

	fun createId(id: String) = ResourceKey.create(Registries.ITEM, TheGlow.id(id))

	fun Item.addToTab(tab: ResourceKey<CreativeModeTab>, alsoModTab: Boolean = true) = this.also {
		tabRegistry.getOrPut(tab) { mutableListOf() }.add(this)
		if (alsoModTab) {
			tabRegistry.getOrPut(THE_GLOW_TAB_KEY) { mutableListOf() }.add(this)
		}
	}

	fun init() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, THE_GLOW_TAB_KEY, THE_GLOW_TAB)

		tabRegistry.forEach { [key, items] ->
			CreativeModeTabEvents.modifyOutputEvent(key).register { tab -> items.forEach { item -> tab.accept(item) } }
		}
	}

	fun Item.set(data: ItemData.() -> Unit) = this.also { items[this]?.data() }

	fun Item.tag(vararg tags: TagKey<Item>) = this.also { items[this]?.tags?.addAll(tags) }
	fun Item.tag(vararg tags: String) =
		this.tag(*tags.map { TagKey.create(Registries.ITEM, Identifier.parse(it)) }.toTypedArray())

	data class ItemData(val id: String) {
		var name: String? = null
		var model: ItemModel = ItemModel.ITEM
		val tags = mutableListOf<TagKey<Item>>()
	}

	enum class ItemModel {
		ITEM, HANDHELD, NONE
	}
}