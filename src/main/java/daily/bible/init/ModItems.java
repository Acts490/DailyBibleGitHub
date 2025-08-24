package daily.bible.init;

import daily.bible.Dailybible;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

    // Daily Bible
    public static  final Item DAILY_BIBLE = registerItem("daily_bible", DailybibleItem::new, new Item.Settings());

    // Golden Cross
    public static  final Item GOLDEN_CROSS = registerItem("golden_cross", Item::new, new Item.Settings());

    // Test Item
    // public static  final Item TEST_ITEM = registerItem("test_item", Item::new, new Item.Settings());

    public static Item registerItem(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
        final RegistryKey<Item> registryKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Dailybible.MOD_ID, name));
        return Items.register(registryKey, factory, settings);
    }

    private static void customIngredients(FabricItemGroupEntries entries) {
        entries.add(DAILY_BIBLE);
        entries.add(GOLDEN_CROSS);
    }

    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(ModItems::customIngredients);

        Dailybible.LOGGER.info("Registered Mod Items for " + Dailybible.MOD_ID);
    }
}
