package com.klyzz1x.kaze.modules.kill;

import com.klyzz1x.kaze.core.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** База килл-эффектов: ловит смерть отслеживаемой цели в зоне видимости. */
public abstract class KillEffect extends Module {
    private final Map<UUID, Float> seen = new HashMap<>();

    protected KillEffect(String desc) {
        super(effectName(), desc, Category.COMBAT);
    }

    private static String effectName() { return "Kill Effect"; }
    protected KillEffect(String name, String desc) {
        super(name, desc, Category.COMBAT);
    }

    @Override
    public void tick(MinecraftClient client) {
        if (client.world == null || client.player == null) return;
        for (var e : client.world.getEntities()) {
            if (!(e instanceof LivingEntity le) || le == client.player) continue;
            if (le.squaredDistanceTo(client.player) > 64 * 64) continue;
            float hp = le.getHealth();
            float prev = seen.getOrDefault(le.getUuid(), hp);
            if (prev > 0 && hp <= 0 && le.deathTime <= 1) {
                play(client, le);
            }
            if (hp > 0) seen.put(le.getUuid(), hp);
        }
        // чистим мёртвых
        seen.entrySet().removeIf(en -> client.world.getEntity(en.getKey()) == null);
    }

    protected abstract void play(MinecraftClient client, LivingEntity target);

    protected void burst(MinecraftClient client, Vec3d pos, ParticleEffect particle, int count, double spread) {
        for (int i = 0; i < count; i++) {
            client.world.addParticle(particle,
                pos.x + (client.world.random.nextDouble() - 0.5) * spread,
                pos.y + client.world.random.nextDouble() * 1.8,
                pos.z + (client.world.random.nextDouble() - 0.5) * spread,
                0, 0.05, 0);
        }
    }

    protected void sound(MinecraftClient client, Vec3d pos, SoundEvent event, float pitch) {
        client.getSoundManager().play(net.minecraft.client.sound.PositionedSoundInstance.master(event, pitch));
    }
}
