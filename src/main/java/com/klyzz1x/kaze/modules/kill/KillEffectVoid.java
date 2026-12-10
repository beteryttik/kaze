package com.klyzz1x.kaze.modules.kill;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;

public class KillEffectVoid extends KillEffect {
    public KillEffectVoid(String desc) { super("Kill Effect: Void", desc); }

    @Override
    protected void play(MinecraftClient client, LivingEntity target) {
        var pos = target.getPos();
        burst(client, pos, ParticleTypes.PORTAL, 70, 1.2);
        burst(client, pos, ParticleTypes.SMOKE, 20, 1.0);
        sound(client, pos, SoundEvents.PARTICLE_SOUL_ESCAPE, 0.7f);
    }
}
