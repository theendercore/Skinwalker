package com.theendercore.skinwalker.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.authlib.GameProfile;
import com.theendercore.skinwalker.client.SkinwalkerClient;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AbstractClientPlayer.class)
public abstract class AbstractClientPlayerMixin extends Player {

    public AbstractClientPlayerMixin(Level level, BlockPos blockPos, float f, GameProfile gameProfile) {
        super(level, blockPos, f, gameProfile);
    }

    @Shadow
    protected abstract @Nullable PlayerInfo getPlayerInfo();

    @ModifyReturnValue(method = "getSkin", at = @At("RETURN"))
    PlayerSkin run(PlayerSkin original) {
        var profile = getGameProfile();
        var info = getPlayerInfo();
        if (info != null) {
            profile = info.getProfile();
        }
        return SkinwalkerClient.seeIfSkinHasBeenStolen(profile, original);
    }

}
