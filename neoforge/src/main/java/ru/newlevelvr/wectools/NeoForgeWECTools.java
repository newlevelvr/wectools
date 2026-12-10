package ru.newlevelvr.wectools;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.LinkedHashMap;
import java.util.Map;

@Mod(ToolCatalog.MOD_ID)
public final class NeoForgeWECTools {
    public NeoForgeWECTools(IEventBus modBus) {
        var items = DeferredRegister.createItems(ToolCatalog.MOD_ID);
        Map<String, DeferredItem<Item>> tools = new LinkedHashMap<>();
        for (String id : ToolCatalog.ITEM_IDS) {
            tools.put(id, items.registerItem(id, properties -> new Item(properties.stacksTo(1))));
        }
        items.register(modBus);

        var tabs = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ToolCatalog.MOD_ID);
        tabs.register(ToolCatalog.TAB_ID, () -> CreativeModeTab.builder()
                .title(Component.translatable(ToolCatalog.TAB_TRANSLATION_KEY))
                .icon(() -> new ItemStack(tools.get(ToolCatalog.WAND).get()))
                .displayItems((parameters, entries) -> tools.values().forEach(tool -> entries.accept(tool.get())))
                .build());
        tabs.register(modBus);
    }
}
