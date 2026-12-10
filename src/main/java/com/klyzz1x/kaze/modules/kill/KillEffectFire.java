package com.klyzz1x.kaze.modules.kill;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;

public class KillEffectFire extends KillEffect {
    public KillEffectFire(String desc) { super("Kill Effect: Fire", desc); }

    @Override
    protected void play(MinecraftClient client, LivingEntity target) {
        var pos = target.getPos();
        burst(client, pos, ParticleTypes.FLAME, 60, 1.6);
        burst(client, pos, ParticleTypes.LAVA, 8, 1.0);
        sound(client, pos, SoundEvents.ENTITY_BLAZE_SHOOT, 0.8f);
    }
}
