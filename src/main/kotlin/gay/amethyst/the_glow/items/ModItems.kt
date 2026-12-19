package gay.amethyst.the_glow.items

import gay.amethyst.the_glow.TheGlow
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item

object ModItems {
	val items = mutableMapOf<Item, ItemData>()
	private val tabRegistry = mutableMapOf<ResourceKey<CreativeModeTab>, MutableList<Item>>()

	val KYANITE = register("raw_kyanite").addToTab(CreativeModeTabs.INGREDIENTS)

	fun register(id: String, factory: (Item.Properties) -> Item = ::Item, props: Item.Properties = Item.Properties()): Item {
		val key = createId(id)
		val item = factory(props.setId(key))
		Registry.register(BuiltInRegistries.ITEM, key, item)
		items[item] = ItemData(id)
		return item
	}
	fun register(id: String, props: Item.Properties = Item.Properties()) = register(id, ::Item, props)

	val Item.key get() = BuiltInRegistries.ITEM.getKey(this)

	fun createId(id: String) = ResourceKey.create(Registries.ITEM, TheGlow.id(id))

	fun Item.addToTab(tab: ResourceKey<CreativeModeTab>) = this.also {
		tabRegistry.getOrPut(tab) { mutableListOf() }
			.add(this)
	}

	fun init() {
		tabRegistry.forEach { [key, items] ->
			CreativeModeTabEvents.modifyOutputEvent(key)
				.register { tab -> items.forEach { item -> tab.accept(item) } }
		}
	}

	fun Item.set(data: ItemData.() -> Unit) = this.also { items[this]?.data() }

	data class ItemData(val id: String) {
		var name: String? = null
		var model: ItemModel = ItemModel.ITEM
	}

	enum class ItemModel {
		ITEM, HANDHELD, NONE
	}
}