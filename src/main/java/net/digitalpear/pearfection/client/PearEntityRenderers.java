package net.digitalpear.pearfection.client;

import net.digitalpear.pearfection.init.PearEntityTypes;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.WritableRegistry;

public class PearEntityRenderers {

    public static void bootstrap(final WritableRegistry<EntityRendererProvider<?>> registry) {
        EntityRenderers.register(registry, PearEntityTypes.CALLERY_BOAT, (context) -> new BoatRenderer(context, PearfectionClient.CALLERY_BOAT));
        EntityRenderers.register(registry, PearEntityTypes.CALLERY_CHEST_BOAT, (context) -> new BoatRenderer(context, PearfectionClient.CALLERY_CHEST_BOAT));
    }
}
