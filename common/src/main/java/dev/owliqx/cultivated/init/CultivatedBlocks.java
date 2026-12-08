package dev.owliqx.cultivated.init;

import dev.owliqx.cultivated.services.Services;
import dev.owliqx.cultivated.services.util.BlockWithItemRegistryHandle;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

public final class CultivatedBlocks {
    private CultivatedBlocks() {
    }

    public static void load() {
    }

    public static final BlockWithItemRegistryHandle<Block> EXAMPLE_BLOCK = Services.REGISTRY.registerBlockWithItem("example_block",
            properties -> new Block(properties.requiresCorrectToolForDrops()),
            ((block, properties) -> new BlockItem(block, properties)));

}
