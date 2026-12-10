package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.Pearfection;
import net.digitalpear.pearfection.common.blocks.*;
import net.digitalpear.pearfection.init.data.PearFoodComponents;
import net.digitalpear.pearfection.init.data.Woodset;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.block.*;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Rarity;

public class PearBlocks {
    public static MapColor calleryColor = MapColor.YELLOW;
    public static MapColor callerySideColor = MapColor.BROWN;


    public static final WoodType CALLERY_WOOD_TYPE = new WoodTypeBuilder().register(Pearfection.id("callery"), BlockSetTypeBuilder.copyOf(BlockSetType.CHERRY).build(Pearfection.id("callery")));


    public static BlockItem createBlockItem(String blockID, Block block){
        return Registry.register(Registries.ITEM, Pearfection.id(blockID), new BlockItem(block, new Item.Settings()));
    }
    public static BlockItem createBlockItem(String blockID, Block block, Item.Settings item){
        return Registry.register(Registries.ITEM, Pearfection.id(blockID), new BlockItem(block, item));
    }

    public static Block createBlockWithItem(String blockID, Block block){
        createBlockItem(blockID, block);
        return Registry.register(Registries.BLOCK, Pearfection.id(blockID), block);
    }
    public static Block createBlockWithoutItem(String blockID, Block block){
        return Registry.register(Registries.BLOCK, Pearfection.id(blockID), block);
    }

    public static Block createLampear(String name, Block block, FoodComponent foodComponent, Rarity rarity){
        createBlockItem(name, block, new Item.Settings().food(foodComponent).rarity(rarity));
        return Registry.register(Registries.BLOCK, Pearfection.id(name), block);
    }
    public static Block createLampear(String name, Block block, FoodComponent foodComponent){
        return createLampear(name, block, foodComponent, Rarity.COMMON);
    }

    public static final Block CALLERY_VINE = createBlockWithItem("callery_vine", new CalleryVineBlock(AbstractBlock.Settings.copy(Blocks.OAK_SAPLING).sounds(BlockSoundGroup.CHERRY_SAPLING).offset(AbstractBlock.OffsetType.XZ).mapColor(MapColor.EMERALD_GREEN)));

    public static final Block CALLERY_SPROUT = createBlockWithItem("callery_sprout", new CallerySrpoutBlock(AbstractBlock.Settings.copy(Blocks.OAK_SAPLING).sounds(BlockSoundGroup.CHERRY_SAPLING).offset(AbstractBlock.OffsetType.XZ).mapColor(MapColor.EMERALD_GREEN)));
    public static final Block POTTED_CALLERY_SPROUT = createBlockWithoutItem("potted_callery_sprout", new FlowerPotBlock(CALLERY_SPROUT, AbstractBlock.Settings.copy(Blocks.POTTED_ACACIA_SAPLING)));

    public static final Block CALLERY_TWIG = createBlockWithItem("callery_twig", new CalleryTwigBlock(AbstractBlock.Settings.copy(Blocks.DEAD_BUSH).offset(AbstractBlock.OffsetType.XZ).mapColor(MapColor.BROWN)));
    public static final Block POTTED_CALLERY_TWIG = createBlockWithoutItem("potted_callery_twig", new FlowerPotBlock(CALLERY_TWIG, AbstractBlock.Settings.copy(Blocks.POTTED_ACACIA_SAPLING)));

    public static final Block LAMPEAR = createLampear("lampear", new LampearBlock(AbstractBlock.Settings.create()
            .luminance((state) -> 8).nonOpaque().strength(0.5f, 0.1f).mapColor(calleryColor).sounds(PearSoundEvents.BLOCK_SOUND_PEAR)),
            PearFoodComponents.LAMPEAR);

    public static final Block COPPER_LAMPEAR = createLampear("copper_lampear", new LampearBlock(AbstractBlock.Settings.create()
            .luminance((state) -> 14).nonOpaque().strength(0.7f, 0.3f).mapColor(Blocks.COPPER_BLOCK.getDefaultMapColor())
                    .sounds(PearSoundEvents.BLOCK_SOUND_PEAR)), PearFoodComponents.COPPER_LAMPEAR, Rarity.RARE);


    public static final Block LAMPEAR_FLESH = createBlockWithItem("lampear_flesh", new PearBaseBlock(AbstractBlock.Settings.create()
            .mapColor(state -> state.get(MushroomBlock.UP) ? calleryColor : MapColor.WHITE)
            .sounds(PearSoundEvents.BLOCK_SOUND_PEAR)
            .strength(0.75f).luminance(state -> 12)));


    public static final Woodset CALLERY = new Woodset(Pearfection.id("callery"), calleryColor, callerySideColor, new Woodset.Settings.Builder().logName("stem").leaveSoundGroup(Blocks.AZALEA_LEAVES.getDefaultState().getSoundGroup()));

    public static final Block FLOWERING_CALLERY_LEAVES = createBlockWithItem("flowering_callery_leaves", new CalleryLeavesBlock(true, AbstractBlock.Settings.copy(CALLERY.getLeaves()).mapColor(MapColor.PALE_GREEN)));


    public static void init() {
        Registries.BLOCK.addAlias(Pearfection.id("lampear_base_block"), Pearfection.id("lampear_flesh"));
    }
}
