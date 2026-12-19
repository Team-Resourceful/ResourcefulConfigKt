package com.example.template

import com.example.template.dsl.ExampleDslConfig
import com.example.template.parsed.ExampleParsedConfig
import com.mojang.brigadier.CommandDispatcher
import com.teamresourceful.resourcefulconfig.api.client.ResourcefulConfigScreen
import com.teamresourceful.resourcefulconfig.api.loader.Configurator
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback
import net.fabricmc.fabric.api.client.command.v2.ClientCommands
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.client.Minecraft
import net.minecraft.commands.CommandBuildContext

object ExampleMod : ClientModInitializer {

    val configurator = Configurator("examplemod")

    override fun onInitializeClient() {
        configurator.register(ExampleParsedConfig::class.java)
        ExampleDslConfig.register(configurator)
        ClientCommandRegistrationCallback.EVENT.register(::onRegisterCommands)
    }

    private fun onRegisterCommands(
        dispatcher: CommandDispatcher<FabricClientCommandSource>,
        buildContext: CommandBuildContext
    ) {
        dispatcher.register(
            ClientCommands.literal("yourcommand").executes { context ->
                println("Hello, world!")
                Minecraft.getInstance().execute {
                    Minecraft.getInstance().gui.setScreen(ResourcefulConfigScreen.getFactory("examplemod").apply(null))
                }
                1
            })
    }
}