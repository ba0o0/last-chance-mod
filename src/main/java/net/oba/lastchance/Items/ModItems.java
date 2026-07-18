package net.oba.lastchance.Items;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import net.oba.lastchance.LastChance;

import java.util.function.Function;

public class ModItems {
    // Registering Items
    public static final Item GUARDIAN_ANGEL = registerItem("guardian_angel", Item::new, new Item.Properties());

    // Initializing modded items for LastChance mod
    public static void initModItems(){
        // Log the item that is initialized
        LastChance.LOGGER.info("Initializing Mod Items for: " + LastChance.MOD_ID);

        // Add item into creative mode
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register((creativeTab)-> creativeTab.accept(ModItems.GUARDIAN_ANGEL));
    }
    // Helper function to help register Mod Items
    public static <T extends Item> T registerItem(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(LastChance.MOD_ID, name));

        // Create the item instance.
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }
}
