package net.jube.replantmod.events;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.jube.replantmod.enchantment.ModEnchantments;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class RightClickCropEvents {

    public static void registerModEvents() {

        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {

            if (world.isClientSide()) {
                return InteractionResult.PASS;
            }

            ItemStack stack = player.getItemInHand(hand);

            if (!(stack.getItem() instanceof HoeItem)) {
                return InteractionResult.PASS;
            }

            int level = EnchantmentHelper.getItemEnchantmentLevel(
                    world.registryAccess()
                            .lookupOrThrow(Registries.ENCHANTMENT)
                            .getOrThrow(ModEnchantments.REPLANT),
                    stack
            );

            if (level <= 0) {
                return InteractionResult.PASS;
            }

            BlockPos center = hitResult.getBlockPos();
            BlockState state = world.getBlockState(center);

            if (!(state.getBlock() instanceof CropBlock crop)) {
                return InteractionResult.PASS;
            }

            if (!crop.isMaxAge(state)) {
                return InteractionResult.PASS;
            }

            player.swing(hand, true);

            ServerLevel serverLevel = (ServerLevel) world;


            int range;
            if (level == 1) range = 0;
            else if (level == 2) range = 1;
            else range = 2;

            for (int dx = -range; dx <= range; dx++) {
                for (int dz = -range; dz <= range; dz++) {

                    BlockPos targetPos = center.offset(dx, 0, dz);
                    BlockState targetState = world.getBlockState(targetPos);

                    if (!(targetState.getBlock() instanceof CropBlock targetCrop)) continue;
                    if (!targetCrop.isMaxAge(targetState)) continue;

                    List<ItemStack> drops = Block.getDrops(targetState, serverLevel, targetPos, null);

                    boolean consumedSeed = false;

                    for (ItemStack drop : drops) {
                        if (!consumedSeed && isSeed(drop)) {
                            if (drop.getCount() > 0) {
                                drop.shrink(1);
                                consumedSeed = true;
                            }
                        }
                    }

                    serverLevel.destroyBlock(targetPos, false);

                    for (ItemStack drop : drops) {
                        if (!drop.isEmpty()) {
                            Block.popResource(serverLevel, targetPos, drop);
                        }
                    }

                    if (consumedSeed) {
                        serverLevel.setBlock(
                                targetPos,
                                targetState.getBlock().defaultBlockState(),
                                3
                        );
                    }
                }
            }

            return InteractionResult.SUCCESS;
        });
    }

    private static boolean isSeed(ItemStack stack) {
        return stack.is(Items.WHEAT_SEEDS)
                || stack.is(Items.CARROT)
                || stack.is(Items.POTATO)
                || stack.is(Items.BEETROOT_SEEDS);

    }
}