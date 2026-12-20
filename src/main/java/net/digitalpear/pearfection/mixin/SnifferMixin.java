package net.digitalpear.pearfection.mixin;

import net.digitalpear.pearfection.Pearfection;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.function.BiConsumer;

@Mixin(Sniffer.class)
public class SnifferMixin {
    @Redirect(method = "dropSeed", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/animal/sniffer/Sniffer;dropFromGiftLootTable(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/resources/ResourceKey;Ljava/util/function/BiConsumer;)Z"))
    private boolean changeSeedBehavior(Sniffer instance, ServerLevel serverLevel, ResourceKey<LootTable> resourceKey, BiConsumer<ServerLevel, ItemStack> biConsumer) {
        ItemStack itemStack = instance.getItemBySlot(EquipmentSlot.BODY);
        LootTable lootTable = serverLevel.getServer().reloadableRegistries().getLootTable(resourceKey);
        LootParams lootParams = new LootParams.Builder(serverLevel).withParameter(LootContextParams.ORIGIN, instance.position()).withParameter(LootContextParams.THIS_ENTITY, instance).withParameter(LootContextParams.TOOL, itemStack).create(LootContextParamSets.SHEARING);
        List<ItemStack> list = lootTable.getRandomItems(lootParams);

        if (itemStack.has(DataComponents.BUNDLE_CONTENTS)) {
            BundleContents contents = itemStack.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
            BundleContents.Mutable mutable = contents.asMutable();
            for (ItemStack drop : list) {
                int insertedCount = mutable.tryInsert(drop);
                int remainderFromDrop = drop.getCount() - insertedCount;
                if (remainderFromDrop == drop.getCount()) {
                    instance.drop(drop, true, Prediction.PREDICTED);
                } else if (remainderFromDrop > 0) {
                    instance.drop(drop.copyWithCount(drop.getCount() - insertedCount), true, Prediction.PREDICTED);
                }
            }
            itemStack.set(DataComponents.BUNDLE_CONTENTS, mutable.toImmutable());
        }
        ItemStack bundle = instance.getItemBySlot(EquipmentSlot.BODY);
        if (bundle.has(DataComponents.BUNDLE_CONTENTS)) {
            BundleContents contents = itemStack.getOrDefault(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY);
            BundleContents.Mutable mutable = contents.asMutable();
            instance.dropFromGiftLootTable(serverLevel, BuiltInLootTables.SNIFFER_DIGGING, (l, drop) -> {
                if (itemStack.has(DataComponents.BUNDLE_CONTENTS)) {
                    int insertedCount = mutable.tryInsert(drop);
                    int remainderFromDrop = drop.getCount() - insertedCount;
                    if (remainderFromDrop == drop.getCount()) {
                        instance.drop(drop, true, Prediction.PREDICTED);
                    } else if (remainderFromDrop > 0) {
                        instance.drop(drop.copyWithCount(drop.getCount() - insertedCount), true, Prediction.PREDICTED);
                    }
                }
            });
        }
        return true;
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void placePouch(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir){
        ItemStack itemStack = player.getItemInHand(hand);
        Sniffer sniffer = (Sniffer)(Object)this;
        if (itemStack.interactLivingEntity(player, sniffer, hand) == InteractionResult.SUCCESS){
            cir.setReturnValue(InteractionResult.SUCCESS);
            cir.cancel();
        }
    }
}
