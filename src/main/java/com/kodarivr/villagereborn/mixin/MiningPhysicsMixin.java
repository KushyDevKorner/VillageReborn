package com.kodarivr.villagereborn.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class MiningPhysicsMixin {

    /**
     * Adds subtle positional variation (±15%) to block breaking speed,
     * simulating realistic variation in rock density and fracture lines.
     */
    @Inject(method = "getBlockBreakingSpeed(Lnet/minecraft/block/BlockState;)F",
            at = @At("RETURN"), cancellable = true)
    private void applyMiningVariation(BlockState state, CallbackInfoReturnable<Float> cir) {
        float speed = cir.getReturnValue();
        if (speed <= 1.0f) return; // skip blocks the player can't properly mine

        PlayerEntity self = (PlayerEntity) (Object) this;
        // Derive variation from block position — deterministic per position
        int hash = self.getBlockPos().hashCode();
        float variation = 0.85f + ((hash & 0xFF) / 255.0f) * 0.30f; // 0.85 – 1.15 range
        cir.setReturnValue(speed * variation);
    }
}