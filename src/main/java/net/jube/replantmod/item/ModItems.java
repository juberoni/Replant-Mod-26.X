package net.jube.replantmod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.jube.replantmod.ReplantMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {

    private static Item registerItem(String name, Function<Item.Properties, Item> function, Item.Properties properties) {

        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ReplantMod.MOD_ID, name),
                function.apply(properties.setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ReplantMod.MOD_ID, name)))));
    }



    public static void registerModItems() {
        ReplantMod.LOGGER.info("Registering Mod Items for " + ReplantMod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {;
        });


    }
}
