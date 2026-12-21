package gay.amethyst.the_glow.datagen

import gay.amethyst.the_glow.TheGlow
import gay.amethyst.the_glow.blocks.Drop
import gay.amethyst.the_glow.blocks.ModBlocks
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider
import net.minecraft.core.Holder
import net.minecraft.core.HolderLookup
import net.minecraft.tags.BlockTags
import net.minecraft.world.item.Items
import net.minecraft.world.item.enchantment.Enchantments
import net.minecraft.world.level.ItemLike
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.storage.loot.entries.LootItem
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider
import java.util.concurrent.CompletableFuture

class ModBlockLootTableProvider(packOutput: FabricPackOutput,
                                registriesFuture: CompletableFuture<HolderLookup.Provider>
) : FabricBlockLootSubProvider(packOutput, registriesFuture) {
	override fun generate() {
		ModBlocks.blocks.forEach { [block, data] ->
			TheGlow.LOGGER.info("Generating loot for block=$block drops=${data.drops}")
			when (data.drops) {
				is Drop.DropItem -> dropOther(block, (data.drops as Drop.DropItem).item)
				is Drop.DropLootTable -> add(block, (data.drops as Drop.DropLootTable).table)
				Drop.DropNothing -> return@forEach
				is Drop.DropOre -> add(block, dropOre(block, (data.drops as Drop.DropOre).dropItem, (data.drops as Drop.DropOre).count))
				Drop.DropSelf -> {
					if (block.asItem() == Items.AIR) return@forEach
					dropSelf(block)
				}
				Drop.DropWithSilkTouch -> dropWhenSilkTouch(block)
			}
		}
	}

	fun dropOre(oreBlock: Block, dropItem: ItemLike, count: Holder<ContextIntProvider>) =
		createSilkTouchDispatchTable(
			oreBlock,
			this.applyExplosionDecay(
				oreBlock, LootItem.lootTableItem(dropItem)
					.apply(SetItemCountFunction.setCount(count))
					.apply(ApplyBonusCount.addOreBonusCount(enchantments.getOrThrow(Enchantments.FORTUNE)))
			)
		)
}