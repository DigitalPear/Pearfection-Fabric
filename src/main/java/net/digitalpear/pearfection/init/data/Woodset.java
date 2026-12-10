package net.digitalpear.pearfection.init.data;


import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import com.terraformersmc.terraform.boat.api.client.TerraformBoatClientHelper;
import com.terraformersmc.terraform.boat.impl.item.TerraformBoatItem;
import net.digitalpear.pearfection.Pearfection;
import net.digitalpear.pearfection.common.blocks.CalleryLeavesBlock;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.TextureMap;
import net.minecraft.data.family.BlockFamily;
import net.minecraft.data.server.loottable.BlockLootTableGenerator;
import net.minecraft.data.server.recipe.RecipeProvider;
import net.minecraft.item.*;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.Direction;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@SuppressWarnings("unused")
public class Woodset {
    public static final List<Woodset> WOODSETS = new ArrayList<>();

    private final List<Block> registeredBlocksList = new ArrayList<>();
    private final List<Item> registeredItemsList = new ArrayList<>();

    private static final List<Block> signBlocks = new ArrayList<>();
    private static final List<Block> hangingSignBlocks = new ArrayList<>();

    private final Identifier name;
    private final MapColor sideColor;
    private final MapColor topColor;
    private BlockSetType blockSetType;
    private WoodType woodType;
    private BlockSoundGroup leaveSounds;

    private Block log;
    private Block strippedLog;
    private Block wood;
    private Block strippedWood;
    private Block leaves;
    private Block planks;
    private Block stairs;
    private Block slab;
    private Block mosaic;
    private Block mosaicStairs;
    private Block mosaicSlab;
    private Block fence;
    private Block fenceGate;
    private Block pressurePlate;
    private Block button;
    private Block door;
    private Block trapDoor;
    private Block sign;
    private Block wallSign;
    private Block hangingSign;
    private Block wallHangingSign;

    private Item signItem;
    private Item hangingSignItem;
    private Item boatItem;
    private Item chestBoatItem;

    private TerraformBoatType boatType;

    private BlockFamily.Builder blockFamily;
    private final Settings woodsetSettings;

    private void registerWood(){
        blockSetType = createBlockSetType();
        woodType = WoodTypeBuilder.copyOf(woodsetSettings.woodPreset.woodType).register(this.getNameID(), getBlockSetType());

        planks = createPlanks();

        log = createLog();
        strippedLog = createStrippedLog();
        StrippableBlockRegistry.register(log, strippedLog);

        if (this.getWoodPreset() != WoodPreset.BAMBOO){
            wood = createWood();
            strippedWood = createStrippedWood();
            StrippableBlockRegistry.register(wood, strippedWood);
        }
        if (woodsetSettings.hasMosaic()){
            mosaic = createMosaic();
            mosaicStairs = createMosaicStairs();
            mosaicSlab = createMosaicSlab();
        }
        if (this.isOverworldTreeWood()){
            leaves = createLeaves();
        }
        stairs = createStairs();
        slab = createSlab();
        fence = createFence();
        fenceGate = createFenceGate();
        pressurePlate = createPressurePlate();
        button = createButton();
        door = createDoor();
        trapDoor = createTrapDoor();
        sign = createSign();
        wallSign = createWallSign();
        hangingSign = createHangingSign();
        wallHangingSign = createWallHangingSign();
        signItem = createSignItem();
        hangingSignItem = createHangingSignItem();

        if (woodsetSettings.hasBoat()){
            boatItem = createBoatItem();
            chestBoatItem = createChestBoatItem();
            TerraformBoatType.Builder boatTypeBuilder = new TerraformBoatType.Builder()
                    .planks(planks.asItem())
                    .item(boatItem)
                    .chestItem(chestBoatItem);
            if (woodsetSettings.boatType == Settings.BoatType.RAFT){
                boatTypeBuilder = boatTypeBuilder.raft();
            }
            boatType = Registry.register(TerraformBoatTypeRegistry.INSTANCE, getNameID(), boatTypeBuilder.build());
        }

        blockFamily = new BlockFamily.Builder(planks).group("wooden").unlockCriterionName(hasPlanks());
        blockFamily.stairs(stairs);
        blockFamily.slab(slab);
        if (woodsetSettings.hasMosaic()){
            blockFamily.customFence(fence);
            blockFamily.customFenceGate(fenceGate);
        }else{
            blockFamily.fence(fence);
            blockFamily.fenceGate(fenceGate);
        }
        blockFamily.door(door);
        blockFamily.trapdoor(trapDoor);
        blockFamily.sign(sign, wallSign);
        blockFamily.button(button);
        blockFamily.pressurePlate(pressurePlate);

        signBlocks.add(sign);
        signBlocks.add(wallSign);

        hangingSignBlocks.add(hangingSign);
        hangingSignBlocks.add(wallHangingSign);

        var signs = (FabricBlockEntityType) BlockEntityType.SIGN;
        signs.addSupportedBlock(sign);
        signs.addSupportedBlock(wallSign);

        var hangingSigns = (FabricBlockEntityType) BlockEntityType.HANGING_SIGN;
        hangingSigns.addSupportedBlock(hangingSign);
        hangingSigns.addSupportedBlock(wallHangingSign);

        registerWoodsetFlammables();
        registerFuels();



    }


