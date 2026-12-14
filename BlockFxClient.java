package com.example.blockfx.client;

import com.example.blockfx.BlockFxMod;
import com.example.blockfx.FxTheme;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

/** เอฟเฟกต์ "ขูด" ขณะกำลังทุบบล็อก (ยังไม่แตก) พุ่งออกจากหน้าบล็อกที่เล็งอยู่ */
public class BlockFxClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!BlockFxMod.enabled) return;
            if (client.player == null || client.world == null || client.interactionManager == null) return;
            if (!client.interactionManager.isBreakingBlock()) return;
            if (!(client.crosshairTarget instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) return;

            BlockState state = client.world.getBlockState(hit.getBlockPos());
            if (state.isAir()) return;

            FxTheme t = BlockFxMod.theme;
            Direction side = hit.getSide();
            Vec3d p = hit.getPos();
            var r = client.world.random;

            for (int i = 0; i < 3; i++) {
                double vx = side.getOffsetX() * 0.12 + (r.nextDouble() - 0.5) * 0.12;
                double vy = side.getOffsetY() * 0.12 + r.nextDouble() * 0.08;
                double vz = side.getOffsetZ() * 0.12 + (r.nextDouble() - 0.5) * 0.12;
                client.world.addParticle(new BlockStateParticleEffect(ParticleTypes.BLOCK, state),
                        p.x, p.y, p.z, vx, vy, vz);
            }
            if (r.nextInt(2) == 0) {
                client.world.addParticle(t.ringParticle(r), p.x, p.y, p.z,
                        side.getOffsetX() * 0.05 + (r.nextDouble() - 0.5) * 0.08,
                        side.getOffsetY() * 0.05 + 0.03,
                        side.getOffsetZ() * 0.05 + (r.nextDouble() - 0.5) * 0.08);
            }
            if (r.nextInt(6) == 0) {
                client.world.addParticle(ParticleTypes.ELECTRIC_SPARK, p.x, p.y, p.z, 0, 0.05, 0);
            }
        });
    }
}
