package net.jube.replantmod.enchantment;

import net.jube.replantmod.ReplantMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModEnchantments {

    public static final ResourceKey<Enchantment> REPLANT = registerKey("replant");

    public static final String MOD_ID = "replantmod";

    private static ResourceKey<Enchantment> registerKey(String id) {
        return ResourceKey.create(Registries.ENCHANTMENT, Identifier.fromNamespaceAndPath(ReplantMod.MOD_ID, id));

    }
}
