package com.hbm.items;

import com.hbm.lib.Reference;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Reference.MOD_ID);

    public static final RegistryObject<Item> ingot_uranium = ITEMS.register("ingot_uranium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_th232 = ITEMS.register("ingot_th232", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_u233 = ITEMS.register("ingot_u233", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_u235 = ITEMS.register("ingot_u235", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_u238 = ITEMS.register("ingot_u238", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_plutonium = ITEMS.register("ingot_plutonium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_pu239 = ITEMS.register("ingot_pu239", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_pu241 = ITEMS.register("ingot_pu241", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_am241 = ITEMS.register("ingot_am241", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_neptunium = ITEMS.register("ingot_neptunium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_polonium = ITEMS.register("ingot_polonium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_titanium = ITEMS.register("ingot_titanium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_cobalt = ITEMS.register("ingot_cobalt", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_copper = ITEMS.register("ingot_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_steel = ITEMS.register("ingot_steel", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_lead = ITEMS.register("ingot_lead", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_tungsten = ITEMS.register("ingot_tungsten", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ingot_graphite = ITEMS.register("ingot_graphite", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> billet_uranium = ITEMS.register("billet_uranium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> billet_th232 = ITEMS.register("billet_th232", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> billet_plutonium = ITEMS.register("billet_plutonium", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> nugget_uranium = ITEMS.register("nugget_uranium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> nugget_plutonium = ITEMS.register("nugget_plutonium", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> plate_steel = ITEMS.register("plate_steel", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> plate_titanium = ITEMS.register("plate_titanium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> plate_copper = ITEMS.register("plate_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> plate_lead = ITEMS.register("plate_lead", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> powder_uranium = ITEMS.register("powder_uranium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> powder_titanium = ITEMS.register("powder_titanium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> powder_coal = ITEMS.register("powder_coal", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> powder_lead = ITEMS.register("powder_lead", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> powder_sawdust = ITEMS.register("powder_sawdust", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> powder_steel = ITEMS.register("powder_steel", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> motor = ITEMS.register("motor", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> coil_copper = ITEMS.register("coil_copper", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> asbestos_cloth = ITEMS.register("asbestos_cloth", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> sulfur = ITEMS.register("sulfur", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> lithium = ITEMS.register("lithium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> niter = ITEMS.register("niter", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> lignite = ITEMS.register("lignite", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> fluorite = ITEMS.register("fluorite", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> cinnebar = ITEMS.register("cinnebar", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> hazmat_cloth = ITEMS.register("hazmat_cloth", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ducttape = ITEMS.register("ducttape", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> scrap = ITEMS.register("scrap", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> scrap_nuclear = ITEMS.register("scrap_nuclear", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> template_folder = ITEMS.register("template_folder", () -> new Item(new Item.Properties()));

    public static final List<RegistryObject<Item>> PARTS_TAB_ITEMS = List.of(
            ingot_uranium, ingot_th232, ingot_u233, ingot_u235, ingot_u238, ingot_plutonium,
            ingot_pu239, ingot_pu241, ingot_am241, ingot_neptunium, ingot_polonium, ingot_titanium,
            ingot_cobalt, ingot_copper, ingot_steel, ingot_lead, ingot_tungsten, ingot_graphite,
            billet_uranium, billet_th232, billet_plutonium,
            nugget_uranium, nugget_plutonium,
            plate_steel, plate_titanium, plate_copper, plate_lead,
            powder_uranium, powder_titanium, powder_coal, powder_lead, powder_sawdust, powder_steel,
            motor, coil_copper, asbestos_cloth,
            sulfur, lithium, niter, lignite, fluorite, cinnebar,
            hazmat_cloth, ducttape, scrap, scrap_nuclear
    );
}