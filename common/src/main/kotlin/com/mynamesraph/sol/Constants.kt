package com.mynamesraph.sol

import org.slf4j.Logger
import org.slf4j.LoggerFactory

object Constants {
    const val MOD_ID = "sword_of_legend"
    const val MOD_NAME = "The Sword of Legend"

    const val SWORD_DROP_CHANCE: Float = 1/8000f

    @JvmStatic // needed so Mixins can access
    val LOG: Logger = LoggerFactory.getLogger(MOD_NAME)
}