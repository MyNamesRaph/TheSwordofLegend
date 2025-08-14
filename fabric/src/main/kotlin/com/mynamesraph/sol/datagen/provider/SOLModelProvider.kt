package com.mynamesraph.sol.datagen.provider

import com.mynamesraph.sol.registry.FabricItems
import com.mynamesraph.sol.registry.SOLItems
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput
import net.minecraft.client.data.models.BlockModelGenerators
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ModelTemplates

class SOLModelProvider(output: FabricDataOutput) : FabricModelProvider(output) {
    override fun generateBlockStateModels(generator: BlockModelGenerators) {
        //generator.createTrivialCube(FabricBlocks.map[ChiseledBlocks.CYANIDE_BLOCK]!!)
        //generator.createTrivialCube(FabricBlocks.map[ChiseledBlocks.CYANIDE_BLEND_BLOCK]!!)
    }

    override fun generateItemModels(generator: ItemModelGenerators) {
        simpleItem(SOLItems.OAK_LEGENDARY_SWORD, generator)
        simpleItem(SOLItems.BIRCH_LEGENDARY_SWORD,generator)
        simpleItem(SOLItems.JUNGLE_LEGENDARY_SWORD,generator)
        simpleItem(SOLItems.SPRUCE_LEGENDARY_SWORD,generator)
    }

    private fun simpleItem(item: SOLItems, generator: ItemModelGenerators) {
        generator.generateFlatItem(FabricItems.map[item]!!, ModelTemplates.FLAT_HANDHELD_ITEM)
    }
}