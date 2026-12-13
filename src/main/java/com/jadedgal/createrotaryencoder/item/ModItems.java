package com.jadedgal.createrotaryencoder.item;

import com.jadedgal.createrotaryencoder.CreateRotaryEncoder;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateRotaryEncoder.MODID);

    public static final DeferredItem<Item> MULTIMETER = ITEMS.register("multimeter",
            () -> new Item(new Item.Properties()){}
    );

    public static void register(IEventBus bus){
        ITEMS.register(bus);
    }

}
