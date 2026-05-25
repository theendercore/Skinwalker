package com.theendercore.skinwalker.datagen

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator
import com.theendercore.skinwalker.client.SkinwalkerClient
import com.theendercore.skinwalker.datagen.assets.EnLangProvider

object SkinwalkerData : DataGeneratorEntrypoint {

    override fun getEffectiveModId(): String = SkinwalkerClient.MODID

    override fun onInitializeDataGenerator(gen: FabricDataGenerator) {
        val pack = gen.createPack()
        // Assets
        pack.addProvider(::EnLangProvider)
    }

}