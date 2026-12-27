package ru.harpoon;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class HarpoonMod implements ModInitializer {
    public static final String MOD_ID = "harpoon";
    public static final Item GRAPPLING_HOOK = Registry.register(Registries.ITEM, id("grappling_hook"),
        new Item(new Item.Settings().maxCount(1).maxDamage(384)
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, id("grappling_hook")))));
    public static final Block STATIONARY_HARPOON = Registry.register(Registries.BLOCK, id("stationary_harpoon"),
        new Block(AbstractBlock.Settings.create().strength(4.0f, 6.0f).requiresTool()
            .registryKey(RegistryKey.of(RegistryKeys.BLOCK, id("stationary_harpoon")))));
    public static final Item STATIONARY_HARPOON_ITEM = Registry.register(Registries.ITEM, id("stationary_harpoon"),
        new BlockItem(STATIONARY_HARPOON, new Item.Settings()
            .registryKey(RegistryKey.of(RegistryKeys.ITEM, id("stationary_harpoon")))));
    public static Identifier id(String path) { return Identifier.of(MOD_ID, path); }
    @Override public void onInitialize() { }
}
