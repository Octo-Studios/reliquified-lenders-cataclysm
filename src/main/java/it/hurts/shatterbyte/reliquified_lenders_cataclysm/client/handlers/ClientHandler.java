package it.hurts.shatterbyte.reliquified_lenders_cataclysm.client.handlers;

import it.hurts.shatterbyte.reliquified_lenders_cataclysm.ReliquifiedLendersCataclysm;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = ReliquifiedLendersCataclysm.MOD_ID, value = Dist.CLIENT)
public class ClientHandler {
    @SubscribeEvent
    public static void entityRenderers(EntityRenderersEvent.RegisterRenderers event) {

    }
}
