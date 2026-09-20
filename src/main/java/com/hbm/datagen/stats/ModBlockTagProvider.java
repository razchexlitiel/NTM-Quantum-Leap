package com.hbm.datagen.stats;

import com.hbm.blocks.ModBlocks;
import com.hbm.lib.Reference;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {

    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Reference.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        var pickaxeTag = tag(BlockTags.MINEABLE_WITH_PICKAXE);
        var axeTag = tag(BlockTags.MINEABLE_WITH_AXE);
        var stoneTag = tag(BlockTags.NEEDS_STONE_TOOL);
        var ironTag = tag(BlockTags.NEEDS_IRON_TOOL);
        var diamondTag = tag(BlockTags.NEEDS_DIAMOND_TOOL);

        // --- БЛОКИ, КОТОРЫЕ ЛОМАЮТСЯ ТОПОРОМ (дерево и т.п.) ---
        // По умолчанию всё ломается каменной КИРКОЙ.
        // Сюда добавь деревянные блоки — они автоматически получат топор.
        Set<Block> axeToolBlocks = Set.of();

        // --- ОТДЕЛЬНЫЙ СПИСОК БЛОКОВ С ПОВЫШЕННЫМ ТИРОМ ---
        // Всё, чего нет в этих списках, добывается каменной киркой/топором.
        // Железная кирка:
        Set<Block> ironTierBlocks = Set.of(
                ModBlocks.CONCRETE_REBAR.get(),
                ModBlocks.REINFORCED_DUCRETE.get(),
                ModBlocks.CMB_BRICK.get()
        );
        // Алмазная кирка:
        Set<Block> diamondTierBlocks = Set.of(
                ModBlocks.CMB_BRICK_REINFORCED.get()
        );

        ModBlocks.BLOCKS.getEntries().forEach(entry -> {
            Block block = entry.get();

            if (axeToolBlocks.contains(block)) {
                axeTag.add(block);
            } else {
                pickaxeTag.add(block);
            }

            if (ironTierBlocks.contains(block)) {
                ironTag.add(block);
            } else if (diamondTierBlocks.contains(block)) {
                diamondTag.add(block);
            } else {
                stoneTag.add(block);
            }
        });
    }
}