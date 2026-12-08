package com.mcjty.fancytrinkets.modules.trinkets;

import com.mcjty.fancytrinkets.FancyTrinkets;
import com.mcjty.fancytrinkets.api.ITrinketItem;
import com.mcjty.fancytrinkets.datapack.BonusTable;
import com.mcjty.fancytrinkets.datapack.CustomRegistries;
import com.mcjty.fancytrinkets.datapack.TrinketDescription;
import com.mcjty.fancytrinkets.datapack.TrinketSet;
import com.mcjty.fancytrinkets.modules.loot.LootModule;
import com.mcjty.fancytrinkets.modules.trinkets.data.TrinketData;
import com.mcjty.fancytrinkets.modules.trinkets.items.TrinketItem;
import com.mcjty.fancytrinkets.modules.xpcrafter.recipe.XpRecipeBuilder;
import com.mcjty.fancytrinkets.setup.Registration;
import mcjty.lib.datagen.DataGen;
import mcjty.lib.datagen.Dob;
import mcjty.lib.modules.IModule;
import mcjty.lib.varia.Tools;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import mcjty.lib.setup.DeferredHolder;
import mcjty.lib.setup.DeferredItem;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.mcjty.fancytrinkets.FancyTrinkets.MODID;

import static com.mcjty.fancytrinkets.setup.Registration.COMPONENTS;
import static mcjty.lib.datagen.Dob.has;

public class TrinketsModule implements IModule {

    private static final Identifier STANDARD_TRINKET_SET = Identifier.fromNamespaceAndPath(MODID, "standard");
    public static final Map<Identifier, TrinketInfo> TRINKET_ITEMS = new LinkedHashMap<>();

