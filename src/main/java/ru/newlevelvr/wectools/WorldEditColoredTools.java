package ru.newlevelvr.wectools;

import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLModContainer;
import net.minecraftforge.fml.loading.FMLLoader;
import ru.newlevelvr.wectools.item.Items;
import ru.newlevelvr.wectools.item.LegacyItems;
import ru.newlevelvr.wectools.item.TransitionalItems;

@Mod(ToolCatalog.MOD_ID)
public class WorldEditColoredTools {
    public WorldEditColoredTools() {
        var container = (FMLModContainer) ModList.get().getModContainerById(ToolCatalog.MOD_ID).orElseThrow();
        var modBus = container.getEventBus();
        switch (FMLLoader.versionInfo().mcVersion()) {
            case "1.18.2", "1.19", "1.19.1", "1.19.2" -> LegacyItems.register(modBus);
            case "1.19.3", "1.19.4" -> TransitionalItems.register(modBus);
            default -> Items.register(modBus);
        }
    }
}
