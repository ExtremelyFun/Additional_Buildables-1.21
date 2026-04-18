package net.extremelyfun.additional_buildables.Item;

import net.extremelyfun.additional_buildables.AdditionalBuildables;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item PLACEHOLDERITEM = reisterItem("placeholder_item", new Item(new Item.Settings()));

    private static Item reisterItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(AdditionalBuildables.MOD_ID, name), item);
    }

    public static void registerModItems(){
        AdditionalBuildables.LOGGER.info("Registering Mod Items for" + AdditionalBuildables.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(PLACEHOLDERITEM);
        });
    }
}
