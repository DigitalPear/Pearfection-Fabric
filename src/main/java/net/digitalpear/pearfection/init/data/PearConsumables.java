package net.digitalpear.pearfection.init.data;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.List;

public class PearConsumables {

    public static final Consumable LAMPEAR = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.GLOWING, 5 * 20)
                    )
            )).build()
            ;

    public static final Consumable COPPER_LAMPEAR = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    List.of(
                            new MobEffectInstance(MobEffects.GLOWING, 40 * 20),
                            new MobEffectInstance(MobEffects.HASTE, 120 * 20, 3),
                            new MobEffectInstance(MobEffects.LUCK, 600 * 20)
                    )
            )).build()
            ;
}
