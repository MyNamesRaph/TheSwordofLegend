package com.mynamesraph.sol


import com.mynamesraph.sol.registry.FabricCreativeTabs
import com.mynamesraph.sol.registry.FabricItems
import com.mynamesraph.sol.registry.SOLItems
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.loot.v3.LootTableEvents
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.storage.loot.LootPool
import net.minecraft.world.level.storage.loot.entries.LootItem
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition


object SOLFabric : ModInitializer {

    override fun onInitialize() {
        SOLCommon.init()

        FabricItems
        FabricCreativeTabs

        LootTableEvents.MODIFY.register { tableKey, tableBuilder,source, registries   ->
            if (source.isBuiltin && tableKey == Blocks.OAK_LEAVES.lootTable.get()) {
                val builder = LootPool.lootPool()
                    .conditionally(LootItemRandomChanceCondition.randomChance(Constants.SWORD_DROP_CHANCE).build())
                    .with(
                        LootItem.lootTableItem(FabricItems.map[SOLItems.OAK_LEGENDARY_SWORD]!!)
                            .build()
                    )
                    .build()
                tableBuilder.pool(builder)
            }

            if (source.isBuiltin && tableKey == Blocks.BIRCH_LEAVES.lootTable.get()) {
                val builder = LootPool.lootPool()
                    .conditionally(LootItemRandomChanceCondition.randomChance(Constants.SWORD_DROP_CHANCE).build())
                    .with(
                        LootItem.lootTableItem(FabricItems.map[SOLItems.BIRCH_LEGENDARY_SWORD]!!)
                            .build()
                    )
                    .build()
                tableBuilder.pool(builder)
            }

            if (source.isBuiltin && tableKey == Blocks.SPRUCE_LEAVES.lootTable.get()) {
                val builder = LootPool.lootPool()
                    .conditionally(LootItemRandomChanceCondition.randomChance(Constants.SWORD_DROP_CHANCE).build())
                    .with(
                        LootItem.lootTableItem(FabricItems.map[SOLItems.SPRUCE_LEGENDARY_SWORD]!!)
                            .build()
                    )
                    .build()
                tableBuilder.pool(builder)
            }

            if (source.isBuiltin && tableKey == Blocks.JUNGLE_LEAVES.lootTable.get()) {
                val builder = LootPool.lootPool()
                    .conditionally(LootItemRandomChanceCondition.randomChance(Constants.SWORD_DROP_CHANCE).build())
                    .with(
                        LootItem.lootTableItem(FabricItems.map[SOLItems.JUNGLE_LEGENDARY_SWORD]!!)
                            .build()
                    )
                    .build()
                tableBuilder.pool(builder)
            }
        }

    }
}