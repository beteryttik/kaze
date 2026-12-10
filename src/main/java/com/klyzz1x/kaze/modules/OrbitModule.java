package com.klyzz1x.kaze.modules;

import com.klyzz1x.kaze.core.Category;
import com.klyzz1x.kaze.core.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;

/** Орбиты: кольцо частиц вокруг игрока, цвет настраивается в теме. */
public class OrbitModule extends Module {
    private double angle = 0;

    public OrbitModule(String desc) { super("Orbits", desc, Category.VISUALS); }

    @Override
    public void tick(MinecraftClient client) {
        if (client.player == null || client.world == null) return;
        angle += Math.PI / 30; // скорость вращения
        double r = 1.2;
        Vec3d base = client.player.getPos();
        for (int i = 0; i < 6; i++) {
            double a = angle + Math.PI * 2 * i / 6;
            client.world.addParticle(ParticleTypes.END_ROD,
                base.x + Math.cos(a) * r, base.y + 1.0, base.z + Math.sin(a) * r,
                0, 0.01, 0);
        }
    }
    @Override public boolean isImplemented() { return true; }
}
