package ru.newlevelvr.wectools.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import ru.newlevelvr.wectools.ToolCatalog;

import java.util.List;
import java.util.Objects;

public class Items {
    private static final ResourceLocation WAND = identifier(ToolCatalog.WAND);
    private static final List<ResourceLocation> ITEM_IDS = ToolCatalog.ITEM_IDS.stream()
            .map(Items::identifier)
            .toList();

    public static void register(IEventBus modBus) {
        modBus.addListener(Items::registerContent);
    }

    private static void registerContent(RegisterEvent event) {
        event.register(Registries.ITEM, registry -> ITEM_IDS.forEach(id ->
                registry.register(id, new Item(new Item.Properties().stacksTo(1)))));
        event.register(Registries.CREATIVE_MODE_TAB, identifier(ToolCatalog.TAB_ID), () -> CreativeModeTab.builder()
                .title(Component.translatable(ToolCatalog.TAB_TRANSLATION_KEY))
                .icon(() -> new ItemStack(ForgeRegistries.ITEMS.getDelegateOrThrow(WAND).value()))
                .displayItems((context, entries) -> ITEM_IDS.forEach(id ->
                        entries.accept(ForgeRegistries.ITEMS.getDelegateOrThrow(id).value())))
                .build());
    }

    private static ResourceLocation identifier(String path) {
        return Objects.requireNonNull(ResourceLocation.tryBuild(ToolCatalog.MOD_ID, path));
    }
}
