package ru.newlevelvr.wectools;

import java.util.ArrayList;
import java.util.List;

public final class ToolCatalog {
    public static final String MOD_ID = "wectools";
    public static final String TAB_ID = "tools";
    public static final String TAB_NAME = MOD_ID + "." + TAB_ID;
    public static final String TAB_TRANSLATION_KEY = "itemGroup." + TAB_NAME;
    public static final String WAND = "wand";

    private static final List<String> COLORS = List.of(
            "gray", "lightgray", "white", "candle", "brown", "copper", "orange", "yellow", "lime",
            "green", "cyan", "lightblue", "blue", "black", "purple", "violet", "pink", "red"
    );
    private static final List<String> TOOLS = List.of(
            "wooden_pickaxe", "wooden_axe", "wooden_shovel", "wooden_hoe", "stick"
    );

    public static final List<String> ITEM_IDS = itemIds();

    private ToolCatalog() {}

    private static List<String> itemIds() {
        List<String> ids = new ArrayList<>();
        for (String tool : TOOLS) {
            for (String color : COLORS) {
                ids.add(tool + "_" + color);
            }
        }
        ids.add(WAND);
        return List.copyOf(ids);
    }
}
