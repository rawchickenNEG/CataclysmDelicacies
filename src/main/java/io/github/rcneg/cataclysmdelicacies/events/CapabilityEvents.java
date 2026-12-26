package io.github.rcneg.cataclysmdelicacies.events;

import io.github.rcneg.cataclysmdelicacies.CataclysmDelicacies;
import io.github.rcneg.cataclysmdelicacies.init.ModBlockEntityTypes;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

/**
 * Exposes the mechanical cutting board's inherited inventory to automation.
 * <p>
 * Farmer's Delight registers its item handler capability only for its own
 * {@code BlockEntityType}. The mechanical cutting board uses a separate type,
 * so it must register the same inventory under its own type as well.
 */
@EventBusSubscriber(modid = CataclysmDelicacies.MODID)
public class CapabilityEvents
{
    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event)
    {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntityTypes.CUTTING_BOARD.get(),
                (cuttingBoard, side) -> cuttingBoard.getInventory());
    }
}
