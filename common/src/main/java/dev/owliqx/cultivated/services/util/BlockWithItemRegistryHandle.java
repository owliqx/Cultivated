package dev.owliqx.cultivated.services.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public record BlockWithItemRegistryHandle<T extends Block>(
        RegistryHandle<? extends Block> block,
        RegistryHandle<? extends Item> item
) {
}
