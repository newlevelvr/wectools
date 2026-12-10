package ru.newlevelvr.wectools.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.newlevelvr.wectools.ToolCatalog;

public final class LegacyItems {
    private static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ToolCatalog.MOD_ID);
    private static final RegistryObject<Item> WAND =
            RegistryObject.create(new ResourceLocation(ToolCatalog.MOD_ID, ToolCatalog.WAND), ForgeRegistries.ITEMS);

    private LegacyItems() {}

    public static void register(IEventBus modBus) {
        var tab = new CreativeModeTab(ToolCatalog.TAB_NAME) {
            @Override
            public ItemStack makeIcon() {
                return new ItemStack(WAND.get());
            }
        };
        for (String id : ToolCatalog.ITEM_IDS) {
            ITEMS.register(id, () -> new Item(new Item.Properties().stacksTo(1).tab(tab)));
        }
        ITEMS.register(modBus);
    }
}
