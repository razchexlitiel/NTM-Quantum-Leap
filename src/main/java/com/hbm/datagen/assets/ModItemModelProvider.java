package com.hbm.datagen.assets;

import com.hbm.items.ModItems;
import com.hbm.lib.Reference;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Reference.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (RegistryObject<net.minecraft.world.item.Item> item : ModItems.PARTS_TAB_ITEMS) {
            simpleItem(item);
        }
        simpleItem(ModItems.template_folder);
    }

    private ItemModelBuilder simpleItem(RegistryObject<net.minecraft.world.item.Item> item) {
        String name = item.getId().getPath();
        String texture = name;
        if (name.equals("niter")) {
            texture = "salpeter";
        }
        return withExistingParent(name,
                ResourceLocation.withDefaultNamespace("item/generated"))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "items/" + texture));
    }
}