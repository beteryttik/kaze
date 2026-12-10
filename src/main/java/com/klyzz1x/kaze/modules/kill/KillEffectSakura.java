package com.klyzz1x.kaze.modules.kill;

import com.klyzz1x.kaze.core.Category;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;

/** Наша фишка: лепестки сакуры — розовые частицы + тихий звон. */
public class KillEffectSakura extends KillEffect {
    public KillEffectSakura(String desc) {
        super("Kill Effect: Sakura", desc);
    }

    @Override
    protected void play(MinecraftClient client, LivingEntity target) {
        var pos = target.getPos();
        // розовые лепестки = cherry leaves (в новых версиях есть ParticleTypes.CHERRY_LEAVES)
        burst(client, pos, ParticleTypes.CHERRY_LEAVES, 40, 2.0);
        burst(client, pos, ParticleTypes.END_ROD, 10, 1.2);
    }
}
