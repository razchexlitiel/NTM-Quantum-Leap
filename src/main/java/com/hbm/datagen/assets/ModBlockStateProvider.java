package com.hbm.datagen.assets;

import com.hbm.blocks.ModBlocks;
import com.hbm.lib.Reference;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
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
    }

    private void cubeAllWithItem(RegistryObject<Block> block) {
        String name = block.getId().getPath();
        ResourceLocation texture = modLoc("blocks/" + name);
        ModelFile model = models().cubeAll(name, texture);
        simpleBlock(block.get(), model);
        simpleBlockItem(block.get(), model);
    }
}