package net.atoba_azul.cc_compat.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.teamabnormals.caverns_and_chasms.common.block.IngotBlock;
import com.teamabnormals.caverns_and_chasms.common.block.IngotLayer;
import net.atoba_azul.cc_compat.common.block.CompatIngotBlock;
import net.mehvahdjukaar.moonlight.api.platform.PlatHelper;
import net.mehvahdjukaar.moonlight.api.platform.RegHelper;
import net.mehvahdjukaar.moonlight.api.resources.RPUtils;
import net.mehvahdjukaar.moonlight.api.resources.ResType;
import net.mehvahdjukaar.moonlight.api.resources.SimpleTagBuilder;
import net.mehvahdjukaar.moonlight.api.resources.StaticResource;
import net.mehvahdjukaar.moonlight.api.resources.pack.DynamicClientResourceProvider;
import net.mehvahdjukaar.moonlight.api.resources.pack.DynamicServerResourceProvider;
import net.mehvahdjukaar.moonlight.api.resources.pack.PackGenerationStrategy;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceGenTask;
import net.mehvahdjukaar.moonlight.api.resources.textures.TextureImage;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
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
import net.neoforged.neoforge.registries.DeferredBlock;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static net.atoba_azul.cc_compat.CCCompat.MOD_ID;
import static net.atoba_azul.cc_compat.registry.CCCompatBlocks.ALL_INGOT_BLOCKS;

public class CCCompatDynamicResources {
    public static void client_init() {
        RegHelper.registerDynamicResourceProvider(new ClientAssetsGenerator());
    }

    public static void server_init() {
        RegHelper.registerDynamicResourceProvider(new ServerDynamicResources());
    }

    private static void addEntry(JsonObject values, Supplier<Item> from, String key, Supplier<Block> to) {
        JsonObject entry = new JsonObject();
        entry.addProperty(key, BuiltInRegistries.BLOCK.getKey(to.get()).toString());
        values.add(BuiltInRegistries.ITEM.getKey(from.get()).toString(), entry);
    }

    private static JsonObject dataMap(JsonObject values) {
        JsonObject json = new JsonObject();
        json.add("values", values);
        return json;
    }

    public static class ServerDynamicResources extends DynamicServerResourceProvider {
        protected ServerDynamicResources() {
            super(ResourceLocation.fromNamespaceAndPath(MOD_ID, "ingot_loot_tables"), PackGenerationStrategy.CACHED);
        }

        @Override
        protected Collection<String> gatherSupportedNamespaces() {
            return List.of("cc_compat", "minecraft", "neoforge", "caverns_and_chasms");
        }

        @Override
        public boolean needsToRegenerate() {
            return super.needsToRegenerate() || PlatHelper.isDev();
        }

        @Override
        protected void regenerateDynamicAssets(Consumer<ResourceGenTask> consumer) {
            consumer.accept((manager, sink) -> {
                //Tags
                SimpleTagBuilder pickaxeTagBuilder = SimpleTagBuilder.of(BlockTags.MINEABLE_WITH_PICKAXE.location());
                SimpleTagBuilder hiddenTagBuilder = SimpleTagBuilder.of(ResourceLocation.parse("c:hidden_from_recipe_viewers"));
                JsonObject placeables = new JsonObject();


                for (DeferredBlock<Block> block : ALL_INGOT_BLOCKS) {
                    //LOOT TABLES
                    CompatIngotBlock ingotBlock = (CompatIngotBlock) block.get();
                    Item ingot = BuiltInRegistries.ITEM.get(ingotBlock.getItemResourceLocation());

                    if (BuiltInRegistries.ITEM.containsKey(ingotBlock.getItemResourceLocation())) {
                        LootTable.Builder table = LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(ingot).apply(List.of(1, 2, 3), i -> SetItemCountFunction.setCount(ConstantValue.exactly(i * 2)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(IngotBlock.LAYERS, i))))).when(ExplosionCondition.survivesExplosion()).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(IngotBlock.LAYERS, 0)).invert()))

                                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(ingot).apply(List.of(IngotLayer.BOTH), layer -> SetItemCountFunction.setCount(ConstantValue.exactly(2)).when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block.get()).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(IngotBlock.TOP_INGOT, layer))))).when(ExplosionCondition.survivesExplosion()));

                        sink.addLootTable(block.get(), table);


                        addEntry(placeables, () -> ingot, "placed_item", block);
                    }

                    //TAGS
                    pickaxeTagBuilder.addEntry(block.getId());
                    hiddenTagBuilder.addEntry(block.getId());

                    sink.addJson(ResourceLocation.fromNamespaceAndPath("caverns_and_chasms", "data_maps/item/placeable_items"), dataMap(placeables), ResType.JSON);
                }

                sink.addTag(pickaxeTagBuilder, Registries.BLOCK);
                sink.addTag(hiddenTagBuilder, Registries.BLOCK);
                sink.addTag(hiddenTagBuilder, Registries.ITEM);

            });
        }
    }

    public static class ClientAssetsGenerator extends DynamicClientResourceProvider {
        protected ClientAssetsGenerator() {
            super(ResourceLocation.fromNamespaceAndPath(MOD_ID, "ingot_textures"), PackGenerationStrategy.CACHED);
        }

        @Override
        protected Collection<String> gatherSupportedNamespaces() {
            return List.of("cc_compat", "minecraft", "neoforge", "caverns_and_chasms");
        }

        TextureImage getIngotTexture(ResourceManager manager, DeferredBlock<Block> ingot) {
            try {
                return CCCompatTextureUtils.generateIngotTextures(manager, ingot);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override
        protected void regenerateDynamicAssets(Consumer<ResourceGenTask> executor) {

            executor.accept(((manager, sink) -> {

                Set<String> modelsLoc = new HashSet<>();
                Set<String> otherModelsLoc = new HashSet<>();

                ALL_INGOT_BLOCKS.forEach(ingot -> {
                    ResourceLocation blockTexture = ResourceLocation.fromNamespaceAndPath(MOD_ID, "block/" + ingot.getId().getPath());

                    sink.addTexture(blockTexture, getIngotTexture(manager, ingot));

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

                        if (!sink.alreadyHasAssetAtLocation(manager, ResourceLocation.fromNamespaceAndPath(MOD_ID, ingot.getId().getPath() + "_" + modelId))) {

                            JsonObject modelJson = new JsonObject();
                            modelJson.addProperty("parent", test);

                            JsonObject textures = new JsonObject();
                            textures.addProperty("ingot", blockTexture.toString());

                            modelJson.add("textures", textures);


                            sink.addBlockModel(ResourceLocation.fromNamespaceAndPath(MOD_ID, ingot.getId().getPath() + "_" + modelId), modelJson);
                        }
                    });

                    sink.addBlockState(ResourceLocation.fromNamespaceAndPath(MOD_ID, ingot.getId().getPath()), newBlockState);
                });
            }));
        }
    }
}
