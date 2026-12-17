package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class PearParticleTypes {

    public static final SimpleParticleType CALLERY_LEAF = register("callery_leaf", false);
    public static final SimpleParticleType CALLERY_FLOWER = register("callery_flower", false);
    private static SimpleParticleType register(String name, boolean alwaysShow) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Pearfection.id(name), FabricParticleTypes.simple(alwaysShow));
    }
}
