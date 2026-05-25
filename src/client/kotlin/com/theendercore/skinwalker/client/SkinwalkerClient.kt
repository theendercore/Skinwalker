package com.theendercore.skinwalker.client

import me.fzzyhmstrs.fzzy_config.api.ConfigApi
import me.fzzyhmstrs.fzzy_config.api.RegisterType
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import com.theendercore.skinwalker.client.config.SkinwalkerConfig

object SkinwalkerClient {

    const val MODID = "skinwalker"

    @JvmField
    val log: Logger = LoggerFactory.getLogger(MODID)

    @JvmField
    var config = ConfigApi.registerAndLoadConfig(::SkinwalkerConfig, RegisterType.CLIENT)

    fun init() {
        log.info("Stealing your skin!")
    }

}