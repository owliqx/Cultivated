package dev.owliqx.cultivated.init;

import dev.owliqx.cultivated.services.Services;
import dev.owliqx.cultivated.services.util.RegistryHandle;
import net.minecraft.world.item.Item;

public final class CultivatedItems {
    private CultivatedItems() {}

    public static void load() {}

//    public static final RegistryHandle<Item> EXAMPLE_ITEM = Services.REGISTRY.registerItem("example_item", Item::new);
    public static final RegistryHandle<Item> EXAMPLE_ITEM = Services.REGISTRY.registerItem("example_item",
        properties -> new Item(properties));
    };
