package net.digitalpear.pearfection.client;

import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TexturedModel;

public class PearTexturedModels {
    public static final TexturedModel.Provider LAMPEAR = TexturedModel.createDefault(TextureMapping::defaultTexture, PearModelTemplates.LAMPEAR);
    public static final TexturedModel.Provider LAMPEAR_HANGING = TexturedModel.createDefault(TextureMapping::defaultTexture, PearModelTemplates.LAMPEAR_HANGING);

}
