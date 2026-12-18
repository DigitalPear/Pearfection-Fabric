package net.digitalpear.pearfection.client;


import net.digitalpear.pearfection.Pearfection;
import net.digitalpear.pearfection.init.PearParticleTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;

@Environment(EnvType.CLIENT)
public class PearfectionClient implements ClientModInitializer {
    public static final ModelLayerLocation CALLERY_BOAT = register("boat/callery");
    public static final ModelLayerLocation CALLERY_CHEST_BOAT = register("chest_boat/callery");

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(CALLERY_BOAT, BoatModel::createBoatModel);
        ModelLayerRegistry.registerModelLayer(CALLERY_CHEST_BOAT, BoatModel::createChestBoatModel);

        ParticleProviderRegistry.getInstance().register(PearParticleTypes.CALLERY_FLOWER, FallingLeavesParticle.CherryProvider::new);
        ParticleProviderRegistry.getInstance().register(PearParticleTypes.CALLERY_LEAF, FallingLeavesParticle.CherryProvider::new);

        PearEntityRenderers.bootstrap((WritableRegistry<EntityRendererProvider<?>>) BuiltInClientRegistries.ENTITY_RENDERER);
    }

    private static ModelLayerLocation register(final String model) {
        return register(model, "main");
    }

    private static ModelLayerLocation register(final String model, final String layer) {
        return createLocation(model, layer);

    }
    private static ModelLayerLocation createLocation(final String model, final String layer) {
        return new ModelLayerLocation(Pearfection.id(model), layer);
    }
}
