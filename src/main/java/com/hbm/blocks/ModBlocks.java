package com.hbm.blocks;

import com.hbm.api.tooltip.ExplosionTooltipRegistry;
import com.hbm.items.ModItems;
import com.hbm.lib.Reference;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Reference.MOD_ID);

    public static final RegistryObject<Block> CONCRETE = registerBlock("concrete",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 140.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> CONCRETE_ASBESTOS = registerBlock("concrete_asbestos",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 150.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> ASPHALT = registerBlock("asphalt",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 120.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> GLASS_BORON = registerBlock("glass_boron",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(0.3F, 0.0F)
                    .sound(SoundType.GLASS)
                    .noOcclusion()
                    .isValidSpawn((state, level, pos, entity) -> false)
                    .isRedstoneConductor((state, level, pos) -> false)
                    .isSuffocating((state, level, pos) -> false)
                    .isViewBlocking((state, level, pos) -> false)));

    public static final RegistryObject<Block> BRICK_CONCRETE = registerBlock("brick_concrete",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 160.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_CONCRETE_BROKEN = registerBlock("brick_concrete_broken",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 45.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_CONCRETE_CRACKED = registerBlock("brick_concrete_cracked",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 60.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_CONCRETE_MARKED = registerBlock("brick_concrete_marked",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 160.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_CONCRETE_MOSSY = registerBlock("brick_concrete_mossy",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 160.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_FIRE = registerBlock("brick_fire",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 35.0F).sound(SoundType.NETHER_BRICKS).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_OBSIDIAN = registerBlock("brick_obsidian",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 120.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_LIGHT = registerBlock("brick_light",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 20.0F).sound(SoundType.STONE).lightLevel(state -> 15).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_ASBESTOS = registerBlock("brick_asbestos",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 1000.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_COMPOUND = registerBlock("brick_compound",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 400.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_DUCRETE = registerBlock("brick_ducrete",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 750.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BASALT = registerBlock("basalt",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BASALT_BRICK = registerBlock("basalt_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BASALT_POLISHED = registerBlock("basalt_polished",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BASALT_SMOOTH = registerBlock("basalt_smooth",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BASALT_TILES = registerBlock("basalt_tiles",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5.0F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> CONCRETE_REBAR = registerBlock("concrete_rebar",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(50.0F, 240.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> CONCRETE_PILLAR = registerBlock("concrete_pillar",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 180.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> ASPHALT_LIGHT = registerBlock("asphalt_light",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 120.0F).sound(SoundType.STONE).lightLevel(state -> 15).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> DUCRETE = registerBlock("ducrete",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(20.0F, 500.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    // ─── ГНЕЙС (Stone/Gneiss family) ─────────────────────────────
    public static final RegistryObject<Block> STONE_GNEISS = registerBlock("stone_gneiss",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.5F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> GNEISS_BRICK = registerBlock("gneiss_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.5F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> GNEISS_TILE = registerBlock("gneiss_tile",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.5F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    // ─── УСИЛЕННЫЕ (Reinforced family) ───────────────────────────
    public static final RegistryObject<Block> REINFORCED_BRICK = registerBlock("reinforced_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 300.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> REINFORCED_STONE = registerBlock("reinforced_stone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 100.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> REINFORCED_DUCRETE = registerBlock("reinforced_ducrete",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(20.0F, 1000.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> REINFORCED_LIGHT = registerBlock("reinforced_light",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 80.0F).sound(SoundType.STONE)
                    .lightLevel(state -> 15).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> REINFORCED_SAND = registerBlock("reinforced_sand",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 40.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    // ─── МЕТЕОРИТ (Meteor family) ────────────────────────────────
    public static final RegistryObject<Block> BLOCK_METEOR = registerBlock("block_meteor",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLOCK_METEOR_COBBLE = registerBlock("block_meteor_cobble",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLOCK_METEOR_BROKEN = registerBlock("block_meteor_broken",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLOCK_METEOR_MOLTEN = registerBlock("block_meteor_molten",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE)
                    .lightLevel(state -> 11).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BLOCK_METEOR_TREASURE = registerBlock("block_meteor_treasure",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> METEOR_POLISHED = registerBlock("meteor_polished",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> METEOR_BRICK = registerBlock("meteor_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> METEOR_BRICK_MOSSY = registerBlock("meteor_brick_mossy",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> METEOR_BRICK_CRACKED = registerBlock("meteor_brick_cracked",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> METEOR_BRICK_CHISELED = registerBlock("meteor_brick_chiseled",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    // ─── ЛАБОРАТОРНАЯ ПЛИТКА (Lab tiles) ─────────────────────────
    public static final RegistryObject<Block> TILE_LAB = registerBlock("tile_lab",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.0F, 20.0F).sound(SoundType.GLASS)));
    public static final RegistryObject<Block> TILE_LAB_CRACKED = registerBlock("tile_lab_cracked",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.0F, 20.0F).sound(SoundType.GLASS)));
    public static final RegistryObject<Block> TILE_LAB_BROKEN = registerBlock("tile_lab_broken",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.0F, 20.0F).sound(SoundType.GLASS)));

    // ─── ДЖУНГЛЕВЫЕ КИРПИЧИ (Jungle bricks) ─────────────────────
    public static final RegistryObject<Block> BRICK_JUNGLE = registerBlock("brick_jungle",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_JUNGLE_CRACKED = registerBlock("brick_jungle_cracked",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_JUNGLE_LAVA = registerBlock("brick_jungle_lava",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE)
                    .lightLevel(state -> 5).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_JUNGLE_OOZE = registerBlock("brick_jungle_ooze",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE)
                    .lightLevel(state -> 5).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> BRICK_JUNGLE_MYSTIC = registerBlock("brick_jungle_mystic",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE)
                    .lightLevel(state -> 5).requiresCorrectToolForDrops()));

    // ─── CMB-КИРПИЧ (CMB bricks) ────────────────────────────────
    public static final RegistryObject<Block> CMB_BRICK = registerBlock("cmb_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(25.0F, 5000.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> CMB_BRICK_REINFORCED = registerBlock("cmb_brick_reinforced",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(25.0F, 50000.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    // ─── КОЛОННЫ (Column blocks) ─────────────────────────────────
    public static final RegistryObject<Block> GNEISS_CHISELED = registerBlock("gneiss_chiseled",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.5F, 10.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> METEOR_PILLAR = registerBlock("meteor_pillar",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> METEOR_BATTERY = registerBlock("meteor_battery",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(15.0F, 360.0F).sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final RegistryObject<StairBlock> REINFORCED_STONE_STAIRS = registerBlock("reinforced_stone_stairs",
            () -> new StairBlock(REINFORCED_STONE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(REINFORCED_STONE.get())));
    public static final RegistryObject<StairBlock> REINFORCED_BRICK_STAIRS = registerBlock("reinforced_brick_stairs",
            () -> new StairBlock(REINFORCED_BRICK.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(REINFORCED_BRICK.get())));

    public static final RegistryObject<SlabBlock> BRICK_SLAB_REINFORCED_STONE = registerBlock("brick_slab.reinforced_stone",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(REINFORCED_STONE.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_REINFORCED_BRICK = registerBlock("brick_slab.reinforced_brick",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(REINFORCED_BRICK.get())));

    public static final RegistryObject<StairBlock> ASPHALT_STAIRS = registerBlock("asphalt_stairs",
            () -> new StairBlock(ASPHALT.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(ASPHALT.get())));
    public static final RegistryObject<StairBlock> CONCRETE_STAIRS = registerBlock("concrete_stairs",
            () -> new StairBlock(CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(CONCRETE.get())));
    public static final RegistryObject<StairBlock> CONCRETE_ASBESTOS_STAIRS = registerBlock("concrete_asbestos_stairs",
            () -> new StairBlock(CONCRETE_ASBESTOS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(CONCRETE_ASBESTOS.get())));
    public static final RegistryObject<StairBlock> DUCRETE_STAIRS = registerBlock("ducrete_stairs",
            () -> new StairBlock(DUCRETE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(DUCRETE.get())));
    public static final RegistryObject<StairBlock> BRICK_CONCRETE_STAIRS = registerBlock("brick_concrete_stairs",
            () -> new StairBlock(BRICK_CONCRETE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_CONCRETE.get())));
    public static final RegistryObject<StairBlock> BRICK_CONCRETE_BROKEN_STAIRS = registerBlock("brick_concrete_broken_stairs",
            () -> new StairBlock(BRICK_CONCRETE_BROKEN.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_CONCRETE_BROKEN.get())));
    public static final RegistryObject<StairBlock> BRICK_CONCRETE_CRACKED_STAIRS = registerBlock("brick_concrete_cracked_stairs",
            () -> new StairBlock(BRICK_CONCRETE_CRACKED.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_CONCRETE_CRACKED.get())));
    public static final RegistryObject<StairBlock> BRICK_CONCRETE_MOSSY_STAIRS = registerBlock("brick_concrete_mossy_stairs",
            () -> new StairBlock(BRICK_CONCRETE_MOSSY.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_CONCRETE_MOSSY.get())));
    public static final RegistryObject<StairBlock> BRICK_FIRE_STAIRS = registerBlock("brick_fire_stairs",
            () -> new StairBlock(BRICK_FIRE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_FIRE.get())));
    public static final RegistryObject<StairBlock> BRICK_OBSIDIAN_STAIRS = registerBlock("brick_obsidian_stairs",
            () -> new StairBlock(BRICK_OBSIDIAN.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_OBSIDIAN.get())));
    public static final RegistryObject<StairBlock> BRICK_LIGHT_STAIRS = registerBlock("brick_light_stairs",
            () -> new StairBlock(BRICK_LIGHT.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_LIGHT.get())));
    public static final RegistryObject<StairBlock> BRICK_ASBESTOS_STAIRS = registerBlock("brick_asbestos_stairs",
            () -> new StairBlock(BRICK_ASBESTOS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_ASBESTOS.get())));
    public static final RegistryObject<StairBlock> BRICK_COMPOUND_STAIRS = registerBlock("brick_compound_stairs",
            () -> new StairBlock(BRICK_COMPOUND.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_COMPOUND.get())));
    public static final RegistryObject<StairBlock> BRICK_DUCRETE_STAIRS = registerBlock("brick_ducrete_stairs",
            () -> new StairBlock(BRICK_DUCRETE.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(BRICK_DUCRETE.get())));

    public static final RegistryObject<SlabBlock> CONCRETE_SLAB_CONCRETE = registerBlock("concrete_slab.concrete",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(CONCRETE.get())));
    public static final RegistryObject<SlabBlock> CONCRETE_SLAB_ASPHALT = registerBlock("concrete_slab.asphalt",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(ASPHALT.get())));
    public static final RegistryObject<SlabBlock> CONCRETE_SLAB_CONCRETE_ASBESTOS = registerBlock("concrete_slab.concrete_asbestos",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(CONCRETE_ASBESTOS.get())));
    public static final RegistryObject<SlabBlock> CONCRETE_SLAB_DUCRETE = registerBlock("concrete_slab.ducrete",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(DUCRETE.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_CONCRETE = registerBlock("concrete_brick_slab.brick_concrete",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_CONCRETE.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_CONCRETE_BROKEN = registerBlock("concrete_brick_slab.brick_concrete_broken",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_CONCRETE_BROKEN.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_CONCRETE_CRACKED = registerBlock("concrete_brick_slab.brick_concrete_cracked",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_CONCRETE_CRACKED.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_CONCRETE_MOSSY = registerBlock("concrete_brick_slab.brick_concrete_mossy",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_CONCRETE_MOSSY.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_DUCRETE = registerBlock("concrete_brick_slab.brick_ducrete",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_DUCRETE.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_ASBESTOS = registerBlock("brick_slab.brick_asbestos",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_ASBESTOS.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_COMPOUND = registerBlock("brick_slab.brick_compound",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_COMPOUND.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_FIRE = registerBlock("brick_slab.brick_fire",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_FIRE.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_LIGHT = registerBlock("brick_slab.brick_light",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_LIGHT.get())));
    public static final RegistryObject<SlabBlock> BRICK_SLAB_OBSIDIAN = registerBlock("brick_slab.brick_obsidian",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(BRICK_OBSIDIAN.get())));

    public static final List<RegistryObject<Block>> CUBE_BLOCKS = List.of(
            BRICK_CONCRETE, BRICK_CONCRETE_BROKEN, BRICK_CONCRETE_CRACKED, BRICK_CONCRETE_MARKED, BRICK_CONCRETE_MOSSY,
            BRICK_FIRE, BRICK_OBSIDIAN, BRICK_LIGHT, BRICK_ASBESTOS, BRICK_COMPOUND, BRICK_DUCRETE,
            BASALT, BASALT_BRICK, BASALT_POLISHED, BASALT_SMOOTH, BASALT_TILES,
            CONCRETE_REBAR, ASPHALT_LIGHT, DUCRETE,
            STONE_GNEISS, GNEISS_BRICK, GNEISS_TILE,
            REINFORCED_BRICK, REINFORCED_STONE, REINFORCED_DUCRETE, REINFORCED_LIGHT, REINFORCED_SAND,
            BLOCK_METEOR, BLOCK_METEOR_COBBLE, BLOCK_METEOR_BROKEN, BLOCK_METEOR_MOLTEN, BLOCK_METEOR_TREASURE,
            METEOR_POLISHED, METEOR_BRICK, METEOR_BRICK_MOSSY, METEOR_BRICK_CRACKED, METEOR_BRICK_CHISELED,
            TILE_LAB, TILE_LAB_CRACKED, TILE_LAB_BROKEN,
            BRICK_JUNGLE, BRICK_JUNGLE_CRACKED, BRICK_JUNGLE_LAVA, BRICK_JUNGLE_OOZE, BRICK_JUNGLE_MYSTIC,
            CMB_BRICK, CMB_BRICK_REINFORCED
    );

    static {
        // ═══════════════════════════════════════════════════════
        // ВЗРЫВОУСТОЙЧИВЫЕ БЛОКИ (тултип "Blast Resistance")
        // Выводится фактическое значение сопротивления взрыву
        // ═══════════════════════════════════════════════════════
        ExplosionTooltipRegistry.register(CONCRETE);
        ExplosionTooltipRegistry.register(CONCRETE_STAIRS);
        ExplosionTooltipRegistry.register(CONCRETE_SLAB_CONCRETE);

        ExplosionTooltipRegistry.register(CONCRETE_ASBESTOS);
        ExplosionTooltipRegistry.register(CONCRETE_ASBESTOS_STAIRS);
        ExplosionTooltipRegistry.register(CONCRETE_SLAB_CONCRETE_ASBESTOS);

        ExplosionTooltipRegistry.register(ASPHALT);
        ExplosionTooltipRegistry.register(ASPHALT_STAIRS);
        ExplosionTooltipRegistry.register(CONCRETE_SLAB_ASPHALT);

        ExplosionTooltipRegistry.register(ASPHALT_LIGHT);

        ExplosionTooltipRegistry.register(DUCRETE);
        ExplosionTooltipRegistry.register(DUCRETE_STAIRS);
        ExplosionTooltipRegistry.register(CONCRETE_SLAB_DUCRETE);

        ExplosionTooltipRegistry.register(CONCRETE_REBAR);
        ExplosionTooltipRegistry.register(CONCRETE_PILLAR);

        // КИРПИЧИ
        ExplosionTooltipRegistry.register(BRICK_CONCRETE);
        ExplosionTooltipRegistry.register(BRICK_CONCRETE_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_CONCRETE);

        ExplosionTooltipRegistry.register(BRICK_CONCRETE_BROKEN);
        ExplosionTooltipRegistry.register(BRICK_CONCRETE_BROKEN_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_CONCRETE_BROKEN);

        ExplosionTooltipRegistry.register(BRICK_CONCRETE_CRACKED);
        ExplosionTooltipRegistry.register(BRICK_CONCRETE_CRACKED_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_CONCRETE_CRACKED);

        ExplosionTooltipRegistry.register(BRICK_CONCRETE_MARKED);

        ExplosionTooltipRegistry.register(BRICK_CONCRETE_MOSSY);
        ExplosionTooltipRegistry.register(BRICK_CONCRETE_MOSSY_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_CONCRETE_MOSSY);

        ExplosionTooltipRegistry.register(BRICK_DUCRETE);
        ExplosionTooltipRegistry.register(BRICK_DUCRETE_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_DUCRETE);

        ExplosionTooltipRegistry.register(BRICK_FIRE);
        ExplosionTooltipRegistry.register(BRICK_FIRE_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_FIRE);

        ExplosionTooltipRegistry.register(BRICK_OBSIDIAN);
        ExplosionTooltipRegistry.register(BRICK_OBSIDIAN_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_OBSIDIAN);

        ExplosionTooltipRegistry.register(BRICK_LIGHT);
        ExplosionTooltipRegistry.register(BRICK_LIGHT_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_LIGHT);

        ExplosionTooltipRegistry.register(BRICK_ASBESTOS);
        ExplosionTooltipRegistry.register(BRICK_ASBESTOS_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_ASBESTOS);

        ExplosionTooltipRegistry.register(BRICK_COMPOUND);
        ExplosionTooltipRegistry.register(BRICK_COMPOUND_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_COMPOUND);

        // УСИЛЕННЫЕ
        ExplosionTooltipRegistry.register(REINFORCED_BRICK);
        ExplosionTooltipRegistry.register(REINFORCED_STONE);
        ExplosionTooltipRegistry.register(REINFORCED_DUCRETE);
        ExplosionTooltipRegistry.register(REINFORCED_LIGHT);
        ExplosionTooltipRegistry.register(REINFORCED_SAND);
        ExplosionTooltipRegistry.register(REINFORCED_STONE_STAIRS);
        ExplosionTooltipRegistry.register(REINFORCED_BRICK_STAIRS);
        ExplosionTooltipRegistry.register(BRICK_SLAB_REINFORCED_STONE);
        ExplosionTooltipRegistry.register(BRICK_SLAB_REINFORCED_BRICK);

        // МЕТЕОРИТ
        ExplosionTooltipRegistry.register(BLOCK_METEOR);
        ExplosionTooltipRegistry.register(BLOCK_METEOR_COBBLE);
        ExplosionTooltipRegistry.register(BLOCK_METEOR_BROKEN);
        ExplosionTooltipRegistry.register(BLOCK_METEOR_MOLTEN);
        ExplosionTooltipRegistry.register(BLOCK_METEOR_TREASURE);
        ExplosionTooltipRegistry.register(METEOR_POLISHED);
        ExplosionTooltipRegistry.register(METEOR_BRICK);
        ExplosionTooltipRegistry.register(METEOR_BRICK_MOSSY);
        ExplosionTooltipRegistry.register(METEOR_BRICK_CRACKED);
        ExplosionTooltipRegistry.register(METEOR_BRICK_CHISELED);
        ExplosionTooltipRegistry.register(METEOR_PILLAR);
        ExplosionTooltipRegistry.register(METEOR_BATTERY);

        // ЛАБОРАТОРНАЯ ПЛИТКА
        ExplosionTooltipRegistry.register(TILE_LAB);
        ExplosionTooltipRegistry.register(TILE_LAB_CRACKED);
        ExplosionTooltipRegistry.register(TILE_LAB_BROKEN);

        // ДЖУНГЛЕВЫЕ КИРПИЧИ
        ExplosionTooltipRegistry.register(BRICK_JUNGLE);
        ExplosionTooltipRegistry.register(BRICK_JUNGLE_CRACKED);
        ExplosionTooltipRegistry.register(BRICK_JUNGLE_LAVA);
        ExplosionTooltipRegistry.register(BRICK_JUNGLE_OOZE);
        ExplosionTooltipRegistry.register(BRICK_JUNGLE_MYSTIC);

        // CMB
        ExplosionTooltipRegistry.register(CMB_BRICK);
        ExplosionTooltipRegistry.register(CMB_BRICK_REINFORCED);
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}