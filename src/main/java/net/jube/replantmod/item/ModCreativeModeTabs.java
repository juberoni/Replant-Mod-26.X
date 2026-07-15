package net.jube.replantmod.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.jube.replantmod.ReplantMod;
import net.jube.replantmod.enchantment.ModEnchantments;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ModCreativeModeTabs {
    public static final CreativeModeTab REPLANTMOD_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(ReplantMod.MOD_ID, "replantmod_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(Items.ENCHANTED_BOOK))
                    .title(Component.translatable("creativemodetab.replantmod.replantmod_items"))
                    .displayItems((parameters, output) -> {


                        //REPLANT BOOKS
                        ItemStack replantBook1 = new ItemStack(Items.ENCHANTED_BOOK);
                        replantBook1.enchant(
                                parameters.holders()
                                        .lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(ModEnchantments.REPLANT),
                                1
                        );
                        output.accept(replantBook1);

                        ItemStack replantBook2 = new ItemStack(Items.ENCHANTED_BOOK);
                        replantBook2.enchant(
                                parameters.holders()
                                        .lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(ModEnchantments.REPLANT),
                                2
                        );
                        output.accept(replantBook2);

                        ItemStack replantBook3 = new ItemStack(Items.ENCHANTED_BOOK);
                        replantBook3.enchant(
                                parameters.holders()
                                        .lookupOrThrow(Registries.ENCHANTMENT)
                                        .getOrThrow(ModEnchantments.REPLANT),
                                3
                        );
                        output.accept(replantBook3);
                    })
                    .build()
    );


    public static void registerModCreativeModeTabs() {
        ReplantMod.LOGGER.info("Registering Creative Mode Tabs for " + ReplantMod.MOD_ID);
    }
}

