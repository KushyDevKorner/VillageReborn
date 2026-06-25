package com.kodarivr.villagereborn;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.block.BlockState;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;

public class ModGameplay {

    private static final ThreadLocal<Boolean> BREAKING = ThreadLocal.withInitial(() -> false);
    private static final Map<UUID, Long> GREETING_COOLDOWN = new HashMap<>();
    private static final int GREETING_COOLDOWN_TICKS = 600;

    public static void initialize() {
        registerTreeFelling();
        registerVeinMining();
        registerVillagerGreetings();
    }

    // ── Tree felling ──────────────────────────────────────────────────────
    private static void registerTreeFelling() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, be) -> {
            if (BREAKING.get()) return;
            if (!(world instanceof ServerWorld sw)) return;
            if (!state.isIn(BlockTags.LOGS)) return;
            if (!player.getMainHandStack().isIn(ItemTags.AXES)) return;

            // Only fell if the player is not sneaking
            if (player.isSneaking()) return;

            Set<BlockPos> logs = findConnected(sw, pos, state, BlockTags.LOGS, 64);
            if (logs.isEmpty()) return;

            BREAKING.set(true);
            try {
                for (BlockPos logPos : logs) {
                    sw.breakBlock(logPos, true, player);
                    // slight durability cost per log broken
                    player.getMainHandStack().damage(1, player, player.getPreferredEquipmentSlot(player.getMainHandStack()));
                    if (player.getMainHandStack().isEmpty()) break;
                }
            } finally {
                BREAKING.set(false);
            }
        });
    }

    // ── Vein mining ───────────────────────────────────────────────────────
    private static void registerVeinMining() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, be) -> {
            if (BREAKING.get()) return;
            if (!(world instanceof ServerWorld sw)) return;
            if (!state.isIn(BlockTags.ORES)) return;
            if (!player.getMainHandStack().isIn(ItemTags.PICKAXES)) return;
            if (!player.isSneaking()) return; // require sneak for vein mine

            Set<BlockPos> veins = findConnectedByBlock(sw, pos, state, 16);
            if (veins.isEmpty()) return;

            BREAKING.set(true);
            try {
                for (BlockPos orePos : veins) {
                    sw.breakBlock(orePos, true, player);
                    player.getMainHandStack().damage(1, player, player.getPreferredEquipmentSlot(player.getMainHandStack()));
                    if (player.getMainHandStack().isEmpty()) break;
                }
                sw.playSound(null, pos, SoundEvents.BLOCK_STONE_BREAK, SoundCategory.BLOCKS, 1.0f, 1.0f);
            } finally {
                BREAKING.set(false);
            }
        });
    }

    // ── Villager greetings ────────────────────────────────────────────────
    private static void registerVillagerGreetings() {
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClient || hand != Hand.MAIN_HAND) return ActionResult.PASS;
            if (!(entity instanceof VillagerEntity villager)) return ActionResult.PASS;

            UUID key = player.getUuid();
            long now = world.getTime();
            long last = GREETING_COOLDOWN.getOrDefault(key, 0L);

            if (now - last > GREETING_COOLDOWN_TICKS) {
                GREETING_COOLDOWN.put(key, now);
                String professionPath = villager.getVillagerData().profession().getIdAsString();
                String profession = professionPath.contains(":") ? professionPath.split(":")[1] : professionPath;
                player.sendMessage(
                        Text.translatable("villagereborn.villager.greeting." + profession,
                                player.getName()),
                        true);
            }
            return ActionResult.PASS;
        });
    }

    // ── BFS helpers ───────────────────────────────────────────────────────
    private static Set<BlockPos> findConnected(ServerWorld world, BlockPos start,
                                                BlockState startState,
                                                net.minecraft.registry.tag.TagKey<net.minecraft.block.Block> tag,
                                                int maxBlocks) {
        Set<BlockPos> visited = new HashSet<>();
        Queue<BlockPos> queue = new ArrayDeque<>();
        queue.add(start);
        visited.add(start);
        while (!queue.isEmpty() && visited.size() < maxBlocks) {
            BlockPos cur = queue.poll();
            for (BlockPos neighbor : getNeighbors(cur)) {
                if (!visited.contains(neighbor) && world.getBlockState(neighbor).isIn(tag)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        visited.remove(start);
        return visited;
    }

    private static Set<BlockPos> findConnectedByBlock(ServerWorld world, BlockPos start,
                                                       BlockState startState, int maxBlocks) {
        Set<BlockPos> visited = new HashSet<>();
        Queue<BlockPos> queue = new ArrayDeque<>();
        queue.add(start);
        visited.add(start);
        while (!queue.isEmpty() && visited.size() < maxBlocks) {
            BlockPos cur = queue.poll();
            for (BlockPos neighbor : getNeighbors(cur)) {
                if (!visited.contains(neighbor)) {
                    BlockState ns = world.getBlockState(neighbor);
                    if (ns.getBlock() == startState.getBlock()) {
                        visited.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }
        }
        visited.remove(start);
        return visited;
    }

    private static final BlockPos[] NEIGHBOR_OFFSETS = {
            new BlockPos(1,0,0), new BlockPos(-1,0,0),
            new BlockPos(0,1,0), new BlockPos(0,-1,0),
            new BlockPos(0,0,1), new BlockPos(0,0,-1)
    };

    private static Iterable<BlockPos> getNeighbors(BlockPos pos) {
        BlockPos[] result = new BlockPos[6];
        for (int i = 0; i < 6; i++) {
            result[i] = pos.add(NEIGHBOR_OFFSETS[i]);
        }
        return java.util.Arrays.asList(result);
    }
}