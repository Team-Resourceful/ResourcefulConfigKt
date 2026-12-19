package com.example.template.parsed

import com.teamresourceful.resourcefulconfig.api.annotations.*
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigOption.Slider
import com.teamresourceful.resourcefulconfig.api.types.entries.Observable
import com.teamresourceful.resourcefulconfig.api.types.info.ListEntryInfoProvider
import com.teamresourceful.resourcefulconfig.api.types.info.Translatable
import net.minecraft.network.chat.Component

enum class TestEnum : Translatable {
    RED,
    GREEN,
    BLUE,
    YELLOW,
    ORANGE,
    WHITE,
    ;

    override fun getTranslationKey(): String? {
        return name.lowercase()
    }
}

@ConfigObject
class DemoListEntry : ListEntryInfoProvider {
    @ConfigEntry(id = "name")
    var name: String = "default"

    @ConfigEntry(id = "formatting")
    @ConfigOption.Select(value = "WHITE")
    var formatting: Array<TestEnum> = arrayOf(TestEnum.WHITE)

    @ConfigEntry(id = "threshold")
    @ConfigOption.Range(min = 0.0, max = 100.0)
    @Slider
    var threshold: Int = 50

    @ConfigEntry(id = "enabled")
    var enabled: Boolean = true

    override fun getTitle(index: Int): Component {
        return Component.literal("$name ($threshold%)")
    }

    override fun getDescription(index: Int): Component {
        return Component.literal("Category: $name, Formattings: ${formatting.joinToString()} Enabled: $enabled")
    }
}

@ConfigInfo(
    title = "Example Config",
    description = "This is an example config for the Example Mod.",
)
@Config("example")
object ExampleParsedConfig {

    @ConfigEntry(id = "example")
    @Comment("This is an example config entry.")
    val example: Observable<Boolean> = Observable.of(true)

    @ConfigEntry(id = "example_select")
    @ConfigOption.Select(value = "WHITE")
    var example_select: TestEnum = TestEnum.WHITE

    @ConfigEntry(id = "list_string")
    val list: MutableList<String> = mutableListOf("meow", "mrrp")

    @ConfigEntry(id = "list_object")
    val list_object: MutableList<DemoListEntry> = mutableListOf()


    init {
        example.addListener { old, new ->
            println("Example config entry changed from $old to $new.")
        }
    }
}