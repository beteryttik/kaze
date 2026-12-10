package com.klyzz1x.kaze.modules.kill;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;

public class KillEffectLightning extends KillEffect {
    public KillEffectLightning(String desc) { super("Kill Effect: Lightning", desc); }

    @Override
    protected void play(MinecraftClient client, LivingEntity target) {
        var pos = target.getPos();
        burst(client, pos, ParticleTypes.ELECTRIC_SPARK, 60, 1.5);
        burst(client, pos, ParticleTypes.WAX_OFF, 15, 1.0);
        sound(client, pos, SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, 1.4f);
    }
}
