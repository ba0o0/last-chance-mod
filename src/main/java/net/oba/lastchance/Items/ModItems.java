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

import java.util.ArrayList;
import java.util.function.Function;

public class ModItems {
    // Array to hold all items
    public static final ArrayList<Item> ALL_ITEMS = new ArrayList<>();

    // Registering Item

    // Item: Guardian Angel
    // Attributes: Stack size of 1
    //             Allows the option to revive once dead
    //             Has to be in inventory to revive yourself
    //             Can also bring another player back to life if used in multiplayer
    // breif: Item is used to revive another player or yourself in a Hardcore playthrough.
    //      This is different from a Totem of Undying as you can still end your run with a totem of undying.
    //      This was mod was made to make multiplayer hardcore servers a bit more enjoyment and practicality as
    //      once a person dies in a Hardcore multiplayer world they are excluded from the world while other players
    //      live on. This mod give those players that are playing the ablility to bring the dead teamate back to life.
    public static final Item GUARDIAN_ANGEL = registerItem("guardian_angel",
            Item::new, new Item.Properties()
                    .stacksTo(1));

    // Item: Guardian Angel
    // Attributes: Stack size of 1
    // breif: Used in order to craft the Guardian Angel Item
    public static final Item GUARDIAN_WINGS = registerItem("guardian_wings",
            Item::new, new Item.Properties()
                    .stacksTo(1));

    // Initializing modded items for LastChance mod
    public static void initModItems(){
        // Log the item that is initialized
        LastChance.LOGGER.info("Initializing Mod Items for: " + LastChance.MOD_ID);

        // Iterate and add all items into creative mode
        for(Item item : ALL_ITEMS ){
            CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                    .register((creativeTab)-> creativeTab.accept(item));
        }
    }

    // Helper function to help register Mod Items
    public static <T extends Item> T registerItem(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(LastChance.MOD_ID, name));

        // Create the item instance.
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        // Add item into ALL_ITEMS array
        ALL_ITEMS.add(item);
        return item;
    }
}
