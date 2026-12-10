package ru.newlevelvr.wectools.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import ru.newlevelvr.wectools.WorldEditColoredTools;

import java.util.ArrayList;
import java.util.List;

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

    public static final CreativeModeTab ITEM_GROUP = FabricCreativeModeTab.builder()
            .title(Component.translatable("itemGroup.wectools.tools"))
            .icon(() -> new ItemStack(getWand()))
            .displayItems((_, entries) -> ITEMS.forEach(entries::accept))
            .build();

    private static Item registerTool(String id) {
        var key = ResourceKey.create(Registries.ITEM, identifier(id));
        var properties = new Item.Properties().setId(key).stacksTo(1);
        var item = Registry.register(BuiltInRegistries.ITEM, key, new Item(properties));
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
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, identifier("tools"), ITEM_GROUP);
    }

    private static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(WorldEditColoredTools.MOD_ID, path);
    }
}
