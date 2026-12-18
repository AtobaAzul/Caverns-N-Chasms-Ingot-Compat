package net.atoba_azul.cc_compat.registries;

import net.atoba_azul.cc_compat.common.block.CompatIngotBlock;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static net.atoba_azul.cc_compat.CCCompat.MOD_ID;
import static net.atoba_azul.cc_compat.CCCompat.REGISTRY_HELPER;

@Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CompatBlocks {
    public static final CCCompatBlockSubRegistryHelper HELPER = REGISTRY_HELPER.getBlockSubHelper();

    /*
     * checklist
     * [x] Create
     * [x] Galosphere
     * [x] Iron's Spells
     * [x] Tinker's
     * [x] Oreganized
     * [x] Create Crafts & Additions
     * [x] Immersive Engineering
     * [x] Sculk Horde
     * [x] BiC
     * [x] Samurai Dynasty
     * [x] Gobber
     * [x] Malum
     * [x] Scorched Guns
     */

    public static final List<RegistryObject<Block>> ALL_INGOT_BLOCKS = List.of(
            // create
            ingotBlock("create:brass_ingot", "create:brass_block"),
            ingotBlock("create:zinc_ingot", "create:zinc_block"),

            // galosphere
            ingotBlock("galosphere:silver_ingot", "galosphere:silver_block"),
            ingotBlock("galosphere:palladium_ingot", "galosphere:palladium_block"),

            //irons
            ingotBlock("irons_spellbooks:arcane_ingot"),
            ingotBlock("irons_spellbooks:pyrium_ingot"),
            ingotBlock("irons_spellbooks:mithril_ingot"),

            //tconstruct
            ingotBlock("tconstruct:cobalt_ingot", "tconstruct:cobalt_block"),
            ingotBlock("tconstruct:steel_ingot", "tconstruct:steel_block"),
            ingotBlock("tconstruct:slimesteel_ingot", "tconstruct:slimesteel_block"),
            ingotBlock("tconstruct:amethyst_bronze_ingot", "tconstruct:amethyst_bronze_block"),
            ingotBlock("tconstruct:rose_gold_ingot", "tconstruct:rose_gold_block"),
            ingotBlock("tconstruct:pig_iron_ingot", "tconstruct:pig_iron_block"),
            ingotBlock("tconstruct:cinderslime_ingot", "tconstruct:cinderslime_block"),
            ingotBlock("tconstruct:queens_slime_ingot", "tconstruct:queens_slime_block"),
            ingotBlock("tconstruct:manyullyn_ingot", "tconstruct:manyullyn_block"),
            ingotBlock("tconstruct:hepatizon_ingot", "tconstruct:hepatizon_block"),
            ingotBlock("tconstruct:seared_brick", "tconstruct:seared_bricks"),
            ingotBlock("tconstruct:scorched_brick", "tconstruct:scorched_bricks"),

            //Supplementaries
            ingotBlock("supplementaries:ash_brick", "supplementaries:ash_bricks"),

            //oreganized
            ingotBlock("oreganized:lead_ingot"),
            ingotBlock("oreganized:silver_ingot", "oreganized:silver_block"),
            ingotBlock("oreganized:electrum_ingot"), //seemingly running into the same issue as lead :(

            //createaddition
            ingotBlock("createaddition:electrum_ingot"),

            //born_in_chaos_v1
            ingotBlock("born_in_chaos_v1:dark_metal_ingot", "born_in_chaos_v1:dark_metal_block"),

            //samurai_dynasty
            ingotBlock("samurai_dynasty:silver_ingot", "samurai_dynasty:silver_block"),
            ingotBlock("samurai_dynasty:steel_ingot", "samurai_dynasty:steel_block"), //why does it only have a block for steel and silver :sob:
            ingotBlock("samurai_dynasty:amethyst_ingot"),
            ingotBlock("samurai_dynasty:quartz_ingot"),

            //gobber2
            ingotBlock("gobber2:gobber2_ingot", "gobber2:gobber2_block"),
            ingotBlock("gobber2:gobber2_ingot_nether", "gobber2:gobber2_block_nether"),
            ingotBlock("gobber2:gobber2_ingot_end", "gobber2:gobber2_block_end"),

            //malum
            ingotBlock("malum:hallowed_gold_ingot", "malum:block_of_hallowed_gold"),
            ingotBlock("malum:soul_stained_steel_ingot", "malum:block_of_soul_stained_steel"),
            ingotBlock("malum:malignant_pewter_ingot", "malum:block_of_malignant_pewter"),

            //immersive engineering
            ingotBlock("immersiveengineering:ingot_hop_graphite"),
            ingotBlock("immersiveengineering:ingot_aluminum", "immersiveengineering:storage_aluminum"),
            ingotBlock("immersiveengineering:ingot_lead", "immersiveengineering:storage_lead"),
            ingotBlock("immersiveengineering:ingot_silver", "immersiveengineering:storage_silver"),
            ingotBlock("immersiveengineering:ingot_nickel", "immersiveengineering:storage_nickel"),
            ingotBlock("immersiveengineering:ingot_uranium", "immersiveengineering:storage_uranium"),
            ingotBlock("immersiveengineering:ingot_constantan", "immersiveengineering:storage_constantan"),
            ingotBlock("immersiveengineering:ingot_electrum", "immersiveengineering:storage_electrum"),
            ingotBlock("immersiveengineering:ingot_steel", "immersiveengineering:storage_steel"),

            //scguns
            ingotBlock("scguns:scorched_ingot", "scguns:scorched_block"),
            ingotBlock("scguns:anthralite_ingot", "scguns:anthralite_block"),
            ingotBlock("scguns:treated_iron_ingot", "scguns:treated_iron_block"),
            ingotBlock("scguns:treated_brass_ingot", "scguns:treated_brass_block"),
            ingotBlock("scguns:diamond_steel_ingot", "scguns:diamond_steel_block"),
            ingotBlock("scguns:depleted_diamond_steel_ingot", "scguns:diamond_steel_block"),

            //SH
            ingotBlock("sculkhorde:ferriscite"),

            //cataclysm
            ingotBlock("cataclysm:cursium_ingot", "cataclysm:cursium_block"),
            ingotBlock("cataclysm:ignitium_ingot", "cataclysm:ignitium_block"),
            ingotBlock("cataclysm:black_steel_ingot", "cataclysm:black_steel_block"),
            ingotBlock("cataclysm:ancient_metal_ingot", "cataclysm:ancient_metal_block"),
            ingotBlock("cataclysm:witherite_ingot", "cataclysm:witherite_block"),

            //thermal
            ingotBlock("thermal:tin_ingot", "thermal:tin_block"),
            ingotBlock("thermal:nickel_ingot", "thermal:nickel_block"),
            ingotBlock("thermal:bronze_ingot", "thermal:bronze_block"),
            ingotBlock("thermal:invar_ingot", "thermal:invar_block"),
            ingotBlock("thermal:silver_ingot", "thermal:silver_block"),
            ingotBlock("thermal:lead_ingot", "thermal:lead_block"),
            ingotBlock("thermal:constantan_ingot", "thermal:constantan_block"),
            ingotBlock("thermal:lumium_ingot", "thermal:lumium_block"),
            ingotBlock("thermal:electrum_ingot", "thermal:electrum_block"),
            ingotBlock("thermal:enderium_ingot", "thermal:enderium_block"),
            ingotBlock("thermal:signalum_ingot", "thermal:signalum_block"),

            //thermal integration, technically a seperate mod
            ingotBlock("thermal:steel_ingot", "thermal:steel_block"),
            ingotBlock("thermal:rose_gold_ingot", "thermal:rose_gold_block"),

            //metal works
            ingotBlock("metal_works:tin_ingot", "thermal:tin_block"),
            ingotBlock("metal_works:bronze_ingot", "thermal:bronze_block"),
            ingotBlock("metal_works:rose_gold_ingot", "thermal:rose_gold_block"),

            //ad astra
            ingotBlock("ad_astra:steel_ingot", "ad_astra:steel_block"),
            ingotBlock("ad_astra:etrium_ingot", "ad_astra:etrium_block"),
            ingotBlock("ad_astra:desh_ingot", "ad_astra:desh_block"),
            ingotBlock("ad_astra:ostrum_ingot", "ad_astra:ostrum_block"),
            ingotBlock("ad_astra:calorite_ingot", "ad_astra:calorite_block"),

            //mekanism
            ingotBlock("mekanism:ingot_bronze", "mekanism:block_bronze"),
            ingotBlock("mekanism:ingot_refined_obsidian", "mekanism:block_refined_obsidian"),
            ingotBlock("mekanism:ingot_refined_glowstone", "mekanism:block_refined_glowstone"),
            ingotBlock("mekanism:ingot_steel", "mekanism:block_steel"),
            ingotBlock("mekanism:ingot_osmium", "mekanism:block_osmium"),
            ingotBlock("mekanism:ingot_tin", "mekanism:block_tin"),
            ingotBlock("mekanism:ingot_lead", "mekanism:block_lead"),
            ingotBlock("mekanism:ingot_uranium", "mekanism:block_uranium"),


            //alex"s caves
            ingotBlock("alexscaves:scarlet_neodymium_ingot", "alexscaves:block_of_scarlet_neodymium"),
            ingotBlock("alexscaves:azure_neodymium_ingot", "alexscaves:block_of_azure_neodymium"),
            ingotBlock("alexscaves:cinder_brick", "alexscaves:cinder_block"),

            //deeper and darker
            ingotBlock("deeperdarker:grime_brick", "deeperdarker:sculk_grime_bricks"),

            //create alloyed
            ingotBlock("alloyed:steel_ingot", "alloyed:steel_block"),
            ingotBlock("alloyed:bronze_ingot", "alloyed:bronze_block"),

            //nourished nether aka netherific
            ingotBlock("nourished_nether:necronium_ingot", "nourished_nether:necronium_block"),
            ingotBlock("nourished_nether:red_nether_brick", "minecraft:red_nether_bricks"),
            ingotBlock("nourished_nether:warped_nether_brick", "nourished_nether:warped_bricks"),
            ingotBlock("nourished_nether:sludge_brick", "nourished_nether:sludge_bricks"),

            //twilight
            ingotBlock("twilightforest:ironwood_ingot", "twilightforest:ironwood_block"),
            ingotBlock("twilightforest:knightmetal_ingot", "twilightforest:knightmetal_block"),
            ingotBlock("twilightforest:fiery_ingot", "twilightforest:fiery_block"),

            //terramity
            ingotBlock("terramity:dimlite_ingot", "terramity:dimlite_block"),
            ingotBlock("terramity:conductite", "terramity:hellspec_alloy_block"),
            ingotBlock("terramity:hellspec_alloy", "terramity:dimlite_block"),
            ingotBlock("terramity:virentium_alloy_ingot", "terramity:virentium_alloy_block"),
            ingotBlock("terramity:cosmilite_ingot", "terramity:cosmilite_block"),
            ingotBlock("terramity:nyxium", "terramity:nyxium_block"),
            ingotBlock("terramity:exodium_superalloy", "terramity:exodium_block"),
            ingotBlock("terramity:reverium", "terramity:reverium_block"),
            ingotBlock("terramity:iridium", "terramity:iridium_block"),
            ingotBlock("terramity:void_alloy", "terramity:void_alloy_block"),
            ingotBlock("terramity:profanum"),

            //more critters
            ingotBlock("more_critters:black_resin_brick", "more_critters:black_resin_bricks"),

            //soulful nether
            ingotBlock("soulfulnether:gloomy_amber_brick", "soulfulnether:gloomy_amber_bricks"),

            //netherlurgy
            ingotBlock("nethelurgy:tungsten_ingot", "nethelurgy:tungsten_block"),
            ingotBlock("nethelurgy:red_nether_brick", "minecraft:red_nether_bricks"),

            //vanilla backport
            ingotBlock("minecraft:resin_brick", "minecraft:resin_bricks"),

            //betterend
            ingotBlock("betterend:aeternium_ingot", "betterend:aeternium_block"),
            ingotBlock("betterend:thallasium_ingot", "betterend:thallasium_block"),
            ingotBlock("betterend:terminite_ingot", "betterend:terminite_block"),

            //betternether
            ingotBlock("betternether:cincinnasite_ingot", "betternether:cincinnasite_forged"),

            //endelurgy
            ingotBlock("endelurgy:adamantite_ingot", "endelurgy:adamantite_block"),
            ingotBlock("endelurgy:enderite_ingot", "endelurgy:enderite_block"),

            //twigs
            ingotBlock("twigs:silt_brick", "twigs:silt_bricks"),

            //tfmg
            ingotBlock("tfmg:steel_ingot", "tfmg:steel_block"),
            ingotBlock("tfmg:cast_iron_ingot", "tfmg:cast_iron_block"),
            ingotBlock("tfmg:aluminum_ingot", "tfmg:aluminum_block"),
            ingotBlock("tfmg:lead_ingot", "tfmg:lead_block"),
            ingotBlock("tfmg:nickel_ingot", "tfmg:nickel_block"),
            ingotBlock("tfmg:constantan_ingot", "tfmg:constantan_block"),
            ingotBlock("tfmg:lithium_ingot", "tfmg:lithium_block"),
            ingotBlock("tfmg:silicon_ingot"),
            ingotBlock("tfmg:magnetic_alloy_ingot"),
            ingotBlock("tfmg:fireproof_brick", "tfmg:fireproof_bricks"),
            ingotBlock("tfmg:cinderblock", "tfmg:cinder_block"),
            ingotBlock("tfmg:cinderflourblock", "tfmg:cinderflour_block"),

            //aquaculture
            ingotBlock("aquaculture:neptunium_ingot", "aquaculture:neptunium_block"),

            //undergarten
            ingotBlock("undergarden:cloggrum_ingot", "undergarden:cloggrum_block"),
            ingotBlock("undergarden:froststeel_ingot", "undergarden:froststeel_block"),
            ingotBlock("undergarden:forgotten_ingot", "undergarden:forgotten_block"),

            //dreams and desires
            ingotBlock("create_dd:mithril_ingot","create_dd:mithril_block"),
            ingotBlock("create_dd:bronze_ingot", "create_dd:bronze_block"),
            ingotBlock("create_dd:steel_ingot",  "create_dd:steel_block"),
            ingotBlock("create_dd:tin_ingot","create_dd:tin_block"),
            ingotBlock("create_dd:industrial_iron_ingot", "create_dd:industrial_iron_block"),
            ingotBlock("create_dd:lapis_alloy", "create_dd:lapis_alloy_block"),
            ingotBlock("create_dd:chromatic_compound", "create_dd:chromatic_block"),
            ingotBlock("create_dd:shadow_steel", "create_dd:shadow_steel_block"),
            ingotBlock("create_dd:refined_radiance", "create_dd:refined_radiance_block"),

            //darker depths
            ingotBlock("darkerdepths:forsaken_bronze_ingot", "darkerdepths:forsaken_bronze_block"),

            //orevolution
            ingotBlock("orevolution:tin_ingot", "orevolution:tin_block"),
            ingotBlock("orevolution:steel_ingot", "orevolution:steel_block"),
            ingotBlock("orevolution:bronze_ingot", "orevolution:bronze_block"),
            ingotBlock("orevolution:verdite_ingot", "orevolution:verdite_block"),
            ingotBlock("orevolution:platinum_ingot", "orevolution:platinum_block"),
            ingotBlock("orevolution:tungsten_ingot", "orevolution:tungsten_block"),
            ingotBlock("orevolution:aethersteel_ingot", "orevolution:aethersteel_block"),

            //etcetera
            ingotBlock("etcetera:bismuth_ingot", "etcetera:bismuth_block"),

            //netherdescent
            ingotBlock("netherdescent:pendorite_ingot"),

            //scguns alexs caves
            ingotBlock("scguns_alexscaves:baric_alloy", "scguns_alexscaves:baric_alloy_block"),

            //scguns oregunized
            ingotBlock("scguns_oregunized:mauvite_ingot", "scguns_oregunized:mauvite_block"),

            ingotBlock("unify:tin_ingot", "unify:tin_block"),
            ingotBlock("unify:osmium_ingot", "unify:osmium_block"),
            ingotBlock("unify:zinc_ingot", "unify:zinc_block"),
            ingotBlock("unify:lead_ingot", "unify:lead_block"),
            ingotBlock("unify:nickel_ingot", "unify:nickel_block"),
            ingotBlock("unify:silver_ingot", "unify:silver_block"),
            ingotBlock("unify:platinum_ingot", "unify:platinum_block"),
            ingotBlock("unify:palladium_ingot", "unify:palladium_block"),
            ingotBlock("unify:tungsten_ingot", "unify:tungsten_block"),
            ingotBlock("unify:titanium_ingot", "unify:titanium_block"),
            ingotBlock("unify:uranium_ingot", "unify:uranium_block"),
            ingotBlock("unify:thorium_ingot", "unify:thorium_block"),
            ingotBlock("unify:wrought_iron_ingot", "unify:wrought_iron_block"),
            ingotBlock("unify:tarnished_gold_ingot", "unify:tarnished_gold_block"),
            ingotBlock("unify:cast_iron_ingot", "unify:cast_iron_block"),
            ingotBlock("unify:rose_gold_ingot", "unify:rose_gold_block"),
            ingotBlock("unify:constantan_ingot", "unify:constantan_block"),
            ingotBlock("unify:invar_ingot", "unify:invar_block"),
            ingotBlock("unify:electrum_ingot", "unify:electrum_block"),
            ingotBlock("unify:bronze_ingot", "unify:bronze_block"),
            ingotBlock("unify:brass_ingot", "unify:brass_block"),
            ingotBlock("unify:steel_ingot", "unify:steel_block"),

            //palegardenbackport
            ingotBlock("palegardenbackport:resin_brick", "palegardenbackport:resin_bricks"),

            //goety
            ingotBlock("goety:dark_ingot", "goety:dark_block"),
            ingotBlock("goety:cursed_ingot", "goety:cursed_block"),
            ingotBlock("goety:terminum_ingot", "goety:terminum_block"),
            ingotBlock("goety:pale_steel_ingot", "goety:pale_steel_block"),

            //scbrass
            ingotBlock("scbrass:brass_ingot"),
            ingotBlock("scbrass:zinc_ingot"),

            //architect's pallete
            ingotBlock("architects_palette:nether_brass_ingot", "architects_palette:nether_brass_block"),
            ingotBlock("architects_palette:algal_brick", "architects_palette:algal_bricks"),
            ingotBlock("architects_palette:sunmetal_brick", "architects_palette:sunmetal_bricks"),
            ingotBlock("architects_palette:wardstone_brick", "architects_palette:wardstone_bricks"),

            //botania
            ingotBlock("botania:gaia_ingot"),
            ingotBlock("botania:manasteel_ingot", "botania:manasteel_block"),
            ingotBlock("botania:elementium_ingot", "botania:elementium_block"),
            ingotBlock("botania:terrasteel_ingot" , "botania:terrasteel_block"),

            //curiosities
            ingotBlock("curiosities:nickel_ingot", "curiosities:nickel_block"),
            ingotBlock("curiosities:aluminum_ingot", "curiosities:aluminum_block"),
            ingotBlock("curiosities:invar_ingot", "curiosities:invar_block"),

            //create deco
            ingotBlock("createdeco:industrial_iron_ingot", "create:industrial_iron_block"),

            //legendary monuments
            ingotBlock("legendarymonuments:rock_golem_ingot", "legendarymonuments:rock_golem_block"),
            ingotBlock("legendarymonuments:steel_golem_ingot", "legendarymonuments:steel_golem_block"),
            ingotBlock("legendarymonuments:dragon_golem_ingot", "legendarymonuments:dragon_golem_block"),
            ingotBlock("legendarymonuments:ice_golem_ingot", "legendarymonuments:ice_golem_block"),
            ingotBlock("legendarymonuments:electric_golem_ingot", "legendarymonuments:electric_golem_block"),
            ingotBlock("legendarymonuments:origin_ingot", "legendarymonuments:origin_block"),

            //malum: arma
            ingotBlock("malumarma:runic_alloy_ingot", "malumarma:block_of_runic_alloy"),

            //Ancient elements
            ingotBlock("ancient_elements:aetherium_ingot", "ancient_elements:block_of_aetherium"),
            ingotBlock("ancient_elements:frost_ingot", "ancient_elements:block_of_frost"),
            ingotBlock("ancient_elements:meteorite_ingot", "ancient_elements:block_of_meteorite"),
            ingotBlock("ancient_elements:void_steel_ingot", "ancient_elements:block_of_void_steel"),
            ingotBlock("ancient_elements:abyssal_ingot", "ancient_elements:block_of_abyssal"),
            ingotBlock("ancient_elements:ancient_metal_ingot", "ancient_elements:block_of_ancient_metal"),
            ingotBlock("ancient_elements:ender_steel_ingot", "ancient_elements:block_of_ender_steel"),
            ingotBlock("ancient_elements:nether_steel_ingot", "ancient_elements:block_of_nether_steel"),
            ingotBlock("ancient_elements:titanium_ingot", "ancient_elements:block_of_titanium"),
            ingotBlock("ancient_elements:jungle_steel_ingot", "ancient_elements:block_of_jungle_steel"),
            ingotBlock("ancient_elements:palladium_ingot", "ancient_elements:block_of_palladium"),
            ingotBlock("ancient_elements:steel_ingot", "ancient_elements:block_of_steel"),
            ingotBlock("ancient_elements:lead_ingot", "ancient_elements:block_of_lead"),
            ingotBlock("ancient_elements:tin_ingot", "ancient_elements:block_of_tin"),
            ingotBlock("ancient_elements:galactrium_ingot", "ancient_elements:block_of_galactrium"),
            ingotBlock("ancient_elements:hellstone_ingot", "ancient_elements:block_of_hellstone"),
            ingotBlock("ancient_elements:endrium_ingot", "ancient_elements:block_of_endrium"),
            ingotBlock("ancient_elements:celestium_ingot", "ancient_elements:block_of_celestium"),
            ingotBlock("ancient_elements:spectrillium_ingot", "ancient_elements:block_of_spectrillium"),
            ingotBlock("ancient_elements:elementinium_ingot", "ancient_elements:block_of_elementinium"),
            ingotBlock("ancient_elements:infernal_ingot", "ancient_elements:block_of_infernal"),

            //vintageimprovements
            ingotBlock("vintageimprovements:vanadium_ingot", "vintageimprovements:vanadium_block"),

            //endless heart
            ingotBlock("endless_heart:echorite_ingot", "endless_heart:echorite_block"),

            //arthys ebonite
            ingotBlock("arthys_ebonite:ebonite_ingot"),

            //blood magic
            ingotBlock("bloodmagic:ingot_hellforged", "bloodmagic:dungeon_metal"),

            //bygone nether
            ingotBlock("bygonenether:netherite_scrap_ingot", "minecraft:ancient_debris"),

            //condiments
            ingotBlock("condiments:blackened_iron_ingot", "condiments:blackened_iron_block"),

            //enlightend
            ingotBlock("enlightened_end:bismuth_ingot", "enlightened_end:bismuth_block"),
            ingotBlock("enlightened_end:adamantite_ingot", "enlightened_end:adamantite_block"),

            //ice and fire
            ingotBlock("iceandfire:silver_ingot", "iceandfire:silver_block"),
            ingotBlock("iceandfire:dragonsteel_fire_ingot", "iceandfire:dragonsteel_fire_block"),
            ingotBlock("iceandfire:dragonsteel_ice_ingot", "iceandfire:dragonsteel_ice_block"),
            ingotBlock("iceandfire:dragonsteel_lightning_ingot", "iceandfire:dragonsteel_lightning_block"),
            ingotBlock("iceandfire:ghost_ingot"),

            //unusual end
            ingotBlock("unusualend:pearlescent_ingot", "unusualend:pearlescent_block"),

            //TO's
            ingotBlock("traveloptics:tectonic_ingot"),
            ingotBlock("traveloptics:abyssal_spellweave_ingot"),
            ingotBlock("traveloptics:pyro_spellweave_ingot"),
            ingotBlock("traveloptics:verdant_spellweave_ingot"),
            ingotBlock("traveloptics:void_spellweave_ingot"),

            //piglin ruins
            ingotBlock("piglin_ruins:ashen_brick", "piglin_ruins:ashen_bricks"),

            //JNED
            ingotBlock("jadensnetherexpansiondelight:ecto_ingot"),

            //titanium
            ingotBlock("titanium:titanium_ingot", "titanium:titanium_block"),

            //bronze&tin
            ingotBlock("harmonium:tin_ingot", "harmonium:tin_block"),
            ingotBlock("harmonium:bronze_ingot", "harmonium:bronze_block"),

            //mythicupgrades
            ingotBlock("mythicupgrades:aquamarine_ingot", "mythicupgrades:aquamarine_block"),
            ingotBlock("mythicupgrades:citrine_ingot", "mythicupgrades:citrine_block"),
            ingotBlock("mythicupgrades:topaz_ingot", "mythicupgrades:topaz_block"),
            ingotBlock("mythicupgrades:peridot_ingot", "mythicupgrades:peridot_block"),
            ingotBlock("mythicupgrades:ruby_ingot", "mythicupgrades:ruby_block"),
            ingotBlock("mythicupgrades:sapphire_ingot", "mythicupgrades:sapphire_block"),
            ingotBlock("mythicupgrades:jade_ingot", "mythicupgrades:jade_block"),
            ingotBlock("mythicupgrades:ametrine_ingot", "mythicupgrades:ametrine_block"),
            ingotBlock("mythicupgrades:necoium_ingot", "mythicupgrades:necoium_block"),

            //modest mining
            ingotBlock("modestmining:aluminium_ingot", "modestmining:aluminium_block"),
            ingotBlock("modestmining:rose_gold_ingot", "modestmining:rose_gold_block"),
            ingotBlock("modestmining:prismarite_ingot", "modestmining:prismarite_block"),
            ingotBlock("modestmining:valkyrium_ingot", "modestmining:valkyrium_block"),
            ingotBlock("modestmining:lead_ingot", "modestmining:lead_block"),
            ingotBlock("modestmining:steel_ingot", "modestmining:steel_block"),
            ingotBlock("modestmining:electrum_ingot", "modestmining:electrum_block"),
            ingotBlock("modestmining:bronze_ingot", "modestmining:bronze_block"),
            ingotBlock("modestmining:silver_ingot", "modestmining:silver_block"),

            //buddy cards
            ingotBlock("buddycards:buddysteel_ingot", "buddycards:buddysteel_block"),
            ingotBlock("buddycards:perfect_buddysteel_ingot", "buddycards:perfect_buddysteel_block"),
            ingotBlock("buddycards:charged_buddysteel_ingot", "buddycards:charged_buddysteel_block"),
            ingotBlock("buddycards:true_perfect_buddysteel_ingot", "buddycards:true_perfect_buddysteel_block"),

            //armageddon
            ingotBlock("armageddon_mod:helionite_ingot", "armageddon_mod:helionite_block"),
            ingotBlock("armageddon_mod:voiderite", "armageddon_mod:voiderite_block"),
            ingotBlock("armageddon_mod:bloody_ingot", "armageddon_mod:bloody_block"),
            ingotBlock("armageddon_mod:elvenite_ingot", "armageddon_mod:elvenite_block"),
            ingotBlock("armageddon_mod:shadowed_ingot"),

            //legendary monsters
            ingotBlock("legendary_monsters:molten_metal_ingot"),
            ingotBlock("legendary_monsters:enderitium_ingot", "legendary_monsters:enderitium_block"),

            //enderscape
            ingotBlock("enderscape:shadoline_ingot", "enderscape:shadoline_block"),

            //dungeons and combat
            ingotBlock("dungeons_and_combat:bronze_ingot", "dungeons_and_combat:bronze_block"),
            ingotBlock("dungeons_and_combat:steel_ingot", "dungeons_and_combat:steel_block"),
            ingotBlock("dungeons_and_combat:silver_ingot", "dungeons_and_combat:silver_block"),
            ingotBlock("dungeons_and_combat:ebony_ingot", "dungeons_and_combat:ebony_block"),
            ingotBlock("dungeons_and_combat:blazing_ingot", "dungeons_and_combat:blazing_block"),
            ingotBlock("dungeons_and_combat:blessed_gold_ingot", "dungeons_and_combat:blessed_gold_block"),
            ingotBlock("dungeons_and_combat:titanium_ingot", "dungeons_and_combat:titanium_block"),
            ingotBlock("dungeons_and_combat:crimson_ingot"),
            ingotBlock("dungeons_and_combat:sandstone_ingot"),

            //saints dragons
            ingotBlock("saintsdragons:worldroot_ingot", "saintsdragons:worldroot_block"),

            //enigmatic legacy
            ingotBlock("enigmaticlegacy:evil_ingot"),
            ingotBlock("enigmaticlegacy:etherium_ingot", "enigmaticlegacy:etherium_block"),

            //immersive weathering
            ingotBlock("immersive_weathering:stone_brick", "minecraft:stone_bricks"),
            ingotBlock("immersive_weathering:deepslate_brick", "minecraft:deepslate_bricks"),
            ingotBlock("immersive_weathering:prismarine_brick", "minecraft:prismarine_bricks"),
            ingotBlock("immersive_weathering:blackstone_brick", "minecraft:polished_blackstone_bricks"),
            ingotBlock("immersive_weathering:end_stone_brick", "minecraft:end_stone_bricks")
    );


    static RegistryObject<Block> ingotBlock(String ingotItem, String ingotBlock) {
        //everything is awesome again
        return HELPER.createPlacedItem(ingotItem.replace(":", "_"), () -> new CompatIngotBlock(modItem(ingotItem), modItem(ingotBlock)));
    }

    static RegistryObject<Block> ingotBlock(String ingotItem) {
        return HELPER.createPlacedItem(ingotItem.replace(":", "_"), () -> new CompatIngotBlock(modItem(ingotItem)));
    }

    static ResourceLocation modItem(String name) {
        return new ResourceLocation(name);
    }
}
