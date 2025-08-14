package com.mynamesraph.sol.registry

import com.mynamesraph.sol.Constants
import com.mynamesraph.sol.registry.data.item.ISOLItem
import com.mynamesraph.sol.registry.data.item.SOLSimpleItem
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item

object FabricItems {

    fun register(solItem: ISOLItem): Item {

        val location = ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, solItem.name)

        val resourceKey = ResourceKey.create(Registries.ITEM,location)

        val item = when (solItem) {
            is SOLSimpleItem -> {
                solItem.factory(solItem.properties.get().setId(resourceKey))
            }
            else -> {
                throw UnsupportedOperationException("Item with factory of ${solItem.factory} cannot be registered!")
            }
        }

        Registry.register(BuiltInRegistries.ITEM, resourceKey, item)

        return item
    }


    val map = enumValues<SOLItems>().associateWith { register(it.item) }
}