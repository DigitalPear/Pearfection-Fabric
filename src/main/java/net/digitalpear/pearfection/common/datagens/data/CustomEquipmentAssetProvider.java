package net.digitalpear.pearfection.common.datagens.data;

import com.mojang.serialization.Codec;
import net.minecraft.client.data.models.EquipmentAssetProvider;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public abstract class CustomEquipmentAssetProvider extends EquipmentAssetProvider {
    private final Map<ResourceKey<EquipmentAsset>, EquipmentClientInfo> map = new HashMap<>();

    public CustomEquipmentAssetProvider(PackOutput output) {
        super(output);
    }

    public @NonNull CompletableFuture<?> run(@NonNull CachedOutput cachedOutput) {
        generate();
        Objects.requireNonNull(this.pathProvider);
        return DataProvider.saveAll(cachedOutput, EquipmentClientInfo.CODEC, this.pathProvider::json, map);
    }

    public abstract void generate();

    public void add(ResourceKey<EquipmentAsset> resourceKey, EquipmentClientInfo equipmentClientInfo) {
        if (map.putIfAbsent(resourceKey, equipmentClientInfo) != null) {
            throw new IllegalStateException("Tried to register equipment asset twice for id: " + resourceKey);
        }
    }

    @Override
    public String getName() {
        return "Equipment Asset Definitions";
    }
}
