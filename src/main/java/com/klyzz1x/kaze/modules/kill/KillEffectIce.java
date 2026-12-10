package com.klyzz1x.kaze.modules.kill;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;

public class KillEffectIce extends KillEffect {
    public KillEffectIce(String desc) { super("Kill Effect: Ice", desc); }

    @Override
    protected void play(MinecraftClient client, LivingEntity target) {
        var pos = target.getPos();
        burst(client, pos, ParticleTypes.SNOWFLAKE, 50, 1.8);
        burst(client, pos, ParticleTypes.CLOUD, 12, 1.4);
        sound(client, pos, SoundEvents.BLOCK_GLASS_BREAK, 0.8f);
    }
}
