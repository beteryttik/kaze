package com.klyzz1x.kaze.modules.kill;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;

public class KillEffectTentacles extends KillEffect {
    public KillEffectTentacles(String desc) { super("Kill Effect: Tentacles", desc); }

    @Override
    protected void play(MinecraftClient client, LivingEntity target) {
        var pos = target.getPos();
        for (int i = 0; i < 8; i++) {
            double a = Math.PI * 2 * i / 8;
            client.world.addParticle(ParticleTypes.SQUID_INK,
                pos.x + Math.cos(a) * 0.6, pos.y, pos.z + Math.sin(a) * 0.6,
                0, 0.3, 0);
        }
        burst(client, pos, ParticleTypes.SQUID_INK, 40, 1.5);
        sound(client, pos, SoundEvents.ENTITY_GUARDIAN_ATTACK, 1.0f);
    }
}
