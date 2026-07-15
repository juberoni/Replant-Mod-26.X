package net.jube.replantmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.jube.replantmod.ReplantMod;
import net.jube.replantmod.enchantment.ModEnchantments;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.concurrent.CompletableFuture;

public class ModEnchantmentProvider extends FabricDynamicRegistryProvider {
    public ModEnchantmentProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        var enchantments = registries.lookupOrThrow(Registries.ENCHANTMENT);
        entries.add(enchantments.getOrThrow(ModEnchantments.REPLANT));
    }

    @Override
    public String getName() {
        return "Enchantments";
    }

    private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
        context.register(key, builder.build(key.identifier()));
    }

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        register(
                context,
                ModEnchantments.REPLANT,
                Enchantment.enchantment(
                        Enchantment.definition(
                                context.lookup(Registries.ITEM)
                                        .getOrThrow(ItemTags.HOES),

                                10, // weight

                                3, // max level

                                Enchantment.dynamicCost(5, 10),

                                Enchantment.dynamicCost(10, 20),

                                2, // anvil cost

                                net.minecraft.world.entity.EquipmentSlotGroup.HAND
                        )
                )
        );
    }
}
