package ru.newlevelvr.wectools.item;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.newlevelvr.wectools.ToolCatalog;

import java.util.List;

public final class TransitionalItems {
    private final DeferredRegister<Item> registry =
            DeferredRegister.create(ForgeRegistries.ITEMS, ToolCatalog.MOD_ID);
    private final List<RegistryObject<Item>> items = ToolCatalog.ITEM_IDS.stream()
            .map(id -> registry.register(id, () -> new Item(new Item.Properties().stacksTo(1))))
            .toList();
    private final RegistryObject<Item> wand =
            RegistryObject.create(new ResourceLocation(ToolCatalog.MOD_ID, ToolCatalog.WAND), ForgeRegistries.ITEMS);
    private CreativeModeTab tab;

    private TransitionalItems() {}

    public static void register(IEventBus modBus) {
        var items = new TransitionalItems();
        items.registry.register(modBus);
        modBus.addListener(items::registerTab);
        modBus.addListener(items::buildTabContents);
    }

    private void registerTab(CreativeModeTabEvent.Register event) {
        tab = event.registerCreativeModeTab(new ResourceLocation(ToolCatalog.MOD_ID, ToolCatalog.TAB_ID),
                builder -> builder.title(Component.translatable(ToolCatalog.TAB_TRANSLATION_KEY))
                        .icon(() -> new ItemStack(wand.get())));
    }

    private void buildTabContents(CreativeModeTabEvent.BuildContents event) {
        if (event.getTab() == tab) {
            items.forEach(event::accept);
        }
    }
}
