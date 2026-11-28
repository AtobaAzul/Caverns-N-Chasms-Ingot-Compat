package net.atoba_azul.cc_compat.registry;

import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.function.Supplier;

public class CCCompatBlockSubRegistryHelper extends BlockSubRegistryHelper {
    public CCCompatBlockSubRegistryHelper(RegistryHelper parent) {
        super(parent);
    }

    public <B extends Block> DeferredBlock<B> createPlacedItem(String name, Supplier<? extends B> supplier) {
        DeferredBlock<B> block = this.deferredRegister.register(name, supplier);
        this.itemRegister.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }
}
