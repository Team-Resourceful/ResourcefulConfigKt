package com.example.template.dsl

import com.example.template.parsed.TestEnum
import com.teamresourceful.resourcefulconfig.api.types.info.ListEntryInfoProvider
import com.teamresourceful.resourcefulconfigkt.api.ObjectKt
import net.minecraft.network.chat.Component

class DslObject(defaultThreshold: Int) : ObjectKt(), ListEntryInfoProvider {

    val name by string("default")

    val formatting by select(TestEnum.WHITE)

    val enum by enum(TestEnum.BLUE)

    val threshold by int(defaultThreshold) {
        this.range = 0..100
        this.slider = true
    }

    var enabled by boolean(true)

    override fun getTitle(index: Int): Component {
        return Component.literal("Dsl object #${index + 1} (enabled: $enabled)")
    }

    override fun getDescription(index: Int): Component? {
        return Component.literal("formattings: ${formatting.joinToString()}, enum: $enum, threshold: $threshold")
    }

}