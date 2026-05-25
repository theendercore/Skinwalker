package com.theendercore.skinwalker.client.config

import com.theendercore.skinwalker.client.SkinwalkerClient.MODID
import com.theendercore.skinwalker.client.SkinwalkerClient.id
import com.theendercore.skinwalker.client.SkinwalkerClient.mc
import me.fzzyhmstrs.fzzy_config.annotations.Action
import me.fzzyhmstrs.fzzy_config.annotations.RequiresAction
import me.fzzyhmstrs.fzzy_config.config.Config
import me.fzzyhmstrs.fzzy_config.util.Translatable
import me.fzzyhmstrs.fzzy_config.util.Walkable
import me.fzzyhmstrs.fzzy_config.validation.collection.ValidatedMap
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedAny
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedString
import net.minecraft.client.resources.PlayerSkin
import net.minecraft.resources.ResourceLocation

@Suppress("unused")
class SkinwalkerConfig : Config(id(MODID)) {

    @JvmField
    @RequiresAction(Action.RELOAD_RESOURCES)
    @Translatable.Prefix("A Map of Username / UUID to SkinData")
    var skinMap = ValidatedMap.Builder<String, SkinData>()
        .keyHandler(ValidatedString())
        .valueHandler(ValidatedAny(SkinData()))
        .build()

    data class SkinData(
        @Translatable.Desc("If set to \"skinwalker:empty\" will fallback to existing skin")
        var playerTexture: ResourceLocation,
        @Translatable.Desc("If set to \"skinwalker:empty\" will override equipped cape texture with nothing")
        var capeTexture: ResourceLocation,
        @Translatable.Desc("If set to \"skinwalker:empty\" will override equipped elytra texture with nothing")
        var elytraTexture: ResourceLocation,
        var model: PlayerSkin.Model,
    ) : Walkable {

        constructor() : this(SKINS.random(), EMPTY, EMPTY, PlayerSkin.Model.WIDE)

        fun toSkin(original: ResourceLocation, secure: Boolean): PlayerSkin {
            return PlayerSkin(
                if (playerTexture == EMPTY) original else playerTexture.withSuffix(".png"),
                null,
                if (capeTexture == EMPTY) null else capeTexture,
                if (elytraTexture == EMPTY) null else elytraTexture,
                model,
                secure
            )
        }

    }

    companion object {

        val EMPTY = id("empty")

        val SKINS = listOf(
            mc("textures/entity/player/wide/alex"),
            mc("textures/entity/player/wide/ari"),
            mc("textures/entity/player/wide/efe"),
            mc("textures/entity/player/wide/kai"),
            mc("textures/entity/player/wide/makena"),
            mc("textures/entity/player/wide/noor"),
            mc("textures/entity/player/wide/steve"),
            mc("textures/entity/player/wide/sunny"),
            mc("textures/entity/player/wide/zuri"),
        )

    }
}