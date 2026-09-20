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

    /** Кубические блоки — только для датагена блокстейтов/моделей, НЕ для креатива. */
    public static final List<RegistryObject<Block>> CUBE_BLOCKS = List.of(
            BRICK_CONCRETE, BRICK_CONCRETE_BROKEN, BRICK_CONCRETE_CRACKED, BRICK_CONCRETE_MARKED, BRICK_CONCRETE_MOSSY,
            BRICK_FIRE, BRICK_OBSIDIAN, BRICK_LIGHT, BRICK_ASBESTOS, BRICK_COMPOUND, BRICK_DUCRETE,
            BASALT, BASALT_BRICK, BASALT_POLISHED, BASALT_SMOOTH, BASALT_TILES,
            CONCRETE_REBAR, ASPHALT_LIGHT, DUCRETE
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