    public static final DeferredItem<TrinketItem> GOLD_RING = trinket("gold_ring", "item/gold_ring", "Base golden ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> GOLD_RING_BLUE = trinket("gold_ring_blue", "item/gold_ring_blue", "Base golden ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> GOLD_RING_GREEN = trinket("gold_ring_green", "item/gold_ring_green", "Base golden ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> GOLD_RING_RED = trinket("gold_ring_red", "item/gold_ring_red", "Base golden ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> GOLD_RING_DIAMOND = trinket("gold_ring_diamond", "item/gold_ring_diamond", "Base golden ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> SILVER_RING = trinket("silver_ring", "item/silver_ring", "Base silver ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> SILVER_RING_BLUE = trinket("silver_ring_blue", "item/silver_ring_blue", "Base silver ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> SILVER_RING_GREEN = trinket("silver_ring_green", "item/silver_ring_green", "Base silver ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> SILVER_RING_RED = trinket("silver_ring_red", "item/silver_ring_red", "Base silver ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> SILVER_RING_DIAMOND = trinket("silver_ring_diamond", "item/silver_ring_diamond", "Base silver ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> OBSIDIAN_RING = trinket("obsidian_ring", "item/obsidian_ring", "Base obsidian ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);
    public static final DeferredItem<TrinketItem> OBSIDIAN_RING_DIAMOND = trinket("obsidian_ring_diamond", "item/obsidian_ring_diamond", "Base obsidian ring item", com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING);

    public static final DeferredItem<TrinketItem> STAR = trinket("star", "item/star", "Base star item",
            com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING, com.mcjty.fancytrinkets.trinkets.TrinketSlots.BELT, com.mcjty.fancytrinkets.trinkets.TrinketSlots.BRACELET, com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM, com.mcjty.fancytrinkets.trinkets.TrinketSlots.NECKLACE, com.mcjty.fancytrinkets.trinkets.TrinketSlots.HEAD, com.mcjty.fancytrinkets.trinkets.TrinketSlots.BODY);
    public static final DeferredItem<TrinketItem> HEART = trinket("heart", "item/heart", "Base heart item",
            com.mcjty.fancytrinkets.trinkets.TrinketSlots.RING, com.mcjty.fancytrinkets.trinkets.TrinketSlots.BELT, com.mcjty.fancytrinkets.trinkets.TrinketSlots.BRACELET, com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM, com.mcjty.fancytrinkets.trinkets.TrinketSlots.NECKLACE, com.mcjty.fancytrinkets.trinkets.TrinketSlots.HEAD, com.mcjty.fancytrinkets.trinkets.TrinketSlots.BODY);
    public static final DeferredItem<TrinketItem> HEART_BODY = trinket("heart_body", "item/heart", "Base heart item (body)", com.mcjty.fancytrinkets.trinkets.TrinketSlots.BODY);

    public static final DeferredItem<TrinketItem> FEATHER = trinket("feather", "item/feather", "Feather star item",
            com.mcjty.fancytrinkets.trinkets.TrinketSlots.BELT, com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM, com.mcjty.fancytrinkets.trinkets.TrinketSlots.NECKLACE, com.mcjty.fancytrinkets.trinkets.TrinketSlots.HEAD, com.mcjty.fancytrinkets.trinkets.TrinketSlots.BODY);

    public static final DeferredItem<TrinketItem> BLACK_PEARL = trinket("black_pearl", "item/black_pearl", "Black pearl", com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM);
    public static final DeferredItem<TrinketItem> BLUE_PEARL = trinket("blue_pearl", "item/blue_pearl", "Blue pearl", com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM);
    public static final DeferredItem<TrinketItem> YELLOW_PEARL = trinket("yellow_pearl", "item/yellow_pearl", "Yellow pearl", com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM);
    public static final DeferredItem<TrinketItem> PURPLE_PEARL = trinket("purple_pearl", "item/purple_pearl", "Purple pearl", com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM);
    public static final DeferredItem<TrinketItem> SHINY_PEARL = trinket("shiny_pearl", "item/shiny_pearl", "Shiny pearl", com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM);

    public static final DeferredItem<TrinketItem> LEATHER_BELT = trinket("leather_belt", "item/leather_belt", "Leather Belt", com.mcjty.fancytrinkets.trinkets.TrinketSlots.BELT);
    public static final DeferredItem<TrinketItem> BLUE_BELT = trinket("blue_belt", "item/blue_belt", "Blue Belt", com.mcjty.fancytrinkets.trinkets.TrinketSlots.BELT);

    public static final DeferredItem<TrinketItem> CHARM1 = trinket("charm1", "item/charm1", "Charm", com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM);
    public static final DeferredItem<TrinketItem> CHARM2 = trinket("charm2", "item/charm2", "Charm", com.mcjty.fancytrinkets.trinkets.TrinketSlots.CHARM);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<TrinketData>> TRINKET_DATA = COMPONENTS.registerComponentType(
            "trinket_data",
            builder -> builder
                    .persistent(TrinketData.CODEC)
                    .networkSynchronized(TrinketData.STREAM_CODEC));

    public TrinketsModule() {
        net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.SERVER_STARTED.register(server -> registerTrinkets(server.overworld()));

        DefaultTrinkets.init();
        DefaultBonusTables.init();
    }

    public static DeferredItem<TrinketItem> trinket(String id, String texture, String description, TagKey... tags) {
        DeferredItem<TrinketItem> object = Registration.ITEMS.register(id, TrinketItem::new);
        TRINKET_ITEMS.put(object.getId(), new TrinketInfo(Identifier.fromNamespaceAndPath(MODID, id), texture, description, object, tags));
        return object;
    }

    @Override
    public void init() {
    }

    public static void populateCreativeTab(HolderLookup.Provider registries, CreativeModeTab.Output output) {
        Map<Identifier, List<ItemStack>> variants = new HashMap<>();
        var definitions = registries.lookup(CustomRegistries.TRINKET_REGISTRY_KEY).orElse(null);
        var standard = registries.lookup(CustomRegistries.TRINKET_SET_REGISTRY_KEY)
                .flatMap(sets -> sets.get(ResourceKey.create(CustomRegistries.TRINKET_SET_REGISTRY_KEY, STANDARD_TRINKET_SET)))
                .map(Holder.Reference::value)
                .orElse(null);
        if (definitions != null && standard != null) {
            for (Identifier trinket : new LinkedHashSet<>(standard.trinkets())) {
                var description = definitions.get(ResourceKey.create(CustomRegistries.TRINKET_REGISTRY_KEY, trinket))
                        .map(Holder.Reference::value)
                        .orElse(null);
                if (description != null && TRINKET_ITEMS.containsKey(description.item())) {
                    variants.computeIfAbsent(description.item(), item -> new ArrayList<>())
                            .add(TrinketItem.createTrinketStack(description, trinket));
                }
            }
        }
        TRINKET_ITEMS.forEach((id, info) -> {
            var stacks = variants.get(id);
            if (stacks == null) {
                output.accept(info.item().get());
            } else {
                stacks.forEach(output::accept);
            }
        });
    }

    public static void registerTrinkets(Level level) {
        TRINKET_ITEMS.values().forEach(info -> info.item().get().clearTrinketInstances());
        Registry<TrinketDescription> registry = Tools.getRegistryAccess(level).lookupOrThrow(CustomRegistries.TRINKET_REGISTRY_KEY);
        for (Identifier trinket : Tools.getRegistryAccess(level).lookupOrThrow(CustomRegistries.TRINKET_SET_REGISTRY_KEY).getValue(STANDARD_TRINKET_SET).trinkets()) {
            TrinketDescription description = registry.getValue(trinket);
            Identifier itemId = description.item();
            Item item = Tools.getItem(itemId);
            if (item == null || item == Items.AIR) {
                throw new RuntimeException("Can't find item '" + itemId.toString() + "'!");
            }
            if (item instanceof ITrinketItem trinketItem) {
                trinketItem.registerTrinketInstance(level, trinket, description);
            } else {
                throw new RuntimeException("Item '" + itemId.toString() + "' is not an ITrinketItem!");
            }
        }
    }

    @Override
    public void initClient() {
    }

    @Override
    public void initConfig() {

    }

    @Override
    public void initDatagen(DataGen dataGen, HolderLookup.Provider lookupProvider) {
        dataGen.addCodecProvider("bonus", "fancytrinkets/bonustables", BonusTable.CODEC);
        dataGen.addCodecProvider("trinkets", "fancytrinkets/trinkets", TrinketDescription.CODEC);
        dataGen.addCodecProvider("trinketsets", "fancytrinkets/trinketsets", TrinketSet.CODEC);
        dataGen.add(
                Dob.builder()
                        .holderLookup("bonus", lookupProvider)
                        .codecObjectSupplier("bonus", () -> DefaultBonusTables.DEFAULT_BONUS_TABLES.entrySet().stream()
                                .map(entry -> Pair.of(entry.getKey(), entry.getValue().bonusTable()))
                                .collect(Collectors.toMap(Pair::getLeft, Pair::getRight))),
                Dob.builder()
                        .holderLookup("trinkets", lookupProvider)
                        .codecObjectSupplier("trinkets", () -> DefaultTrinkets.DEFAULT_TRINKETS.entrySet().stream()
                                .map(entry -> Pair.of(entry.getKey(), entry.getValue().trinketDescription()))
                                .collect(Collectors.toMap(Pair::getLeft, Pair::getRight))),
                Dob.builder()
                        .holderLookup("trinketsets", lookupProvider)
                        .codecObjectSupplier("trinketsets", () -> {
                            List<Identifier> trinkets = new ArrayList<>(DefaultTrinkets.DEFAULT_TRINKETS.keySet());
                            return Map.of(STANDARD_TRINKET_SET, new TrinketSet(trinkets));
                        })
        );

        for (Map.Entry<Identifier, TrinketsModule.TrinketInfo> entry : TrinketsModule.TRINKET_ITEMS.entrySet()) {
            TrinketsModule.TrinketInfo trinket = entry.getValue();
            dataGen.add(
                    Dob.itemBuilder(trinket.item())
                            .name(trinket.description())
                            .generatedItem(MODID + ":" + trinket.texture())
                            .itemTags(List.of(trinket.tags()))
            );
        }

        dataGen.add(
                Dob.builder()
                        .recipeConsumer(() -> consumer -> {
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("base_star"))
                                    .define('g', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.PRISMARINE_GEMS)
                                    .patternLine("g g g")
                                    .patternLine("  g  ")
                                    .patternLine("ggggg")
                                    .patternLine("  g  ")
                                    .patternLine("g g g")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("base_star"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("flight_star"))
                                    .define('f', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.FEATHERS)
                                    .define('t', Items.GHAST_TEAR)
                                    .define('g', LootModule.GHAST_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_star"))
                                    .patternLine("gfgfg")
                                    .patternLine("fgtgf")
                                    .patternLine("gtStg")
                                    .patternLine("fgtgf")
                                    .patternLine("gfgfg")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("flight_star"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("flight_star"))
                                    .define('g', LootModule.GHAST_ESSENCE.get())
                                    .define('S', createTrinketIngredient("flight_star"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("flight_star_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("power_star"))
                                    .define('i', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.IRON_INGOTS)
                                    .define('t', Items.DRAGON_HEAD)
                                    .define('g', LootModule.DRAGON_ESSENCE.get())
                                    .define('w', LootModule.WITHER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_star"))
                                    .patternLine(" iii ")
                                    .patternLine("iwtwi")
                                    .patternLine("igSgi")
                                    .patternLine("iwgwi")
                                    .patternLine(" iii ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("power_star"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("power_star"))
                                    .define('g', LootModule.WITHER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("power_star"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("power_star_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("swift_star"))
                                    .define('t', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.QUARTZ_GEMS)
                                    .define('g', LootModule.SPIDER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_star"))
                                    .patternLine("ttgtt")
                                    .patternLine("tgggt")
                                    .patternLine("ggSgg")
                                    .patternLine("tgggt")
                                    .patternLine("ttgtt")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("swift_star"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("swift_star"))
                                    .define('g', LootModule.SPIDER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("swift_star"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("swift_star_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("grow_charm"))
                                    .define('f', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.BONES)
                                    .define('t', Items.BONE_MEAL)
                                    .define('w', Items.DIAMOND_BLOCK)
                                    .define('g', LootModule.SKELETON_ESSENCE.get())
                                    .patternLine(" fwf ")
                                    .patternLine("fgggf")
                                    .patternLine("tgggt")
                                    .patternLine("fgggf")
                                    .patternLine(" fwf ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("grow_charm"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("grow_charm"))
                                    .define('g', LootModule.SKELETON_ESSENCE.get())
                                    .define('S', createTrinketIngredient("grow_charm"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("grow_charm_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("slowfalling_feather"))
                                    .define('o', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.ENDER_PEARLS)
                                    .define('f', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.FEATHERS)
                                    .define('g', LootModule.CHICKEN_ESSENCE.get())
                                    .patternLine("ooofg")
                                    .patternLine("oofgg")
                                    .patternLine("ogggo")
                                    .patternLine("fggoo")
                                    .patternLine("gfooo")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("slowfalling_feather"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("slowfalling_feather"))
                                    .define('g', LootModule.CHICKEN_ESSENCE.get())
                                    .define('S', createTrinketIngredient("slowfalling_feather"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("slowfalling_feather_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("base_gold_ring"))
                                    .define('g', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.GOLD_INGOTS)
                                    .patternLine(" ggg ")
                                    .patternLine("g   g")
                                    .patternLine("g   g")
                                    .patternLine("g   g")
                                    .patternLine(" ggg ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("base_gold_ring"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("lightness_ring"))
                                    .define('t', Items.DIAMOND_BLOCK)
                                    .define('w', Items.AMETHYST_BLOCK)
                                    .define('f', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('g', LootModule.CHICKEN_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_gold_ring"))
                                    .patternLine(" wtw ")
                                    .patternLine("wfgfw")
                                    .patternLine("tgSgt")
                                    .patternLine("wfgfw")
                                    .patternLine(" wtw ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("lightness_ring"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("lightness_ring"))
                                    .define('g', LootModule.CHICKEN_ESSENCE.get())
                                    .define('S', createTrinketIngredient("lightness_ring"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("lightness_ring_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("fireresist_ring"))
                                    .define('t', Items.GHAST_TEAR)
                                    .define('f', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('g', LootModule.BLAZE_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_gold_ring"))
                                    .patternLine("gfgfg")
                                    .patternLine("ftgtf")
                                    .patternLine("ggSgg")
                                    .patternLine("ftgtf")
                                    .patternLine("gfgfg")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("fireresist_ring"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("fireresist_ring"))
                                    .define('g', LootModule.BLAZE_ESSENCE.get())
                                    .define('S', createTrinketIngredient("fireresist_ring"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("fireresist_ring_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("nightvision_ring"))
                                    .define('t', Items.SPIDER_EYE)
                                    .define('w', Items.ENDER_EYE)
                                    .define('f', Items.FERMENTED_SPIDER_EYE)
                                    .define('g', LootModule.SPIDER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_gold_ring"))
                                    .patternLine("tfwft")
                                    .patternLine("wtgfw")
                                    .patternLine("wgSgt")
                                    .patternLine("fwgtf")
                                    .patternLine("twfwf")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("nightvision_ring"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("nightvision_ring"))
                                    .define('g', LootModule.SPIDER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("nightvision_ring"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("nightvision_ring_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("stepassist_ring"))
                                    .define('t', TagKey.create(net.minecraft.core.registries.Registries.ITEM, Identifier.withDefaultNamespace("stairs")))
                                    .define('w', ItemTags.WOODEN_STAIRS)
                                    .define('g', LootModule.SPIDER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_gold_ring"))
                                    .patternLine("twtwt")
                                    .patternLine("wtgtw")
                                    .patternLine("tgSgt")
                                    .patternLine("wtgtw")
                                    .patternLine("twtwt")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("stepassist_ring"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("stepassist_ring"))
                                    .define('g', LootModule.SPIDER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("stepassist_ring"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("stepassist_ring_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("base_heart"))
                                    .define('g', Items.REDSTONE_BLOCK)
                                    .patternLine(" ggg ")
                                    .patternLine("ggggg")
                                    .patternLine("ggggg")
                                    .patternLine(" ggg ")
                                    .patternLine("  g  ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("base_heart"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("super_health"))
                                    .define('t', Items.GHAST_TEAR)
                                    .define('w', Items.NETHER_STAR)
                                    .define('f', LootModule.ENDERMAN_ESSENCE.get())
                                    .define('g', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_heart"))
                                    .patternLine("tffft")
                                    .patternLine("fgwgf")
                                    .patternLine("fgSgf")
                                    .patternLine("fgwgf")
                                    .patternLine("tffft")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("super_health"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("super_health"))
                                    .define('g', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('S', createTrinketIngredient("super_health"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("super_health_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("cure"))
                                    .define('t', Items.END_CRYSTAL)
                                    .define('w', Items.NETHER_STAR)
                                    .define('f', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('g', LootModule.ENDERMAN_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_heart"))
                                    .patternLine("tffft")
                                    .patternLine("fgwgf")
                                    .patternLine("fgSgf")
                                    .patternLine("fgwgf")
                                    .patternLine("tffft")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("cure"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("cure"))
                                    .define('g', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('S', createTrinketIngredient("cure"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("cure_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("base_gold_ring_diamond"))
                                    .define('d', Items.DIAMOND)
                                    .define('g', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.GOLD_INGOTS)
                                    .patternLine(" gdg ")
                                    .patternLine("g   g")
                                    .patternLine("g   g")
                                    .patternLine("g   g")
                                    .patternLine(" ggg ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("base_gold_ring_diamond"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("absorption_ring"))
                                    .define('t', Items.GHAST_TEAR)
                                    .define('f', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('g', LootModule.WITHER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_gold_ring_diamond"))
                                    .patternLine("gfgfg")
                                    .patternLine("ftgtf")
                                    .patternLine("ggSgg")
                                    .patternLine("ftgtf")
                                    .patternLine("gfgfg")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("absorption_ring"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("absorption_ring"))
                                    .define('g', LootModule.WITHER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("absorption_ring"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("absorption_ring_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("regeneration_ring"))
                                    .define('t', Items.GHAST_TEAR)
                                    .define('w', LootModule.WITHER_ESSENCE.get())
                                    .define('g', LootModule.ZOMBIE_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_gold_ring_diamond"))
                                    .patternLine("ggggg")
                                    .patternLine("gwtwg")
                                    .patternLine("gtStg")
                                    .patternLine("gwtwg")
                                    .patternLine("ggggg")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("regeneration_ring"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("regeneration_ring"))
                                    .define('g', LootModule.WITHER_ESSENCE.get())
                                    .define('S', createTrinketIngredient("regeneration_ring"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("regeneration_ring_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("strength_ring"))
                                    .define('t', Items.NETHER_STAR)
                                    .define('I', Items.IRON_BLOCK)
                                    .define('w', LootModule.WITHER_ESSENCE.get())
                                    .define('g', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('S', createTrinketIngredient("base_gold_ring_diamond"))
                                    .patternLine("IgggI")
                                    .patternLine("gwtwg")
                                    .patternLine("gtStg")
                                    .patternLine("gwtwg")
                                    .patternLine("IgggI")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("strength_ring"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("strength_ring"))
                                    .define('g', LootModule.IRON_GOLEM_ESSENCE.get())
                                    .define('S', createTrinketIngredient("strength_ring"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("strength_ring_reforge"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("warp_pearl"))
                                    .define('o', net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags.ENDER_PEARLS)
                                    .define('g', LootModule.ENDERMAN_ESSENCE.get())
                                    .patternLine(" ooo ")
                                    .patternLine("ogggo")
                                    .patternLine("ogggo")
                                    .patternLine("ogggo")
                                    .patternLine(" ooo ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("warp_pearl"));
                            XpRecipeBuilder.shapedRecipe(lookupProvider, createTrinketTemplate("warp_pearl"))
                                    .define('g', LootModule.ENDERMAN_ESSENCE.get())
                                    .define('S', createTrinketIngredient("warp_pearl"))
                                    .patternLine("     ")
                                    .patternLine(" ggg ")
                                    .patternLine(" gSg ")
                                    .patternLine(" ggg ")
                                    .patternLine("     ")
                                    .unlockedBy("trinket", has(Items.GOLD_INGOT))
                                    .build(consumer, trinket("warp_pearl_reforge"));
                        })

        );
    }

    private Identifier trinket(String id) {
        return Identifier.fromNamespaceAndPath(FancyTrinkets.MODID, id);
    }

    private ItemStackTemplate createTrinketTemplate(String id) {
        Identifier trinkedId = trinket(id);
        var description = DefaultTrinkets.DEFAULT_TRINKETS.get(trinkedId).trinketDescription();
        var item = BuiltInRegistries.ITEM.getValue(description.item());
        return new ItemStackTemplate(item,
                DataComponentPatch.builder()
                        .set(TRINKET_DATA.get(), new TrinketData(trinkedId, List.of()))
                        .build());
    }

    @NotNull
    private Ingredient createTrinketIngredient(String id) {
        ItemStackTemplate stack = createTrinketTemplate(id);
        return Ingredient.of(stack.item().value());
    }

    public static record TrinketInfo(Identifier id, String texture,
                                     String description,
                                     DeferredItem<TrinketItem> item,
                                     TagKey<Item>... tags) {
    }
}
