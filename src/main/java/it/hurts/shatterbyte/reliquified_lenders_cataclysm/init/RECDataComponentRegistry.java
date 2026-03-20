package it.hurts.shatterbyte.reliquified_lenders_cataclysm.init;

import it.hurts.shatterbyte.reliquified_lenders_cataclysm.ReliquifiedLendersCataclysm;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RECDataComponentRegistry {
    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, ReliquifiedLendersCataclysm.MOD_ID);

    public static void register(IEventBus bus) {
        DATA_COMPONENTS.register(bus);
    }
}
