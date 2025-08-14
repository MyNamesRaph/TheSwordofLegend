package com.mynamesraph.sol.registry.data.item

import net.minecraft.world.item.Item
import java.util.function.Supplier

interface ISOLItem {
    val name: String
    val factory: Function<Item>
    val properties: Supplier<Item.Properties>
}