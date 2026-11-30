package net.atoba_azul.cc_compat.datagen.asset_gen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.teamabnormals.caverns_and_chasms.common.block.IngotBlock;
import com.teamabnormals.caverns_and_chasms.common.block.IngotLayer;
import com.teamabnormals.caverns_and_chasms.core.other.tags.CCItemTags;
import net.atoba_azul.cc_compat.common.block.CompatIngotBlock;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;
import net.mehvahdjukaar.moonlight.api.resources.RPUtils;
import net.mehvahdjukaar.moonlight.api.resources.ResType;
import net.mehvahdjukaar.moonlight.api.resources.SimpleTagBuilder;
import net.mehvahdjukaar.moonlight.api.resources.StaticResource;
import net.mehvahdjukaar.moonlight.api.resources.pack.*;
import net.mehvahdjukaar.moonlight.api.resources.textures.TextureImage;
import net.mehvahdjukaar.moonlight.core.Moonlight;
import net.mehvahdjukaar.supplementaries.configs.CommonConfigs;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.apache.logging.log4j.Logger;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import static net.atoba_azul.cc_compat.CCCompat.MOD_ID;
import static net.atoba_azul.cc_compat.registries.CompatBlocks.ALL_INGOT_BLOCKS;

public class CCCompatDynamicResources {
    public static class ClientAssetsGenerator extends DynClientResourcesGenerator {
        public static final ClientAssetsGenerator INSTANCE = new ClientAssetsGenerator();

        public ClientAssetsGenerator() {
            super(new DynamicTexturePack(new ResourceLocation(MOD_ID, "generated_resources"), Pack.Position.TOP, false, false));
        }

        TextureImage getIngotTexture(ResourceManager manager, RegistryObject<Block> ingot) {
            try {
                return CCCompatTextureUtils.generateIngotTextures(manager, ingot);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


        @Override
        public void regenerateDynamicAssets(Consumer<ResourceGenTask> executor) {
            executor.accept(((manager, sink) -> {
                Set<String> modelsLoc = new HashSet<>();
                Set<String> otherModelsLoc = new HashSet<>();

                ALL_INGOT_BLOCKS.forEach(ingot -> {
                    ResourceLocation textureName = new ResourceLocation(MOD_ID, "block/" + ingot.getId().getPath());

                    sink.addTexture(textureName, getIngotTexture(manager, ingot));

                    JsonElement blockState = RPUtils.deserializeJson(new ByteArrayInputStream(StaticResource.getOrLog(manager, ResType.BLOCKSTATES.getPath("caverns_and_chasms:silver_ingot")).data));
                    modelsLoc.addAll(RPUtils.findAllResourcesInJsonRecursive(blockState, s -> s.equals("model")));


                    JsonElement newBlockState = blockState.deepCopy();
                    JsonObject oBlockState = newBlockState.getAsJsonObject();
                    JsonArray multipart = oBlockState.get("multipart").getAsJsonArray();

                    otherModelsLoc.addAll(RPUtils.findAllResourcesInJsonRecursive(multipart, s -> s.equals("model")));

                    multipart.forEach(key -> {
                        String oldModel = key.getAsJsonObject().get("apply").getAsJsonObject().get("model").getAsString();

                        String newModel = oldModel.replace("caverns_and_chasms", MOD_ID).replace("silver_ingot", ingot.getId().getPath());


                        key.getAsJsonObject().get("apply").getAsJsonObject().addProperty("model", newModel);
                    });

                    //model
                    modelsLoc.forEach((test) -> {
                        String modelId = test.split("ingot_")[1];

                        if (!sink.alreadyHasAssetAtLocation(manager, new ResourceLocation(MOD_ID, ingot.getId().getPath() + "_" + modelId))) {
                            JsonObject modelJson = new JsonObject();
                            modelJson.addProperty("parent", test);

                            JsonObject textures = new JsonObject();
                            textures.addProperty("ingot", textureName.toString());

                            modelJson.add("textures", textures);


                            sink.addBlockModel(new ResourceLocation(MOD_ID, ingot.getId().getPath() + "_" + modelId), modelJson);
                        }
                    });


                    sink.addBlockState(new ResourceLocation(MOD_ID, ingot.getId().getPath()), newBlockState);
                });
            }));
        }

        @Override
        public Logger getLogger() {
            return Moonlight.LOGGER;
        }
    }

    public static class ServerDataGenerator extends DynServerResourcesGenerator {
        public static final ServerDataGenerator INSTANCE = new ServerDataGenerator();
        private static final SimpleTagBuilder MINEABLE_PICKAXE_TAG = SimpleTagBuilder.of(BlockTags.MINEABLE_WITH_PICKAXE.location());
        private static final SimpleTagBuilder HIDDEN_TAG = SimpleTagBuilder.of(ResourceLocation.parse("c:hidden_from_recipe_viewers")); //for EMI
        private static final SimpleTagBuilder PLACEABLE_TAG = SimpleTagBuilder.of(CCItemTags.PLACEABLE_ITEMS);

        public ServerDataGenerator() {
            super(new DynamicDataPack(new ResourceLocation(MOD_ID, "generated_datapack")));
            this.dynamicPack.setGenerateDebugResources(PlatHelper.isDev() || CommonConfigs.General.DEBUG_RESOURCES.get());
            this.dynamicPack.addNamespaces("cc_compat", "c", "caverns_and_chasms", "minecraft");
        }

        @Override
        public void regenerateDynamicAssets(Consumer<ResourceGenTask> executor) {
            executor.accept((manager, sink) -> {
                ALL_INGOT_BLOCKS.forEach(block -> {
                    CompatIngotBlock ingotBlock = (CompatIngotBlock) block.get();

                    MINEABLE_PICKAXE_TAG.add(block.getId());
                    HIDDEN_TAG.add(block.getId().withSuffix("_placed"));

                    if (ForgeRegistries.ITEMS.containsKey(ingotBlock.getItemResourceLocation())) {
                        PLACEABLE_TAG.add(ingotBlock.getItemResourceLocation());

                        Item ingot = ForgeRegistries.ITEMS.getValue(ingotBlock.getItemResourceLocation());

                        LootTable.Builder table = LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(ingot).apply(List.of(1, 2, 3), i -> SetItemCountFunction.setCount(ConstantValue.exactly(i * 2)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(IngotBlock.LAYERS, i))))).when(ExplosionCondition.survivesExplosion()).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(IngotBlock.LAYERS, 0)).invert())).withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(ingot).apply(List.of(IngotLayer.BOTH), layer -> SetItemCountFunction.setCount(ConstantValue.exactly(2)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(IngotBlock.TOP_INGOT, layer))))).when(ExplosionCondition.survivesExplosion()));

                        sink.addLootTable(block.get(), table);
                    }
                });

                sink.addTag(MINEABLE_PICKAXE_TAG, Registries.BLOCK);
                sink.addTag(HIDDEN_TAG, Registries.ITEM);
                sink.addTag(PLACEABLE_TAG, Registries.ITEM);
            });
        }

        @Override
        public Logger getLogger() {
            return Moonlight.LOGGER;
        }
    }
}
