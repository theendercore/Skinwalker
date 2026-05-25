package com.theendercore.skinwalker.client

import com.mojang.authlib.GameProfile
import com.theendercore.skinwalker.client.config.SkinwalkerConfig
import me.fzzyhmstrs.fzzy_config.api.ConfigApi
import me.fzzyhmstrs.fzzy_config.api.RegisterType
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener
import net.fabricmc.fabric.api.resource.ResourceManagerHelper
import net.minecraft.client.resources.PlayerSkin
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.packs.PackType
import net.minecraft.server.packs.resources.ResourceManager
import net.minecraft.server.packs.resources.ResourceManagerReloadListener
import org.slf4j.Logger
import org.slf4j.LoggerFactory

object SkinwalkerClient {

    const val MODID = "skinwalker"

    @JvmField
    val log: Logger = LoggerFactory.getLogger(MODID)

    @JvmField
    var config = ConfigApi.registerAndLoadConfig(::SkinwalkerConfig, RegisterType.CLIENT)

    var SKIN_CACHE = mutableMapOf<String, PlayerSkin>()

    fun init() {
        log.info("Stealing your skin!")

        ResourceManagerHelper.get(PackType.CLIENT_RESOURCES).registerReloadListener(CacheInvalidator())
    }

    class CacheInvalidator : ResourceManagerReloadListener, IdentifiableResourceReloadListener {

        override fun getFabricId() = id("cache_invalidator")

        override fun onResourceManagerReload(resourceManager: ResourceManager) {
            SKIN_CACHE.clear()
        }

    }

    fun id(path: String): ResourceLocation = ResourceLocation.fromNamespaceAndPath(MODID, path)
    fun mc(path: String): ResourceLocation = ResourceLocation.withDefaultNamespace(path)

    @JvmStatic
    fun seeIfSkinHasBeenStolen(profile: GameProfile, original: PlayerSkin): PlayerSkin {
        val username = profile.name
        val uuid = profile.id.toString()

        val skin = SKIN_CACHE[username] ?: SKIN_CACHE[uuid]
        if (skin != null) return skin

        var data = config.skinMap[username]
        if (data != null) {
            val newSkin = data.toSkin(original.texture(), original.secure())
            SKIN_CACHE[username] = newSkin
            return newSkin
        }

        data = config.skinMap[uuid]
        if (data != null) {
            val newSkin = data.toSkin(original.texture(), original.secure())
            SKIN_CACHE[username] = newSkin
            return newSkin
        }

        return original
    }

}