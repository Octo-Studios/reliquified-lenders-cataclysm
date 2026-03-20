package it.hurts.shatterbyte.reliquified_lenders_cataclysm.init;

import it.hurts.shatterbyte.reliquified_lenders_cataclysm.ReliquifiedLendersCataclysm;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RECItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(BuiltInRegistries.ITEM, ReliquifiedLendersCataclysm.MOD_ID);

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
