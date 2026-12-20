package net.digitalpear.pearfection.init;

import net.digitalpear.pearfection.common.blocks.*;
import net.digitalpear.pearfection.init.data.PearConsumables;
import net.digitalpear.pearfection.init.data.PearFoods;
import net.digitalpear.pearfection.init.data.PearWoodTypes;
import net.digitalpear.pearfection.init.ids.PearBlockIds;
import net.digitalpear.pearfection.init.ids.PearBlockItemIds;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityType;
import net.minecraft.core.Direction;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

public class PearBlocks {
    public static MapColor calleryColor = MapColor.COLOR_YELLOW;
    public static MapColor callerySideColor = MapColor.COLOR_BROWN;

    public static Item createBlockItem(BlockItemId blockID, Block block){
        return createBlockItem(blockID, block, new Item.Properties());
    }
    public static Item createBlockItem(BlockItemId blockID, Block block, Item.Properties item){
        return Items.registerBlock(blockID, block, item);
    }

    public static Block createBlockWithItem(BlockItemId id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties, Item.Properties itemProperties){
        Block block = createBlockWithoutItem(id.block(), factory, properties);
        createBlockItem(id, block, itemProperties);
        return block;
    }
    public static Block createBlockWithItem(BlockItemId id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties, Supplier<Item.Properties> itemProperties){
        return createBlockWithItem(id, factory, properties, itemProperties.get());
    }
    public static Block createBlockWithItem(BlockItemId id, final BlockBehaviour.Properties properties){
        return createBlockWithItem(id, Block::new, properties, new Item.Properties());
    }
    public static Block createBlockWithItem(BlockItemId id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties){
        return createBlockWithItem(id, factory, properties, new Item.Properties());
    }
    public static Block createBlockWithoutItem(final ResourceKey<Block> id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties){
        return Blocks.register(id, factory, properties);
    }


