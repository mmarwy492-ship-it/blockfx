package com.example.blockfx;

import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.joml.Vector3f;

/** ธีมเอฟเฟกต์ทั้งหมด เปลี่ยนด้วย /blockfx theme <ชื่อ> */
public enum FxTheme {
    RAINBOW("rainbow", ParticleTypes.END_ROD, ParticleTypes.GLOW, ParticleTypes.FIREWORK, true,
            SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME),
    GALAXY("galaxy", ParticleTypes.END_ROD, ParticleTypes.PORTAL, ParticleTypes.ENCHANT, false,
            SoundEvents.BLOCK_AMETHYST_CLUSTER_BREAK),
    SAKURA("sakura", ParticleTypes.CHERRY_LEAVES, ParticleTypes.END_ROD, ParticleTypes.HEART, false,
            SoundEvents.BLOCK_CHERRY_LEAVES_BREAK),
    FIRE("fire", ParticleTypes.FLAME, ParticleTypes.LAVA, ParticleTypes.SMALL_FLAME, false,
            SoundEvents.ITEM_FIRECHARGE_USE),
    ICE("ice", ParticleTypes.SNOWFLAKE, ParticleTypes.END_ROD, ParticleTypes.WHITE_ASH, false,
            SoundEvents.BLOCK_GLASS_BREAK),
    SOUL("soul", ParticleTypes.SOUL_FIRE_FLAME, ParticleTypes.SOUL, ParticleTypes.SCULK_SOUL, false,
            SoundEvents.PARTICLE_SOUL_ESCAPE);

    public final String id;
    public final ParticleEffect primary;
    public final ParticleEffect secondary;
    public final ParticleEffect accent;
    public final boolean rainbow;
    public final SoundEvent sound;

    FxTheme(String id, ParticleEffect primary, ParticleEffect secondary, ParticleEffect accent,
            boolean rainbow, SoundEvent sound) {
        this.id = id;
        this.primary = primary;
        this.secondary = secondary;
        this.accent = accent;
        this.rainbow = rainbow;
        this.sound = sound;
    }

    /** เลือกอนุภาคสำหรับวงแหวน (ธีมรุ้งจะสุ่มสีสเปกตรัม) */
    public ParticleEffect ringParticle(Random r) {
        if (rainbow) {
            int rgb = MathHelper.hsvToRgb(r.nextFloat(), 0.75f, 1.0f);
            return new DustParticleEffect(new Vector3f(
                    ((rgb >> 16) & 255) / 255f, ((rgb >> 8) & 255) / 255f, (rgb & 255) / 255f), 1.3f);
        }
        return r.nextInt(3) == 0 ? secondary : primary;
    }

    public static FxTheme byName(String name) {
        for (FxTheme t : values()) if (t.id.equalsIgnoreCase(name)) return t;
        return null;
    }
}
