package com.hbm.datagen.assets;

import com.hbm.blocks.ModBlocks;
import com.hbm.lib.Reference;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Reference.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        cubeAllWithItem(ModBlocks.CONCRETE);
        cubeAllWithItem(ModBlocks.CONCRETE_ASBESTOS);
        cubeAllWithItem(ModBlocks.ASPHALT);
        cubeAllWithItem(ModBlocks.GLASS_BORON);

        for (RegistryObject<Block> block : ModBlocks.CUBE_BLOCKS) {
            cubeAllWithItem(block);
        }

        columnBlockWithItem(ModBlocks.CONCRETE_PILLAR,
                modLoc("blocks/concrete_pillar_side"),
                modLoc("blocks/concrete_pillar_top"),
                modLoc("blocks/concrete_pillar_top"));

        columnBlockWithItem(ModBlocks.GNEISS_CHISELED,
                modLoc("blocks/gneiss_chiseled"),
                modLoc("blocks/gneiss_tile"),
                modLoc("blocks/gneiss_tile"));

        columnBlockWithItem(ModBlocks.METEOR_PILLAR,
                modLoc("blocks/meteor_pillar"),
                modLoc("blocks/meteor_pillar_top"),
                modLoc("blocks/meteor_pillar_top"));

        columnBlockWithItem(ModBlocks.METEOR_BATTERY,
                modLoc("blocks/meteor_spawner_side"),
                modLoc("blocks/meteor_power"),
                modLoc("blocks/meteor_power"));

        stairsAndSlabs(ModBlocks.REINFORCED_STONE, ModBlocks.REINFORCED_STONE_STAIRS, ModBlocks.BRICK_SLAB_REINFORCED_STONE);
        stairsAndSlabs(ModBlocks.REINFORCED_BRICK, ModBlocks.REINFORCED_BRICK_STAIRS, ModBlocks.BRICK_SLAB_REINFORCED_BRICK);

        stairsAndSlabs(ModBlocks.ASPHALT, ModBlocks.ASPHALT_STAIRS, ModBlocks.CONCRETE_SLAB_ASPHALT);
        stairsAndSlabs(ModBlocks.CONCRETE, ModBlocks.CONCRETE_STAIRS, ModBlocks.CONCRETE_SLAB_CONCRETE);
        stairsAndSlabs(ModBlocks.CONCRETE_ASBESTOS, ModBlocks.CONCRETE_ASBESTOS_STAIRS, ModBlocks.CONCRETE_SLAB_CONCRETE_ASBESTOS);
        stairsAndSlabs(ModBlocks.DUCRETE, ModBlocks.DUCRETE_STAIRS, ModBlocks.CONCRETE_SLAB_DUCRETE);
        stairsAndSlabs(ModBlocks.BRICK_CONCRETE, ModBlocks.BRICK_CONCRETE_STAIRS, ModBlocks.BRICK_SLAB_CONCRETE);
        stairsAndSlabs(ModBlocks.BRICK_CONCRETE_BROKEN, ModBlocks.BRICK_CONCRETE_BROKEN_STAIRS, ModBlocks.BRICK_SLAB_CONCRETE_BROKEN);
        stairsAndSlabs(ModBlocks.BRICK_CONCRETE_CRACKED, ModBlocks.BRICK_CONCRETE_CRACKED_STAIRS, ModBlocks.BRICK_SLAB_CONCRETE_CRACKED);
        stairsAndSlabs(ModBlocks.BRICK_CONCRETE_MOSSY, ModBlocks.BRICK_CONCRETE_MOSSY_STAIRS, ModBlocks.BRICK_SLAB_CONCRETE_MOSSY);
        stairsAndSlabs(ModBlocks.BRICK_DUCRETE, ModBlocks.BRICK_DUCRETE_STAIRS, ModBlocks.BRICK_SLAB_DUCRETE);
        stairsAndSlabs(ModBlocks.BRICK_FIRE, ModBlocks.BRICK_FIRE_STAIRS, ModBlocks.BRICK_SLAB_FIRE);
        stairsAndSlabs(ModBlocks.BRICK_OBSIDIAN, ModBlocks.BRICK_OBSIDIAN_STAIRS, ModBlocks.BRICK_SLAB_OBSIDIAN);
        stairsAndSlabs(ModBlocks.BRICK_LIGHT, ModBlocks.BRICK_LIGHT_STAIRS, ModBlocks.BRICK_SLAB_LIGHT);
        stairsAndSlabs(ModBlocks.BRICK_ASBESTOS, ModBlocks.BRICK_ASBESTOS_STAIRS, ModBlocks.BRICK_SLAB_ASBESTOS);
        stairsAndSlabs(ModBlocks.BRICK_COMPOUND, ModBlocks.BRICK_COMPOUND_STAIRS, ModBlocks.BRICK_SLAB_COMPOUND);
    }

    private void cubeAllWithItem(RegistryObject<Block> block) {
        String name = block.getId().getPath();
        ResourceLocation texture = modLoc("blocks/" + name);
        ModelFile model = models().cubeAll(name, texture);
        simpleBlock(block.get(), model);
        simpleBlockItem(block.get(), model);
    }

    private void columnBlockWithItem(RegistryObject<Block> block, ResourceLocation side, ResourceLocation top, ResourceLocation bottom) {
        String name = block.getId().getPath();
        ModelFile model = models().cubeBottomTop(name, side, bottom, top);
        simpleBlock(block.get(), model);
        simpleBlockItem(block.get(), model);
    }

    private void stairsAndSlabs(RegistryObject<Block> fullBlock, RegistryObject<StairBlock> stairs, RegistryObject<SlabBlock> slab) {
        ResourceLocation texture = modLoc("blocks/" + fullBlock.getId().getPath());
        ResourceLocation fullBlockModel = modLoc("block/" + fullBlock.getId().getPath());
        stairsBlock(stairs.get(), texture);
        slabBlock(slab.get(), fullBlockModel, texture);

        ResourceLocation stairsId = ForgeRegistries.BLOCKS.getKey(stairs.get());
        ResourceLocation slabId = ForgeRegistries.BLOCKS.getKey(slab.get());
        if (stairsId != null) {
            simpleBlockItem(stairs.get(), new ModelFile.UncheckedModelFile(modLoc("block/" + stairsId.getPath())));
        }
        if (slabId != null) {
            simpleBlockItem(slab.get(), new ModelFile.UncheckedModelFile(modLoc("block/" + slabId.getPath())));
        }
    }
}