    public static final Block CALLERY_TWIG = createBlockWithItem(PearBlockItemIds.CALLERY_TWIG, CalleryTwigBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DEAD_BUSH).offsetType(BlockBehaviour.OffsetType.XZ).mapColor(MapColor.COLOR_BROWN),
            new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_BAMBOO).compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Block POTTED_CALLERY_TWIG = createBlockWithoutItem(PearBlockIds.POTTED_CALLERY_TWIG, properties -> new FlowerPotBlock(CALLERY_TWIG, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ACACIA_SAPLING));

    public static final Block CALLERY_SPROUT = createBlockWithItem(PearBlockItemIds.CALLERY_SPROUT, properties ->  new CallerySrpoutBlock(properties), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).sound(BlockSoundSets.CHERRY_SAPLING).offsetType(BlockBehaviour.OffsetType.XZ).mapColor(MapColor.COLOR_GREEN), new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Block POTTED_CALLERY_SPROUT = createBlockWithoutItem(PearBlockIds.POTTED_CALLERY_SPROUT, properties -> new FlowerPotBlock(CALLERY_SPROUT, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ACACIA_SAPLING));

    public static final Block CALLERY_VINE = createBlockWithItem(PearBlockItemIds.CALLERY_VINE, properties ->  new CalleryVineBlock(properties),BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).sound(BlockSoundSets.CHERRY_SAPLING).offsetType(BlockBehaviour.OffsetType.XZ).mapColor(MapColor.COLOR_GREEN));

    public static final Block LAMPEAR = createBlockWithItem(PearBlockItemIds.LAMPEAR, LampearBlock::new, BlockBehaviour.Properties.of()
            .lightLevel((_) -> 8).noOcclusion().strength(0.5f, 0.1f).mapColor(Blocks.COPPER_BLOCK.weathering().unaffected().defaultMapColor())
            .sound(PearBlockSoundSets.LAMPEAR_FLESH), new Item.Properties().food(PearFoods.LAMPEAR, PearConsumables.LAMPEAR).compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
    public static final Block COPPER_LAMPEAR = createBlockWithItem(PearBlockItemIds.COPPER_LAMPEAR, LampearBlock::new, BlockBehaviour.Properties.of()
            .lightLevel((_) -> 14).noOcclusion().strength(0.7f, 0.3f).mapColor(Blocks.COPPER_BLOCK.weathering().unaffected().defaultMapColor())
                    .sound(PearBlockSoundSets.LAMPEAR_FLESH), new Item.Properties().food(PearFoods.COPPER_LAMPEAR, PearConsumables.COPPER_LAMPEAR).compostable(ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE));

    public static final Block LAMPEAR_FLESH = createBlockWithItem(PearBlockItemIds.LAMPEAR_FLESH, PearFleshBlock::new, BlockBehaviour.Properties.of()
            .mapColor(state -> state.getValue(HugeMushroomBlock.UP) ? calleryColor : MapColor.TERRACOTTA_WHITE)
            .sound(PearBlockSoundSets.LAMPEAR_FLESH)
            .strength(0.75f).lightLevel(state -> 12), new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_COAL_BLOCK).compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH));

    public static final Block CALLERY_STEM = createBlockWithItem(PearBlockItemIds.CALLERY_STEM, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LOG).mapColor(blockState -> blockState.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? calleryColor : callerySideColor));
    public static final Block CALLERY_WOOD = createBlockWithItem(PearBlockItemIds.CALLERY_WOOD, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LOG).mapColor(callerySideColor));
    public static final Block STRIPPED_CALLERY_STEM = createBlockWithItem(PearBlockItemIds.STRIPPED_CALLERY_STEM, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LOG).mapColor(calleryColor));
    public static final Block STRIPPED_CALLERY_WOOD = createBlockWithItem(PearBlockItemIds.STRIPPED_CALLERY_WOOD, RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LOG).mapColor(calleryColor));

    public static final Block CALLERY_LEAVES = createBlockWithItem(PearBlockItemIds.CALLERY_LEAVES, properties -> new UntintedParticleLeavesBlock(0.02f, PearParticleTypes.CALLERY_LEAF, Optional.empty(), properties), BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_LEAVES).mapColor(MapColor.COLOR_GREEN), new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Block FLOWERING_CALLERY_LEAVES = createBlockWithItem(PearBlockItemIds.FLOWERING_CALLERY_LEAVES, properties -> new CalleryLeavesBlock(0.04f, PearParticleTypes.CALLERY_FLOWER, Optional.empty(), properties), BlockBehaviour.Properties.ofFullCopy(CALLERY_LEAVES).mapColor(MapColor.COLOR_LIGHT_GREEN), new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW));

    public static final Block CALLERY_PLANKS = createBlockWithItem(PearBlockItemIds.CALLERY_PLANKS, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).mapColor(calleryColor));
    public static final Block CALLERY_STAIRS = Blocks.registerStair(PearBlockItemIds.CALLERY_STAIRS, CALLERY_PLANKS);
    public static final Block CALLERY_SLAB = Blocks.registerSlab(PearBlockItemIds.CALLERY_SLAB, CALLERY_PLANKS);
    public static final Block CALLERY_FENCE = createBlockWithItem(PearBlockItemIds.CALLERY_FENCE, FenceBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_FENCE).mapColor(calleryColor));
    public static final Block CALLERY_FENCE_GATE = createBlockWithItem(PearBlockItemIds.CALLERY_FENCE_GATE, properties -> new FenceGateBlock(PearWoodTypes.CALLERY, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_FENCE_GATE).mapColor(calleryColor));
    public static final Block CALLERY_DOOR = createBlockWithItem(PearBlockItemIds.CALLERY_DOOR, type -> new DoorBlock(BlockSetType.CHERRY, type), BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_DOOR).mapColor(calleryColor));
    public static final Block CALLERY_TRAPDOOR = createBlockWithItem(PearBlockItemIds.CALLERY_TRAPDOOR, type -> new TrapDoorBlock(BlockSetType.CHERRY, type), BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_TRAPDOOR).mapColor(calleryColor));
    public static final Block CALLERY_BUTTON = createBlockWithItem(PearBlockItemIds.CALLERY_BUTTON, type -> new ButtonBlock(BlockSetType.CHERRY, 30, type), BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_BUTTON).mapColor(calleryColor));
    public static final Block CALLERY_PRESSURE_PLATE = createBlockWithItem(PearBlockItemIds.CALLERY_PRESSURE_PLATE, type -> new PressurePlateBlock(BlockSetType.CHERRY, type), BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PRESSURE_PLATE).mapColor(calleryColor));
    public static final Block CALLERY_SIGN = createBlockWithoutItem(PearBlockItemIds.CALLERY_SIGN.block(), type -> new StandingSignBlock(PearWoodTypes.CALLERY, type), BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_SIGN).mapColor(calleryColor));
    public static final Block CALLERY_WALL_SIGN = createBlockWithoutItem(PearBlockIds.CALLERY_WALL_SIGN, type -> new WallSignBlock(PearWoodTypes.CALLERY, type), Blocks.wallVariant(CALLERY_SIGN, true));
    public static final Block CALLERY_HANGING_SIGN = createBlockWithoutItem(PearBlockItemIds.CALLERY_HANGING_SIGN.block(), type -> new CeilingHangingSignBlock(PearWoodTypes.CALLERY, type), BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_HANGING_SIGN).mapColor(calleryColor));
    public static final Block CALLERY_HANGING_WALL_SIGN = createBlockWithoutItem(PearBlockIds.CALLERY_HANGING_WALL_SIGN, type -> new WallHangingSignBlock(PearWoodTypes.CALLERY, type), Blocks.wallVariant(CALLERY_HANGING_SIGN, true));
    public static final Block CALLERY_SHELF = createBlockWithItem(PearBlockItemIds.CALLERY_SHELF, ShelfBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_SHELF).mapColor(calleryColor));

    public static void init() {
        BlockTransformerHelper.registerStripping(CALLERY_STEM, STRIPPED_CALLERY_STEM);
        BlockTransformerHelper.registerStripping(CALLERY_WOOD, STRIPPED_CALLERY_WOOD);

        BlockEntityTypes.SHELF.addValidBlock(CALLERY_SHELF);

        FabricBlockEntityType signType = BlockEntityTypes.SIGN;
        signType.addValidBlock(CALLERY_SIGN);
        signType.addValidBlock(CALLERY_WALL_SIGN);

        FabricBlockEntityType hangingSignType = BlockEntityTypes.HANGING_SIGN;
        hangingSignType.addValidBlock(CALLERY_HANGING_SIGN);
        hangingSignType.addValidBlock(CALLERY_HANGING_WALL_SIGN);


    }
}