    public Woodset(Identifier name, MapColor sideColor, MapColor topColor, Settings.Builder settings){
        this.woodsetSettings = settings.build();
        this.name = name;
        this.sideColor = sideColor;
        this.topColor = topColor;
        registerWood();
        WOODSETS.add(this);
    }

    public Woodset(Identifier name, MapColor sideColor, MapColor topColor){
        this(name, sideColor, topColor, new Settings.Builder());
    }

    @Environment(EnvType.CLIENT)
    public void clientInit(){
        if (woodsetSettings.hasBoat()){
            TerraformBoatClientHelper.registerModelLayers(getNameID(), woodsetSettings.boatType == Settings.BoatType.RAFT);
        }
    }



    private RegistryKey<Item> itemKey(String id) {
        return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(this.getNamespace(), id));
    }
    private RegistryKey<Block> blockKey(String id) {
        return RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(this.getNamespace(), id));
    }
    private Block createBlockWithItem(String blockID, AbstractBlock.Settings settings){
        return createBlockWithItem(blockID, new Block(settings));
    }
    private Block createBlockWithItem(String blockID, Block block){
        Block block1 = createBlockWithoutItem(blockID, block);
        Items.register(block1);
        return block1;
    }
    private Block createBlockWithoutItem(String blockID, Block block){
        Block block1 = Registry.register(Registries.BLOCK, getNameID().withPath(blockID), block);
        registeredBlocksList.add(block1);
        return block1;
    }
    public Item createItem(String blockID, Item item){
        registeredItemsList.add(item);
        return Registry.register(Registries.ITEM, getNameID().withPath(blockID), item);
    }




    private AbstractBlock.Settings createLogBlock(MapColor topMapColor, MapColor sideMapColor) {
        return AbstractBlock.Settings.create().mapColor(state -> state.get(PillarBlock.AXIS) == Direction.Axis.Y ? topMapColor : sideMapColor).strength(2.0F).sounds(this.getWoodType().soundType());
    }

    public Settings getWoodsetSettings() {
        return woodsetSettings;
    }

    public static List<WoodType> getAllWoodTypes(){
        if (WOODSETS.isEmpty()){
            return null;
        }
        List<WoodType> types = new ArrayList<>();
        for (Woodset set : WOODSETS){
            types.add(set.getWoodType());
        }
        return types;
    }
    public Identifier getNameID() {
        return name;
    }
    public String getName() {
        return name.getPath();
    }
    public String getNamespace() {
        return name.getNamespace();
    }

    public BlockSetType getBlockSetType() {
        return blockSetType;
    }

    public WoodPreset getWoodPreset() {
        return woodsetSettings.woodPreset;
    }

    public MapColor getSideColor() {
        return sideColor;
    }

    public MapColor getTopColor() {
        return topColor;
    }

    public WoodType getWoodType() {
        return woodType;
    }

    public Block getButton() {
        return button;
    }

    public Block getFence() {
        return fence;
    }

    public Block getPlanks() {
        return planks;
    }

    public Block getSlab() {
        return slab;
    }

    public Block getFenceGate() {
        return fenceGate;
    }

    public Block getStairs() {
        return stairs;
    }

    public Block getDoor() {
        return door;
    }

    public Block getHangingSign() {
        return hangingSign;
    }

    public Block getWallHangingSign() {
        return wallHangingSign;
    }

    public Block getPressurePlate() {
        return pressurePlate;
    }

    public Block getSign() {
        return sign;
    }

    public Block getTrapDoor() {
        return trapDoor;
    }

    public Block getWallSign() {
        return wallSign;
    }

    public Item getHangingSignItem() {
        return hangingSignItem;
    }

    public Item getSignItem() {
        return signItem;
    }

    public Block getLog() {
        return log;
    }

    public Block getStrippedLog() {
        return strippedLog;
    }

    public Block getWood() {
        return wood;
    }

    public Block getStrippedWood() {
        return strippedWood;
    }

    public Block getMosaic() {
        return mosaic;
    }

    public Block getMosaicStairs() {
        return mosaicStairs;
    }

    public Block getMosaicSlab() {
        return mosaicSlab;
    }

    public Block getLeaves() {
        return leaves;
    }

    public Item getBoatItem() {
        return boatItem;
    }

    public Item getChestBoatItem() {
        return chestBoatItem;
    }

    public TerraformBoatType getBoatType() {
        return boatType;
    }

    public List<Block> getRegisteredBlocksList() {
        return registeredBlocksList;
    }

    public List<Item> getRegisteredItemsList() {
        return registeredItemsList;
    }

    public static List<Block> getAllSigns(){
        return signBlocks;
    }
    public static List<Block> getAllHangingSigns(){
        return hangingSignBlocks;
    }

    public BlockFamily getBlockFamily() {
        return blockFamily.build();
    }
    private Block createLog() {
        return createBlockWithItem(this.getName() + "_" + woodsetSettings.getLogName(), new PillarBlock(createLogBlock(this.getSideColor(), this.getTopColor())));
    }
    private Block createStrippedLog() {
        return createBlockWithItem("stripped_" + this.getName() + "_" + woodsetSettings.getLogName(), new PillarBlock(createLogBlock(this.getSideColor(), this.getTopColor())));
    }
    private Block createWood() {
        return createBlockWithItem(this.getName() + "_" +woodsetSettings.getWoodName(), new PillarBlock(createLogBlock(this.getSideColor(), this.getSideColor())));
    }
    private Block createStrippedWood() {
        return createBlockWithItem("stripped_" + this.getName() + "_" +woodsetSettings.getWoodName(), new PillarBlock(createLogBlock(this.getTopColor(), this.getTopColor())));
    }
    private Block createLeaves() {
        return createBlockWithItem(this.getName() + "_leaves", new CalleryLeavesBlock(false, createLeavesBlock()));
    }
    private Block createPlanks(){
        return createBlockWithItem(this.getName() + "_planks", AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor()));
    }
    private Block createStairs(){
        return createBlockWithItem(this.getName() + "_stairs", new StairsBlock(getBase().getDefaultState(), AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createSlab(){
        return createBlockWithItem(this.getName() + "_slab", new SlabBlock(AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createMosaic(){
        return createBlockWithItem(this.getName() + "_mosaic", AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor()));
    }
    private Block createMosaicStairs(){
        return createBlockWithItem(this.getName() + "_mosaic_stairs", new StairsBlock(getBase().getDefaultState(), AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createMosaicSlab(){
        return createBlockWithItem(this.getName() + "_mosaic_slab", new SlabBlock(AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createFence(){
        return createBlockWithItem(this.getName() + "_fence", new FenceBlock(AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createFenceGate(){
        return createBlockWithItem(this.getName() + "_fence_gate", new FenceGateBlock(this.getWoodType(), AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createPressurePlate(){
        return createBlockWithItem(this.getName() + "_pressure_plate", new PressurePlateBlock(this.getBlockSetType(), AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createButton(){
        return createBlockWithItem(this.getName() + "_button", new ButtonBlock(this.getBlockSetType(), 30, AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createDoor(){
        return createBlockWithItem(this.getName() + "_door", new DoorBlock(this.getBlockSetType(), AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createTrapDoor(){
        return createBlockWithItem(this.getName() + "_trapdoor", new TrapdoorBlock(this.getBlockSetType(), AbstractBlock.Settings.copy(getBase()).sounds(getBlockSetType().soundType()).mapColor(getTopColor())));
    }
    private Block createSign(){
        return createBlockWithoutItem(this.getName() + "_sign", new SignBlock(
                        this.woodType, AbstractBlock.Settings.copy(getSignBase()).mapColor(this.getTopColor()))
                );
    }
    private Block createWallSign(){
        return createBlockWithoutItem(this.getName() + "_wall_sign", new WallSignBlock(
                        this.woodType, AbstractBlock.Settings.copy(getSignBase()).mapColor(this.getTopColor()).dropsLike(sign))
                );
    }

    private Block createHangingSign(){
        return createBlockWithoutItem(this.getName() + "_hanging_sign", new HangingSignBlock(
                        this.woodType, AbstractBlock.Settings.copy(getHangingSignBase()).mapColor(this.getTopColor()))
                );
    }
    private Block createWallHangingSign(){
        return createBlockWithoutItem(this.getName() + "_wall_hanging_sign", new WallHangingSignBlock(
                        this.woodType, AbstractBlock.Settings.copy(getHangingSignBase()).mapColor(this.getTopColor()).dropsLike(hangingSign))
                );
    }

    private Item createSignItem(){
        return createItem(this.getName() + "_sign", new SignItem(new Item.Settings().maxCount(16), this.getSign(), this.getWallSign()));
    }
    private Item createHangingSignItem(){
        return createItem(this.getName() + "_hanging_sign", new HangingSignItem(this.getHangingSign(), this.getWallHangingSign(), new Item.Settings().maxCount(16)));
    }

    public Item createBoatItem() {
        return createItem(getName() + ("_" + woodsetSettings.boatType.name), new TerraformBoatItem(TerraformBoatTypeRegistry.createKey(getNameID()), false, new Item.Settings().maxCount(1)));
    }
    public Item createChestBoatItem() {
        return new TerraformBoatItem(TerraformBoatTypeRegistry.createKey(getNameID()), true, new Item.Settings().maxCount(1));
    }

    public void registerFuels(){
        FuelRegistry builder = FuelRegistry.INSTANCE;

        builder.add(log, 300);
        builder.add(strippedLog, 300);
        if (woodsetSettings.woodPreset == WoodPreset.BAMBOO){
            builder.add(mosaic, 300);
            builder.add(mosaicSlab, 150);
            builder.add(mosaicStairs, 300);
        }
        else{
            builder.add(wood, 300);
            builder.add(strippedWood, 300);
        }
        builder.add(pressurePlate, 300);
        builder.add(button, 100);
        builder.add(trapDoor, 300);
        builder.add(door, 300);
        builder.add(fence, 300);
        builder.add(fenceGate, 300);
        builder.add(signItem, 300);
        builder.add(hangingSignItem, 800);

        if (woodsetSettings.boatType != null){
            builder.add(boatItem, 1200);
            builder.add(chestBoatItem, 1200);
        }

    }
    private BlockSetType createBlockSetType(){
        return getWoodPreset().blockSetType();
    }

    public boolean isOverworldTreeWood(){
        return this.getWoodPreset().isOverworldTree();
    }
    public boolean notBambooVariant(){
        return this.getWoodPreset() != WoodPreset.BAMBOO;
    }

    public AbstractBlock.Settings createLeavesBlock() {
        return createLeavesBlock(MapColor.DARK_GREEN);
    }
    public AbstractBlock.Settings createLeavesBlock(MapColor color) {
        return AbstractBlock.Settings.create().mapColor(color).strength(0.2F).ticksRandomly().sounds(woodsetSettings.leaveSoundGroup).nonOpaque().allowsSpawning(Blocks::canSpawnOnLeaves).suffocates(Blocks::never).blockVision(Blocks::never).burnable().pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never);
    }

    public void registerWoodsetFlammables(){
        addFlammable(getLog(), 5, 5);
        addFlammable(getStrippedLog(), 5, 5);

        if (getWoodPreset() != WoodPreset.BAMBOO){
            addFlammable(getWood(), 5, 5);
            addFlammable(getStrippedWood(), 5, 5);
        }
        if (woodsetSettings.hasMosaic()){
            addFlammable(getMosaic(), 5, 20);
            addFlammable(getMosaicStairs(), 5, 20);
            addFlammable(getMosaicSlab(), 5, 20);
        }
        if (isOverworldTreeWood()){
            addFlammable(getLeaves(), 30, 60);
        }

        addFlammable(getPlanks(), 5, 20);
        addFlammable(getSlab(), 5, 20);
        addFlammable(getStairs(), 5, 20);
        addFlammable(getFence(), 5, 20);
        addFlammable(getFenceGate(), 5, 20);

        addFlammable(getSign(), 5, 20);
        addFlammable(getWallSign(), 5, 20);

        addFlammable(getHangingSign(), 5, 20);
        addFlammable(getWallHangingSign(), 5, 20);
    }
    public static void addFlammable(Block block, int burn, int spread){
        FlammableBlockRegistry.getDefaultInstance().add(block, burn, spread);
    }

    public void generateModels(BlockStateModelGenerator blockStateModelGenerator){
        BlockStateModelGenerator.BlockTexturePool pool = blockStateModelGenerator.registerCubeAllModelTexturePool(getPlanks());
        pool.family(getBlockFamily());

        if (isOverworldTreeWood()){
            blockStateModelGenerator.registerSimpleCubeAll(getLeaves());
        }

        if (notBambooVariant()){
            blockStateModelGenerator.registerLog(getLog()).log(getLog()).wood(getWood());
            blockStateModelGenerator.registerLog(getStrippedLog()).log(getStrippedLog()).wood(getStrippedWood());
        }
        if (woodsetSettings.hasMosaic()){
            blockStateModelGenerator.registerLog(getLog()).uvLockedLog(getLog());
            blockStateModelGenerator.registerLog(getStrippedLog()).uvLockedLog(getStrippedLog());
        }

        blockStateModelGenerator.registerHangingSign(strippedLog, hangingSign, wallHangingSign);

        blockStateModelGenerator.registerItemModel(getBoatItem());
        blockStateModelGenerator.registerItemModel(getChestBoatItem());
    }

    private Block getBase(){
        switch (getWoodPreset()){
            case NETHER -> {
                return Blocks.CRIMSON_PLANKS;
            }
            case BAMBOO -> {
                return Blocks.BAMBOO_PLANKS;
            }
            case FANCY -> {
                return Blocks.CHERRY_PLANKS;
            }
            default -> {
                return Blocks.OAK_PLANKS;
            }
        }
    }
    private Block getSignBase(){
        switch (getWoodPreset()){
            case NETHER -> {
                return Blocks.CRIMSON_SIGN;
            }
            case BAMBOO -> {
                return Blocks.BAMBOO_SIGN;
            }
            case FANCY -> {
                return Blocks.CHERRY_SIGN;
            }
            default -> {
                return Blocks.OAK_SIGN;
            }
        }
    }
    private Block getHangingSignBase(){
        switch (getWoodPreset()){
            case NETHER -> {
                return Blocks.CRIMSON_HANGING_SIGN;
            }
            case BAMBOO -> {
                return Blocks.BAMBOO_HANGING_SIGN;
            }
            case FANCY -> {
                return Blocks.CHERRY_HANGING_SIGN;
            }
            default -> {
                return Blocks.OAK_HANGING_SIGN;
            }
        }
    }

    public static void addToBuildingTab(Item proceedingItem, Woodset woodset){
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.addAfter(proceedingItem, woodset.getPlanks(), woodset.getStairs(), woodset.getSlab(),
                    woodset.getFence(), woodset.getFenceGate(),
                    woodset.getDoor(), woodset.getTrapDoor(),
                    woodset.getPressurePlate(), woodset.getButton());
            if (woodset.notBambooVariant()){
                entries.addAfter(proceedingItem, woodset.getWood(), woodset.getStrippedWood());
            }
            if (woodset.getWoodsetSettings().hasMosaic()){
                entries.addAfter(proceedingItem, woodset.getMosaic(), woodset.getMosaicStairs(), woodset.getMosaicSlab());
            }
            entries.addAfter(proceedingItem, woodset.getLog(), woodset.getStrippedLog());
        });
    }
    private String hasPlanks(){
        return RecipeProvider.hasItem(getPlanks());
    }

    public void generateRecipes(net.minecraft.data.server.recipe.RecipeExporter recipeExporter, TagKey<Item> logs){
        RecipeProvider.offerPlanksRecipe(recipeExporter, getPlanks(), logs, 4);
        RecipeProvider.createStairsRecipe(this.getStairs(), Ingredient.ofItems(this.getPlanks())).criterion(hasPlanks(), RecipeProvider.conditionsFromItem(this.getPlanks())).offerTo(recipeExporter);
        RecipeProvider.offerSlabRecipe(recipeExporter, RecipeCategory.BUILDING_BLOCKS, this.getSlab(), this.getPlanks());
        RecipeProvider.generateFamily(recipeExporter, getBlockFamily(), FeatureSet.empty());
        if (notBambooVariant()){
            RecipeProvider.offerBarkBlockRecipe(recipeExporter, getWood(), getLog());
            RecipeProvider.offerBarkBlockRecipe(recipeExporter, getStrippedWood(), getStrippedLog());
        }
        if (getWoodsetSettings().hasMosaic()){
            RecipeProvider.offerMosaicRecipe(recipeExporter, RecipeCategory.BUILDING_BLOCKS, this.getMosaic(), this.getSlab());
            RecipeProvider.createStairsRecipe(this.getMosaicStairs(), Ingredient.ofItems(this.getPlanks())).criterion(hasPlanks(), RecipeProvider.conditionsFromItem(this.getMosaic())).offerTo(recipeExporter);
            RecipeProvider.offerSlabRecipe(recipeExporter, RecipeCategory.BUILDING_BLOCKS, this.getMosaicStairs(), this.getPlanks());
        }
        RecipeProvider.createFenceRecipe(fence, Ingredient.ofItems(planks)).criterion(hasPlanks(), RecipeProvider.conditionsFromItem(planks)).offerTo(recipeExporter);
        RecipeProvider.createFenceGateRecipe(fenceGate, Ingredient.ofItems(planks)).criterion(hasPlanks(), RecipeProvider.conditionsFromItem(planks)).offerTo(recipeExporter);
        RecipeProvider.createDoorRecipe(door, Ingredient.ofItems(planks)).criterion(hasPlanks(), RecipeProvider.conditionsFromItem(planks)).offerTo(recipeExporter);
        RecipeProvider.createTrapdoorRecipe(trapDoor, Ingredient.ofItems(planks)).criterion(hasPlanks(), RecipeProvider.conditionsFromItem(planks)).offerTo(recipeExporter);

        RecipeProvider.createSignRecipe(signItem, Ingredient.ofItems(planks)).criterion(hasPlanks(), RecipeProvider.conditionsFromItem(planks)).offerTo(recipeExporter);
        RecipeProvider.offerHangingSignRecipe(recipeExporter, getHangingSignItem(), getStrippedLog());

        RecipeProvider.offerBoatRecipe(recipeExporter, getBoatItem(), getPlanks());
        RecipeProvider.offerChestBoatRecipe(recipeExporter, getChestBoatItem(), getBoatItem());
    }

    public void generateTranslations(FabricLanguageProvider.TranslationBuilder translationBuilder) {
        translationBuilder.add(getLog(), TextureMap.getId(getLog()).getPath());
        translationBuilder.add(getStrippedLog(), TextureMap.getId(getStrippedLog()).getPath());
        if (woodsetSettings.getWoodPreset() != WoodPreset.BAMBOO){
            translationBuilder.add(getWood(), TextureMap.getId(getWood()).getPath());
            translationBuilder.add(getStrippedWood(), TextureMap.getId(getStrippedWood()).getPath());
        }
        else{
            translationBuilder.add(getMosaic(), TextureMap.getId(getMosaic()).getPath());
            translationBuilder.add(getMosaicStairs(), TextureMap.getId(getMosaicStairs()).getPath());
            translationBuilder.add(getMosaicSlab(), TextureMap.getId(getMosaicSlab()).getPath());
        }

        translationBuilder.add(getPlanks(), TextureMap.getId(getPlanks()).getPath());
        translationBuilder.add(getSlab(), TextureMap.getId(getSlab()).getPath());
        translationBuilder.add(getStairs(), TextureMap.getId(getStairs()).getPath());

        translationBuilder.add(getFence(), TextureMap.getId(getFence()).getPath());
        translationBuilder.add(getFenceGate(), TextureMap.getId(getFenceGate()).getPath());

        translationBuilder.add(getHangingSign(), TextureMap.getId(getHangingSign()).getPath());
        translationBuilder.add(getSign(), TextureMap.getId(getSign()).getPath());

        translationBuilder.add(getLeaves(), TextureMap.getId(getLeaves()).getPath());

        translationBuilder.add(getButton(), TextureMap.getId(getButton()).getPath());
        translationBuilder.add(getDoor(), TextureMap.getId(getDoor()).getPath());
        translationBuilder.add(getTrapDoor(), TextureMap.getId(getTrapDoor()).getPath());
        translationBuilder.add(getPressurePlate(), autoNameInner(TextureMap.getId(getPressurePlate()).getPath()));

        if (woodsetSettings.boatType != null){
            translationBuilder.add(getBoatItem(), autoNameInner(TextureMap.getId(getBoatItem()).getPath()));
            translationBuilder.add(getChestBoatItem(), autoNameInner(TextureMap.getId(getBoatItem()).getPath()) + " with Chest");
        }
    }
    private String autoNameInner(String id) {
        StringBuilder name = new StringBuilder();
        String[] split = id.split("_");
        for(String str : split) {
            if(!name.isEmpty()) {
                name.append(" ");
            }
            name.append(capitalize(str));
        }
        return name.toString();
    }

    public static String capitalize(String inputString) {

        // get the first character of the inputString
        char firstLetter = inputString.charAt(0);

        // return the output string by updating
        //the first char of the input string
        return inputString.replaceFirst(String.valueOf(firstLetter), String.valueOf(firstLetter).toUpperCase());
    }

    public void generateDrops(BlockLootTableGenerator generator){
        generator.addDrop(log);
        generator.addDrop(strippedLog);

        if (notBambooVariant()){
            generator.addDrop(wood);
            generator.addDrop(strippedWood);
        }
        else{
            generator.addDrop(mosaic);
            generator.addDrop(mosaicStairs);
            generator.addDrop(mosaicSlab, generator.slabDrops(mosaicSlab));
        }

        generator.addDrop(planks);
        generator.addDrop(stairs);
        generator.addDrop(slab, generator.slabDrops(slab));
        generator.addDrop(fenceGate);
        generator.addDrop(fence);

        generator.addDrop(door, generator.doorDrops(door));
        generator.addDrop(trapDoor);
        generator.addDrop(button);
        generator.addDrop(pressurePlate);

        generator.addDrop(sign, signItem);

        generator.addDrop(hangingSign, hangingSignItem);
    }

    public enum WoodPreset {
        DEFAULT(WoodType.OAK),
        FANCY(WoodType.CHERRY),
        NETHER(WoodType.CRIMSON),
        BAMBOO(WoodType.BAMBOO);

        private final WoodType woodType;

        WoodPreset(WoodType type){
            this.woodType = type;
        }

        public WoodType getWoodType() {
            return woodType;
        }

        boolean isOverworldTree(){
            return this == DEFAULT || this == FANCY;
        }
        public BlockSetType blockSetType(){
            return woodType.setType();
        }
    }
    public static class Settings{
        public enum BoatType implements StringIdentifiable {
            BOAT("boat"),
            RAFT("raft"),
            NONE("none");

            private final String name;

            BoatType(String name){
                this.name = name;
            }
            @Override
            public String asString() {
                return name;
            }
        }
        private String logName = null;
        private String woodName = null;
        private BoatType boatType = null;

        private boolean hasMosaic = false;
        private BlockSoundGroup leaveSoundGroup = BlockSoundGroup.GRASS;
        private WoodPreset woodPreset = WoodPreset.DEFAULT;

        public boolean hasBoat(){
            return boatType != null && boatType != BoatType.NONE;
        }

        private Settings() {
        }



        public BlockSoundGroup getLeaveSoundGroup() {
            return leaveSoundGroup;
        }

        public String getLogName() {
            return logName;
        }

        public String getWoodName() {
            return woodName;
        }

        public boolean hasMosaic() {
            return hasMosaic;
        }

        public WoodPreset getWoodPreset() {
            return woodPreset;
        }



        public static class Builder {
            private final Settings settings = new Settings();


            public Settings build(){
                settings.boatType = getBoatType();
                settings.woodName = getWoodName();
                settings.logName = getLogName();
                return settings;
            }

            public Builder woodName(String woodName) {
                settings.woodName = woodName;
                return this;
            }



            public Builder logName(String logName) {
                settings.logName = logName;
                return this;
            }

            public Builder setBoatType(BoatType type) {
                settings.boatType = type;
                return this;
            }

            public Builder woodPreset(WoodPreset woodPreset) {
                settings.woodPreset = woodPreset;
                return this;
            }

            public Builder leaveSoundGroup(BlockSoundGroup soundGroup){
                settings.leaveSoundGroup = soundGroup;
                return this;
            }

            public Builder hasMosaic(){
                settings.hasMosaic = true;
                return this;
            }

            private String getLogName(){
                if (settings.logName != null){
                    return settings.logName;
                }
                switch (settings.woodPreset){
                    case NETHER -> {
                        return "stem";
                    }
                    case BAMBOO -> {
                        return "block";
                    }
                    default -> {
                        return "log";
                    }
                }
            }
            public BoatType getBoatType() {
                if (settings.boatType != null){
                    return settings.boatType;
                }
                switch (settings.woodPreset){
                    case NETHER -> {
                        return BoatType.NONE;
                    }
                    case BAMBOO -> {
                        return BoatType.RAFT;
                    }
                    default -> {
                        return BoatType.BOAT;
                    }
                }
            }

            private String getWoodName(){
                return Objects.requireNonNullElseGet(settings.woodName, () -> settings.woodPreset == WoodPreset.NETHER ? "hyphae" : "wood");
            }
        }
    }
}

