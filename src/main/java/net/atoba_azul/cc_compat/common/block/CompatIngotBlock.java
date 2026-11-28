package net.atoba_azul.cc_compat.common.block;

import com.teamabnormals.caverns_and_chasms.common.block.IngotBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import static net.atoba_azul.cc_compat.CCCompat.copyProperties;

public class CompatIngotBlock extends IngotBlock {
    private final ResourceLocation item_resource;

    public CompatIngotBlock(ResourceLocation item, ResourceLocation blockCopy) {
        super(() -> BuiltInRegistries.ITEM.containsKey(item) ? BuiltInRegistries.ITEM.get(item) : Items.BARRIER,
                BuiltInRegistries.BLOCK.containsKey(blockCopy) ? copyProperties(blockCopy) : BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));

        this.item_resource = item;
    }


    public CompatIngotBlock(ResourceLocation item) {
        super(() -> BuiltInRegistries.ITEM.containsKey(item) ? BuiltInRegistries.ITEM.get(item) : Items.BARRIER, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
        this.item_resource = item;
    }

    public ResourceLocation getItemResourceLocation() {
        return this.item_resource;
    }
}
