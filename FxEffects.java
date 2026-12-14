package com.example.blockfx;

import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class FxEffects {
    private FxEffects() {}

    /** วงแหวนที่ขยายออกจากจุดศูนย์กลาง (count=0 => dx,dy,dz เป็นความเร็ว) */
    private static void ring(ServerWorld w, Vec3d c, FxTheme t, double speed, int points, boolean vertical, double tilt) {
        for (int i = 0; i < points; i++) {
            double a = Math.PI * 2 * i / points;
            double x = Math.cos(a), s = Math.sin(a);
            double vx = x, vy = 0.02, vz = s;
            if (vertical) {
                vy = s;
                vz = s * tilt;
                vx = x;
            }
            w.spawnParticles(t.ringParticle(w.random), c.x, c.y, c.z, 0, vx, vy, vz, speed);
        }
    }

    public static void blockBreak(ServerWorld w, BlockPos pos, BlockState state, FxTheme t) {
        Vec3d c = Vec3d.ofCenter(pos);
        // เศษบล็อกสีตามบล็อกที่ขุด
        w.spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK, state),
                c.x, c.y, c.z, 30, 0.35, 0.35, 0.35, 0.15);
        // ประกายตามธีม
        w.spawnParticles(t.primary, c.x, c.y, c.z, 16, 0.3, 0.3, 0.3, 0.08);
        w.spawnParticles(t.accent, c.x, c.y + 0.2, c.z, 8, 0.4, 0.4, 0.4, 0.05);
        // วงแหวนซ้อนกันสามชั้น
        ring(w, c, t, 0.28, 40, false, 0);
        ring(w, c, t, 0.14, 26, false, 0);
        ring(w, c, t, 0.20, 32, true, 0.5);
        w.playSound(null, pos, t.sound, SoundCategory.BLOCKS, 0.55f, 0.9f + w.random.nextFloat() * 0.5f);
    }

    public static void hit(ServerWorld w, LivingEntity e, FxTheme t) {
        Vec3d c = e.getPos().add(0, e.getHeight() / 2.0, 0);
        w.spawnParticles(ParticleTypes.CRIT, c.x, c.y, c.z, 14, 0.3, 0.3, 0.3, 0.35);
        w.spawnParticles(ParticleTypes.ENCHANTED_HIT, c.x, c.y, c.z, 10, 0.3, 0.3, 0.3, 0.2);
        w.spawnParticles(t.primary, c.x, c.y, c.z, 12, 0.25, 0.25, 0.25, 0.1);
        ring(w, c, t, 0.30, 36, false, 0);
        // เกลียวพุ่งขึ้นรอบตัวเป้าหมาย
        double h = Math.max(e.getHeight(), 0.8);
        for (int i = 0; i < 24; i++) {
            double a = i * 0.55;
            double px = e.getX() + Math.cos(a) * 0.65;
            double pz = e.getZ() + Math.sin(a) * 0.65;
            double py = e.getY() + (i / 24.0) * h;
            w.spawnParticles(t.ringParticle(w.random), px, py, pz, 1, 0, 0, 0, 0);
        }
        w.playSound(null, e.getBlockPos(), t.sound, SoundCategory.PLAYERS, 0.45f, 1.3f + w.random.nextFloat() * 0.4f);
    }
}
