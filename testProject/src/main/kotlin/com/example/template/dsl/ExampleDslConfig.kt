package com.example.template.dsl

import com.teamresourceful.resourcefulconfigkt.api.ConfigKt

object ExampleDslConfig : ConfigKt("example_dsl") {

    override val name = Literal("Example Dsl")

    val listString by list<String>(listOf("mrrp", "meow", "haiii"))

    val listObject by list<DslObject> {
        this.factory = { index ->
            DslObject(index * 10)
        }
    }

}