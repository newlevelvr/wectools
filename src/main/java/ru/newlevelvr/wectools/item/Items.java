package ru.newlevelvr.wectools.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import ru.newlevelvr.wectools.WorldEditColoredTools;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Items {

    private static final List<String> COLORS = List.of(
            "gray", "lightgray", "white", "candle", "brown", "copper", "orange", "yellow", "lime",
            "green", "cyan", "lightblue", "blue", "black", "purple", "violet", "pink", "red"
    );
    private static final List<String> TOOLS = List.of(
            "wooden_pickaxe", "wooden_axe", "wooden_shovel", "wooden_hoe", "stick"
    );

    private static final List<Item> ITEMS = new ArrayList<>();

    private static Item wand;

    public static Item getWand() {
        return wand;
    }

    public static final ItemGroup ITEM_GROUP = FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup.wectools.tools"))
            .icon(() -> new ItemStack(getWand()))
            .entries((context, entries) -> ITEMS.forEach(entries::add))
            .build();

    private static Item registerTool(String id) {
        var key = RegistryKey.of(RegistryKeys.ITEM, identifier(id));
        var settings = new Item.Settings().registryKey(key).maxCount(1);
        var item = Registry.register(Registries.ITEM, key, new Item(settings));
        ITEMS.add(item);
        return item;
    }

    private static void registerToolGroup(String prefix) {
        for (String color : COLORS) {
            registerTool("%s_%s".formatted(prefix, color));
        }
    }

    public static void registerTools() {
        TOOLS.forEach(Items::registerToolGroup);
        wand = registerTool("wand");
        Registry.register(Registries.ITEM_GROUP, identifier("tools"), ITEM_GROUP);
    }

    private static Identifier identifier(String path) {
        return Objects.requireNonNull(Identifier.tryParse(WorldEditColoredTools.MOD_ID + ":" + path));
    }
}
