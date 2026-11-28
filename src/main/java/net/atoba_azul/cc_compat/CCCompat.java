package net.atoba_azul.cc_compat;

import com.mojang.logging.LogUtils;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import com.teamabnormals.caverns_and_chasms.common.block.IngotLayer;
import net.atoba_azul.cc_compat.datagen.CCCompatDynamicResources;
import net.atoba_azul.cc_compat.registry.CCCompatBlockSubRegistryHelper;
import net.atoba_azul.cc_compat.registry.CCCompatBlocks;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

import javax.annotation.Nullable;

import static com.teamabnormals.caverns_and_chasms.common.block.IngotBlock.LAYERS;
import static com.teamabnormals.caverns_and_chasms.common.block.IngotBlock.TOP_INGOT;

@Mod(CCCompat.MOD_ID)
public class CCCompat {
    public static final String MOD_ID = "cc_compat";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final RegistryHelper REGISTRY_HELPER = RegistryHelper.create(MOD_ID, helper -> {
        helper.putSubHelper(Registries.BLOCK, new CCCompatBlockSubRegistryHelper(helper));
    });

    public CCCompat(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        CCCompatBlocks.HELPER.register(modEventBus);
        REGISTRY_HELPER.getItemSubHelper().register(modEventBus);
        if (PlatHelper.getPhysicalSide().isClient()) {
            CCCompatDynamicResources.client_init();
        }
        CCCompatDynamicResources.server_init();
    }

    public static int getIngotCount(BlockState state) {
        int top_layer = (state.getValue(TOP_INGOT) == IngotLayer.BOTH) ? 2 : 1;
        return (state.getValue(LAYERS) * 2) + top_layer;
    }

    public static BlockBehaviour.Properties copyProperties(ResourceLocation blockCopy) {
        @Nullable Block block = BuiltInRegistries.BLOCK.get(blockCopy);
        //We only want to copy the sound, light,  emissive rendering and strenght
        BlockState state = block.defaultBlockState();
        return BlockBehaviour.Properties.of().destroyTime(state.getDestroySpeed(null, null)).explosionResistance(state.getExplosionResistance(null, null, null)).sound(state.getSoundType()).lightLevel((blockstate) -> (int) Math.ceil(Mth.lerp(state.getLightEmission(null, null), 0, (float) getIngotCount(blockstate) / 8)));
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }
}
