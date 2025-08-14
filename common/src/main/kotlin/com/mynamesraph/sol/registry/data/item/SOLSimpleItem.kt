package com.mynamesraph.sol.registry.data.item

import net.minecraft.world.item.Item
import java.util.function.Supplier

data class SOLSimpleItem(
    override val name: String,
    override val properties: Supplier<Item.Properties>,
    private val itemFactory: (Item.Properties) -> Item = ::Item
) : ISOLItem {
    override val factory: (Item.Properties) -> Item = itemFactory
}