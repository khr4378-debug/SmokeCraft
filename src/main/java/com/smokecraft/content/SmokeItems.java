package com.smokecraft.content;

import com.smokecraft.SmokeCraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.core.Registry;

public final class SmokeItems {
    public static final Item CIGARETTE = register("cigarette");
    public static final Item MENTHOL_CIGARETTE = register("menthol_cigarette");
    public static final Item CIGAR = register("cigar");
    public static final Item VAPE = register("vape");
    public static final Item LIGHTER = register("lighter");

    private SmokeItems() {}

    private static Item register(String path) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(SmokeCraft.MOD_ID, path);
        return Registry.register(BuiltInRegistries.ITEM, id, new Item(new Item.Properties()));
    }

    public static void register() {
        SmokeCraft.LOGGER.info("Registered SmokeCraft items");
    }
}
