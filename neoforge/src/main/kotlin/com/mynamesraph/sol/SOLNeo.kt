package com.mynamesraph.sol

import com.mynamesraph.sol.registry.NeoCreativeTabs
import com.mynamesraph.sol.registry.NeoItems
import com.mynamesraph.sol.registry.NeoLootModifiers
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod

@Mod(Constants.MOD_ID)
class SOLNeo(eventBus: IEventBus, modContainer: ModContainer) {
    init {
        SOLCommon.init()
        NeoItems.register(eventBus)
        NeoCreativeTabs.register(eventBus)
        NeoLootModifiers.register(eventBus)
    }
}