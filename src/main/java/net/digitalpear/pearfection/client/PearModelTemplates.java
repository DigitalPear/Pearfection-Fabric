package net.digitalpear.pearfection.client;

import net.digitalpear.pearfection.Pearfection;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public class PearModelTemplates {

    public static final ModelTemplate LAMPEAR = block("template_lampear", TextureSlot.TEXTURE);
    public static final ModelTemplate LAMPEAR_HANGING = block("template_lampear_hanging", TextureSlot.TEXTURE);

    private static ModelTemplate block(String parent, TextureSlot... requiredTextureKeys) {
        return new ModelTemplate(Optional.of(Pearfection.id("block/" + parent)), Optional.empty(), requiredTextureKeys);
    }
    private static ModelTemplate block(Identifier parent, TextureSlot... requiredTextureKeys) {
        return new ModelTemplate(Optional.of(parent.withPrefix("block/")), Optional.empty(), requiredTextureKeys);
    }
}
