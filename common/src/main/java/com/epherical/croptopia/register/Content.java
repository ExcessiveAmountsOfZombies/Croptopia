package com.epherical.croptopia.register;

import com.epherical.croptopia.common.BlockNames;
import com.epherical.croptopia.common.ItemNamesV2;
import com.epherical.croptopia.common.MiscNames;
import com.epherical.croptopia.items.Drink;
import com.epherical.croptopia.items.ReferenceInfiniteItem;
import com.epherical.croptopia.items.ReferenceItem;
import com.epherical.croptopia.register.helpers.FarmlandCrop;
import com.epherical.croptopia.register.helpers.Furnace;
import com.epherical.croptopia.register.helpers.IceCream;
import com.epherical.croptopia.register.helpers.Jam;
import com.epherical.croptopia.register.helpers.Juice;
import com.epherical.croptopia.register.helpers.Pie;
import com.epherical.croptopia.register.helpers.Seafood;
import com.epherical.croptopia.register.helpers.Smoothie;
import com.epherical.croptopia.register.helpers.Tree;
import com.epherical.croptopia.register.helpers.TreeCrop;
import com.epherical.croptopia.register.helpers.Utensil;
import com.epherical.croptopia.register.helpers.VanillaCrops;
import com.epherical.croptopia.util.FoodConstructor;
import com.epherical.croptopia.util.RegisterFunction;
import com.epherical.croptopia.util.RegistryDelay;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.material.MapColor;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.stream.Stream;

import static com.epherical.croptopia.CroptopiaCommon.*;
import static com.epherical.croptopia.common.Tags.*;
import static com.epherical.croptopia.common.generator.ConfiguredFeatureKeys.*;
import static com.epherical.croptopia.common.generator.PlacedFeatureKeys.*;
import static com.epherical.croptopia.util.FoodConstructor.*;

public class Content {

    public static final RegistryDelay<Item, Item> ITEM_REGISTER = new RegistryDelay<>(MiscNames.MOD_ID);
    public static final RegistryDelay<Block, Block> BLOCK_REGISTER = new RegistryDelay<>(MiscNames.MOD_ID);


    public static final FarmlandCrop ARTICHOKE = new FarmlandCrop(ItemNamesV2.ARTICHOKE, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_ARTICHOKE, ARTICHOKE_CROP_KEY, ARTICHOKE_CROP_PLACED_KEY);
    public static final FarmlandCrop ASPARAGUS = new FarmlandCrop(ItemNamesV2.ASPARAGUS, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_ASPARAGUS, ASPARAGUS_CROP_KEY, ASPARAGUS_CROP_PLACED_KEY);
    public static final FarmlandCrop BARLEY = new FarmlandCrop(ItemNamesV2.BARLEY, false, TagCategory.GRAIN, RAW_CROP_1, HAS_BARLEY, BARLEY_CROP_KEY, BARLEY_CROP_PLACED_KEY);
    public static final FarmlandCrop BASIL = new FarmlandCrop(ItemNamesV2.BASIL, false, TagCategory.CROPS, RAW_CROP_1, HAS_BASIL, BASIL_CROP_KEY, BASIL_CROP_PLACED_KEY);
    public static final FarmlandCrop BELLPEPPER = new FarmlandCrop(ItemNamesV2.BELLPEPPER, true, TagCategory.FRUITS, RAW_CROP_1, HAS_BELLPEPPER, BELLPEPPER_CROP_KEY, BELLPEPPER_CROP_PLACED_KEY);
    public static final FarmlandCrop BLACKBEAN = new FarmlandCrop(ItemNamesV2.BLACKBEAN, true, TagCategory.CROPS, RAW_CROP_1, HAS_BLACKBEAN, BLACKBEAN_CROP_KEY, BLACKBEAN_CROP_PLACED_KEY);
    public static final FarmlandCrop BLACKBERRY = new FarmlandCrop(ItemNamesV2.BLACKBERRY, true, TagCategory.FRUITS, RAW_CROP_1, HAS_BLACKBERRY, BLACKBERRY_CROP_KEY, BLACKBERRY_CROP_PLACED_KEY);
    public static final FarmlandCrop BLUEBERRY = new FarmlandCrop(ItemNamesV2.BLUEBERRY, true, TagCategory.FRUITS, RAW_CROP_1, HAS_BLUEBERRY, BLUEBERRY_CROP_KEY, BLUEBERRY_CROP_PLACED_KEY);
    public static final FarmlandCrop BROCCOLI = new FarmlandCrop(ItemNamesV2.BROCCOLI, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_BROCCOLI, BROCCOLI_CROP_KEY, BROCCOLI_CROP_PLACED_KEY);
    public static final FarmlandCrop CABBAGE = new FarmlandCrop(ItemNamesV2.CABBAGE, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_CABBAGE, CABBAGE_CROP_KEY, CABBAGE_CROP_PLACED_KEY);
    public static final FarmlandCrop CANTALOUPE = new FarmlandCrop(ItemNamesV2.CANTALOUPE, true, TagCategory.FRUITS, RAW_CROP_1, HAS_CANTALOUPE, CANTALOUPE_CROP_KEY, CANTALOUPE_CROP_PLACED_KEY);
    public static final FarmlandCrop CAULIFLOWER = new FarmlandCrop(ItemNamesV2.CAULIFLOWER, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_CAULIFLOWER, CAULIFLOWER_CROP_KEY, CAULIFLOWER_CROP_PLACED_KEY);
    public static final FarmlandCrop CELERY = new FarmlandCrop(ItemNamesV2.CELERY, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_CELERY, CELERY_CROP_KEY, CELERY_CROP_PLACED_KEY);
    public static final FarmlandCrop CHILE_PEPPER = new FarmlandCrop(ItemNamesV2.CHILE_PEPPER, true, TagCategory.CROPS, RAW_CROP_1, HAS_CHILE_PEPPER, CHILE_PEPPER_CROP_KEY, CHILE_PEPPER_CROP_PLACED_KEY);
    public static final FarmlandCrop COFFEE_BEANS = new FarmlandCrop("coffee", ItemNamesV2.COFFEE_BEANS, false, TagCategory.CROPS, RAW_CROP_1, HAS_COFFEE_BEANS, COFFEE_BEANS_CROP_KEY, COFFEE_BEANS_CROP_PLACED_KEY);
    public static final FarmlandCrop CORN = new FarmlandCrop(ItemNamesV2.CORN, false, TagCategory.GRAIN, RAW_CROP_1, HAS_CORN, CORN_CROP_KEY, CORN_CROP_PLACED_KEY);
    public static final FarmlandCrop CRANBERRY = new FarmlandCrop(ItemNamesV2.CRANBERRY, true, TagCategory.FRUITS, RAW_CROP_1, HAS_CRANBERRY, CRANBERRY_CROP_KEY, CRANBERRY_CROP_PLACED_KEY);
    public static final FarmlandCrop CUCUMBER = new FarmlandCrop(ItemNamesV2.CUCUMBER, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_CUCUMBER, CUCUMBER_CROP_KEY, CUCUMBER_CROP_PLACED_KEY);
    public static final FarmlandCrop CURRANT = new FarmlandCrop(ItemNamesV2.CURRANT, true, TagCategory.FRUITS, RAW_CROP_1, HAS_CURRANT, CURRANT_CROP_KEY, CURRANT_CROP_PLACED_KEY);
    public static final FarmlandCrop EGGPLANT = new FarmlandCrop(ItemNamesV2.EGGPLANT, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_EGGPLANT, EGGPLANT_CROP_KEY, EGGPLANT_CROP_PLACED_KEY);
    public static final FarmlandCrop ELDERBERRY = new FarmlandCrop(ItemNamesV2.ELDERBERRY, true, TagCategory.FRUITS, RAW_CROP_1, HAS_ELDERBERRY, ELDERBERRY_CROP_KEY, ELDERBERRY_CROP_PLACED_KEY);
    public static final FarmlandCrop GARLIC = new FarmlandCrop(ItemNamesV2.GARLIC, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_GARLIC, GARLIC_CROP_KEY, GARLIC_CROP_PLACED_KEY);
    public static final FarmlandCrop GINGER = new FarmlandCrop(ItemNamesV2.GINGER, true, TagCategory.VEGETABLES, null, HAS_GINGER, GINGER_CROP_KEY, GINGER_CROP_PLACED_KEY);
    public static final FarmlandCrop GRAPE = new FarmlandCrop(ItemNamesV2.GRAPE, true, TagCategory.FRUITS, RAW_CROP_1, HAS_GRAPE, GRAPE_CROP_KEY, GRAPE_CROP_PLACED_KEY);
    public static final FarmlandCrop GREENBEAN = new FarmlandCrop(ItemNamesV2.GREENBEAN, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_GREENBEAN, GREENBEAN_CROP_KEY, GREENBEAN_CROP_PLACED_KEY);
    public static final FarmlandCrop GREENONION = new FarmlandCrop(ItemNamesV2.GREENONION, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_GREENONION, GREENONION_CROP_KEY, GREENONION_CROP_PLACED_KEY);
    public static final FarmlandCrop HONEYDEW = new FarmlandCrop(ItemNamesV2.HONEYDEW, false, TagCategory.FRUITS, RAW_CROP_1, HAS_HONEYDEW, HONEYDEW_CROP_KEY, HONEYDEW_CROP_PLACED_KEY);
    public static final FarmlandCrop HOPS = new FarmlandCrop(ItemNamesV2.HOPS, false, TagCategory.CROPS, null, HAS_HOPS, HOPS_CROP_KEY, HOPS_CROP_PLACED_KEY);
    public static final FarmlandCrop KALE = new FarmlandCrop(ItemNamesV2.KALE, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_KALE, KALE_CROP_KEY, KALE_CROP_PLACED_KEY);
    public static final FarmlandCrop KIWI = new FarmlandCrop(ItemNamesV2.KIWI, true, TagCategory.FRUITS, RAW_CROP_1, HAS_KIWI, KIWI_CROP_KEY, KIWI_CROP_PLACED_KEY);
    public static final FarmlandCrop LEEK = new FarmlandCrop(ItemNamesV2.LEEK, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_LEEK, LEEK_CROP_KEY, LEEK_CROP_PLACED_KEY);
    public static final FarmlandCrop LETTUCE = new FarmlandCrop(ItemNamesV2.LETTUCE, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_LETTUCE, LETTUCE_CROP_KEY, LETTUCE_CROP_PLACED_KEY);
    public static final FarmlandCrop MUSTARD = new FarmlandCrop(ItemNamesV2.MUSTARD, false, TagCategory.VEGETABLES, null, HAS_MUSTARD, MUSTARD_CROP_KEY, MUSTARD_CROP_PLACED_KEY);
    public static final FarmlandCrop OAT = new FarmlandCrop(ItemNamesV2.OAT, false, TagCategory.GRAIN, RAW_CROP_1, HAS_OAT, OAT_CROP_KEY, OAT_CROP_PLACED_KEY);
    public static final FarmlandCrop OLIVE = new FarmlandCrop(ItemNamesV2.OLIVE, true, TagCategory.FRUITS, RAW_CROP_1, HAS_OLIVE, OLIVE_CROP_KEY, OLIVE_CROP_PLACED_KEY);
    public static final FarmlandCrop ONION = new FarmlandCrop(ItemNamesV2.ONION, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_ONION, ONION_CROP_KEY, ONION_CROP_PLACED_KEY);
    public static final FarmlandCrop PEANUT = new FarmlandCrop(ItemNamesV2.PEANUT, true, TagCategory.CROPS, RAW_CROP_1, HAS_PEANUT, PEANUT_CROP_KEY, PEANUT_CROP_PLACED_KEY);
    public static final FarmlandCrop PEPPER = new FarmlandCrop(ItemNamesV2.PEPPER, false, TagCategory.CROPS, null, HAS_PEPPER, PEPPER_CROP_KEY, PEPPER_CROP_PLACED_KEY);
    public static final FarmlandCrop PINEAPPLE = new FarmlandCrop(ItemNamesV2.PINEAPPLE, true, TagCategory.FRUITS, RAW_CROP_1, HAS_PINEAPPLE, PINEAPPLE_CROP_KEY, PINEAPPLE_CROP_PLACED_KEY);
    public static final FarmlandCrop RADISH = new FarmlandCrop(ItemNamesV2.RADISH, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_RADISH, RADISH_CROP_KEY, RADISH_CROP_PLACED_KEY);
    public static final FarmlandCrop RASPBERRY = new FarmlandCrop(ItemNamesV2.RASPBERRY, true, TagCategory.FRUITS, RAW_CROP_1, HAS_RASPBERRY, RASPBERRY_CROP_KEY, RASPBERRY_CROP_PLACED_KEY);
    public static final FarmlandCrop RHUBARB = new FarmlandCrop(ItemNamesV2.RHUBARB, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_RHUBARB, RHUBARB_CROP_KEY, RHUBARB_CROP_PLACED_KEY);
    public static final FarmlandCrop RICE = new FarmlandCrop(ItemNamesV2.RICE, false, TagCategory.GRAIN, REG_1, HAS_RICE, RICE_CROP_KEY, RICE_CROP_PLACED_KEY);
    public static final FarmlandCrop RUTABAGA = new FarmlandCrop(ItemNamesV2.RUTABAGA, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_RUTABAGA, RUTABAGA_CROP_KEY, RUTABAGA_CROP_PLACED_KEY);
    public static final FarmlandCrop SAGUARO = new FarmlandCrop(ItemNamesV2.SAGUARO, true, TagCategory.FRUITS, RAW_CROP_1, HAS_SAGUARO, SAGUARO_CROP_KEY, SAGUARO_CROP_PLACED_KEY);
    public static final FarmlandCrop SOYBEAN = new FarmlandCrop(ItemNamesV2.SOYBEAN, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_SOYBEAN, SOYBEAN_CROP_KEY, SOYBEAN_CROP_PLACED_KEY);
    public static final FarmlandCrop SPINACH = new FarmlandCrop(ItemNamesV2.SPINACH, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_SPINACH, SPINACH_CROP_KEY, SPINACH_CROP_PLACED_KEY);
    public static final FarmlandCrop SQUASH = new FarmlandCrop(ItemNamesV2.SQUASH, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_SQUASH, SQUASH_CROP_KEY, SQUASH_CROP_PLACED_KEY);
    public static final FarmlandCrop STRAWBERRY = new FarmlandCrop(ItemNamesV2.STRAWBERRY, true, TagCategory.FRUITS, RAW_CROP_1, HAS_STRAWBERRY, STRAWBERRY_CROP_KEY, STRAWBERRY_CROP_PLACED_KEY);
    public static final FarmlandCrop SWEETPOTATO = new FarmlandCrop(ItemNamesV2.SWEETPOTATO, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_SWEETPOTATO, SWEETPOTATO_CROP_KEY, SWEETPOTATO_CROP_PLACED_KEY);
    public static final FarmlandCrop TEA_LEAVES = new FarmlandCrop("tea", ItemNamesV2.TEA_LEAVES, false, TagCategory.CROPS, null, HAS_TEA_LEAVES, TEA_LEAVES_CROP_KEY, TEA_LEAVES_CROP_PLACED_KEY);
    public static final FarmlandCrop TOMATILLO = new FarmlandCrop(ItemNamesV2.TOMATILLO, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_TOMATILLO, TOMATILLO_CROP_KEY, TOMATILLO_CROP_PLACED_KEY);
    public static final FarmlandCrop TOMATO = new FarmlandCrop(ItemNamesV2.TOMATO, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_TOMATO, TOMATO_CROP_KEY, TOMATO_CROP_PLACED_KEY);
    public static final FarmlandCrop TURMERIC = new FarmlandCrop(ItemNamesV2.TURMERIC, false, TagCategory.CROPS, null, HAS_TURMERIC, TURMERIC_CROP_KEY, TURMERIC_CROP_PLACED_KEY);
    public static final FarmlandCrop TURNIP = new FarmlandCrop(ItemNamesV2.TURNIP, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_TURNIP, TURNIP_CROP_KEY, TURNIP_CROP_PLACED_KEY);
    public static final FarmlandCrop VANILLA = new FarmlandCrop(ItemNamesV2.VANILLA, false, TagCategory.CROPS, null, HAS_VANILLA, VANILLA_CROP_KEY, VANILLA_CROP_PLACED_KEY);
    public static final FarmlandCrop YAM = new FarmlandCrop(ItemNamesV2.YAM, true, TagCategory.VEGETABLES, RAW_CROP_1, HAS_YAM, YAM_CROP_KEY, YAM_CROP_PLACED_KEY);
    public static final FarmlandCrop ZUCCHINI = new FarmlandCrop(ItemNamesV2.ZUCCHINI, false, TagCategory.VEGETABLES, RAW_CROP_1, HAS_ZUCCHINI, ZUCCHINI_CROP_KEY, ZUCCHINI_CROP_PLACED_KEY);

    public static final TreeCrop ALMOND = new TreeCrop(ItemNamesV2.ALMOND, true, Blocks.DARK_OAK_LOG, Blocks.DARK_OAK_LEAVES, TagCategory.NUTS, RAW_CROP_2, 4, 3, 0,
            ALMOND_TREE_KEY, ALMOND_TREE_PLACED_KEY);
    public static final TreeCrop APPLE = new TreeCrop(ItemNamesV2.APPLE, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, null, 5, 3, 0,
            APPLE_TREE_KEY, APPLE_TREE_PLACED_KEY);
    public static final TreeCrop APRICOT = new TreeCrop(ItemNamesV2.APRICOT, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 2, 0,
            APRICOT_TREE_KEY, APRICOT_TREE_PLACED_KEY);
    public static final TreeCrop AVOCADO = new TreeCrop(ItemNamesV2.AVOCADO, true, Blocks.SPRUCE_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 3, 0,
            AVOCADO_TREE_KEY, AVOCADO_TREE_PLACED_KEY);
    public static final TreeCrop BANANA = new TreeCrop(ItemNamesV2.BANANA, true, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 4, 8, 0,
            BANANA_TREE_KEY, BANANA_TREE_PLACED_KEY);
    public static final TreeCrop CASHEW = new TreeCrop(ItemNamesV2.CASHEW, true, Blocks.DARK_OAK_LOG, Blocks.DARK_OAK_LEAVES, TagCategory.CROPS, RAW_CROP_2, 4, 3, 0,
            CASHEW_TREE_KEY, CASHEW_TREE_PLACED_KEY);
    public static final TreeCrop CHERRY = new TreeCrop(ItemNamesV2.CHERRY, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 3, 0,
            CHERRY_TREE_KEY, CHERRY_TREE_PLACED_KEY);
    public static final TreeCrop COCONUT = new TreeCrop(ItemNamesV2.COCONUT, true, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 2, 3,
            COCONUT_TREE_KEY, COCONUT_TREE_PLACED_KEY);
    public static final TreeCrop DATE = new TreeCrop(ItemNamesV2.DATE, true, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 8, 0,
            DATE_TREE_KEY, DATE_TREE_PLACED_KEY);
    public static final TreeCrop DRAGONFRUIT = new TreeCrop(ItemNamesV2.DRAGONFRUIT, true, Blocks.JUNGLE_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 7, 0,
            DRAGON_FRUIT_TREE_KEY, DRAGONFRUIT_TREE_PLACED_KEY);
    public static final TreeCrop FIG = new TreeCrop(ItemNamesV2.FIG, true, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 4, 8, 0,
            FIG_TREE_KEY, FIG_TREE_PLACED_KEY);
    public static final TreeCrop GRAPEFRUIT = new TreeCrop(ItemNamesV2.GRAPEFRUIT, true, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 4, 8, 0,
            GRAPEFRUIT_TREE_KEY, GRAPEFRUIT_TREE_PLACED_KEY);
    public static final TreeCrop KUMQUAT = new TreeCrop(ItemNamesV2.KUMQUAT, true, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 4, 8, 0,
            KUMQUAT_TREE_KEY, KUMQUAT_TREE_PLACED_KEY);
    public static final TreeCrop LEMON = new TreeCrop(ItemNamesV2.LEMON, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 3, 0,
            LEMON_TREE_KEY, LEMON_TREE_PLACED_KEY);
    public static final TreeCrop LIME = new TreeCrop(ItemNamesV2.LIME, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 2, 0,
            LIME_TREE_KEY, LIME_TREE_PLACED_KEY);
    public static final TreeCrop MANGO = new TreeCrop(ItemNamesV2.MANGO, true, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 8, 0,
            MANGO_TREE_KEY, MANGO_TREE_PLACED_KEY);
    public static final TreeCrop NECTARINE = new TreeCrop(ItemNamesV2.NECTARINE, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 4, 4, 0,
            NECTARINE_TREE_KEY, NECTARINE_TREE_PLACED_KEY);
    public static final TreeCrop NUTMEG = new TreeCrop(ItemNamesV2.NUTMEG, true, Blocks.JUNGLE_LOG, Blocks.JUNGLE_LEAVES, TagCategory.CROPS, RAW_CROP_2, 4, 8, 0,
            NUTMEG_TREE_KEY, NUTMEG_TREE_PLACED_KEY);
    public static final TreeCrop ORANGE = new TreeCrop(ItemNamesV2.ORANGE, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 4, 4, 0,
            ORANGE_TREE_KEY, ORANGE_TREE_PLACED_KEY);
    public static final TreeCrop PEACH = new TreeCrop(ItemNamesV2.PEACH, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 3, 0,
            PEACH_TREE_KEY, PEACH_TREE_PLACED_KEY);
    public static final TreeCrop PEAR = new TreeCrop(ItemNamesV2.PEAR, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 2, 0,
            PEAR_TREE_KEY, PEAR_TREE_PLACED_KEY);
    public static final TreeCrop PECAN = new TreeCrop(ItemNamesV2.PECAN, true, Blocks.DARK_OAK_LOG, Blocks.DARK_OAK_LEAVES, TagCategory.NUTS, RAW_CROP_2, 4, 3, 0,
            PECAN_TREE_KEY, PECAN_TREE_PLACED_KEY);
    public static final TreeCrop PERSIMMON = new TreeCrop(ItemNamesV2.PERSIMMON, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 3, 0,
            PERSIMMON_TREE_KEY, PERSIMMON_TREE_PLACED_KEY);
    public static final TreeCrop PLUM = new TreeCrop(ItemNamesV2.PLUM, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 3, 0,
            PLUM_TREE_KEY, PLUM_TREE_PLACED_KEY);
    public static final TreeCrop STARFRUIT = new TreeCrop(ItemNamesV2.STARFRUIT, true, Blocks.OAK_LOG, Blocks.OAK_LEAVES, TagCategory.FRUITS, RAW_CROP_2, 5, 3, 0,
            STAR_FRUIT_TREE_KEY, STARFRUIT_TREE_PLACED_KEY);
    public static final TreeCrop WALNUT = new TreeCrop(ItemNamesV2.WALNUT, true, Blocks.DARK_OAK_LOG, Blocks.DARK_OAK_LEAVES, TagCategory.NUTS, RAW_CROP_2, 4, 3, 0,
            WALNUT_TREE_KEY, WALNUT_TREE_PLACED_KEY);

    public static final Tree CINNAMON = new Tree(ItemNamesV2.CINNAMON, false, TagCategory.CROPS, 4, 3, 0, CINNAMON_TREE_KEY, CINNAMON_TREE_PLACED_KEY);

    public static final Seafood ANCHOVY = new Seafood(ItemNamesV2.ANCHOVY, true, RAW_MEAT_1);
    public static final Seafood CALAMARI = new Seafood(ItemNamesV2.CALAMARI, false, RAW_MEAT_1);
    public static final Seafood CLAM = new Seafood(ItemNamesV2.CLAM, true, RAW_MEAT_1);
    public static final Seafood CRAB = new Seafood(ItemNamesV2.CRAB, true, RAW_MEAT_1);
    public static final Seafood GLOWING_CALAMARI = new Seafood(ItemNamesV2.GLOWING_CALAMARI, false, RAW_MEAT_1);
    public static final Seafood OYSTER = new Seafood(ItemNamesV2.OYSTER, true, RAW_MEAT_1);
    public static final Seafood ROE = new Seafood(ItemNamesV2.ROE, false, RAW_MEAT_1);
    public static final Seafood SHRIMP = new Seafood(ItemNamesV2.SHRIMP, false, RAW_MEAT_1);
    public static final Seafood TUNA = new Seafood(ItemNamesV2.TUNA, false, RAW_MEAT_1);

    public static final Furnace BAKED_BEANS = new Furnace(ItemNamesV2.BAKED_BEANS, false, FURNACE_5);
    public static final Furnace BAKED_SWEET_POTATO = new Furnace(ItemNamesV2.BAKED_SWEET_POTATO, true, FURNACE_5);
    public static final Furnace BAKED_YAM = new Furnace(ItemNamesV2.BAKED_YAM, true, FURNACE_5);
    public static final Furnace CARAMEL = new Furnace(ItemNamesV2.CARAMEL, false, null);
    public static final Furnace COOKED_ANCHOVY = new Furnace(ItemNamesV2.COOKED_ANCHOVY, true, FURNACE_4);
    public static final Furnace COOKED_BACON = new Furnace(ItemNamesV2.COOKED_BACON, false, FURNACE_7);
    public static final Furnace COOKED_CALAMARI = new Furnace(ItemNamesV2.COOKED_CALAMARI, false, FURNACE_5);
    public static final Furnace COOKED_SHRIMP = new Furnace(ItemNamesV2.COOKED_SHRIMP, false, FURNACE_5);
    public static final Furnace COOKED_TUNA = new Furnace(ItemNamesV2.COOKED_TUNA, false, REG_6);
    public static final Furnace MOLASSES = new Furnace(ItemNamesV2.MOLASSES, false, null);
    public static final Furnace POPCORN = new Furnace(ItemNamesV2.POPCORN, false, FURNACE_3);
    public static final Furnace RAISINS = new Furnace(ItemNamesV2.RAISINS, false, FURNACE_3);
    public static final Furnace TOAST = new Furnace(ItemNamesV2.TOAST, true, FURNACE_7);

    public static final Juice APPLE_JUICE = new Juice(ItemNamesV2.APPLE_JUICE, APPLE);
    public static final Juice CRANBERRY_JUICE = new Juice(ItemNamesV2.CRANBERRY_JUICE, CRANBERRY);
    public static final Juice GRAPE_JUICE = new Juice(ItemNamesV2.GRAPE_JUICE, GRAPE);
    public static final Juice MELON_JUICE = new Juice(ItemNamesV2.MELON_JUICE, VanillaCrops.MELON);
    public static final Juice ORANGE_JUICE = new Juice(ItemNamesV2.ORANGE_JUICE, ORANGE);
    public static final Juice PINEAPPLE_JUICE = new Juice(ItemNamesV2.PINEAPPLE_JUICE, PINEAPPLE);
    public static final Juice SAGUARO_JUICE = new Juice(ItemNamesV2.SAGUARO_JUICE, SAGUARO);
    public static final Juice TOMATO_JUICE = new Juice(ItemNamesV2.TOMATO_JUICE, TOMATO, false);

    public static final Jam APRICOT_JAM = new Jam(ItemNamesV2.APRICOT_JAM, APRICOT);
    public static final Jam BLACKBERRY_JAM = new Jam(ItemNamesV2.BLACKBERRY_JAM, BLACKBERRY);
    public static final Jam BLUEBERRY_JAM = new Jam(ItemNamesV2.BLUEBERRY_JAM, BLUEBERRY);
    public static final Jam CHERRY_JAM = new Jam(ItemNamesV2.CHERRY_JAM, CHERRY);
    public static final Jam ELDERBERRY_JAM = new Jam(ItemNamesV2.ELDERBERRY_JAM, ELDERBERRY);
    public static final Jam GRAPE_JAM = new Jam(ItemNamesV2.GRAPE_JAM, GRAPE);
    public static final Jam PEACH_JAM = new Jam(ItemNamesV2.PEACH_JAM, PEACH);
    public static final Jam RASPBERRY_JAM = new Jam(ItemNamesV2.RASPBERRY_JAM, RASPBERRY);
    public static final Jam STRAWBERRY_JAM = new Jam(ItemNamesV2.STRAWBERRY_JAM, STRAWBERRY);

    public static final Smoothie BANANA_SMOOTHIE = new Smoothie(ItemNamesV2.BANANA_SMOOTHIE, BANANA);
    public static final Smoothie STRAWBERRY_SMOOTHIE = new Smoothie(ItemNamesV2.STRAWBERRY_SMOOTHIE, STRAWBERRY);

    public static final IceCream MANGO_ICE_CREAM = new IceCream(ItemNamesV2.MANGO_ICE_CREAM, MANGO);
    public static final IceCream PECAN_ICE_CREAM = new IceCream(ItemNamesV2.PECAN_ICE_CREAM, PECAN);
    public static final IceCream STRAWBERRY_ICE_CREAM = new IceCream(ItemNamesV2.STRAWBERRY_ICE_CREAM, STRAWBERRY);
    public static final IceCream VANILLA_ICE_CREAM = new IceCream(ItemNamesV2.VANILLA_ICE_CREAM, VANILLA);

    public static final Pie APPLE_PIE = new Pie(ItemNamesV2.APPLE_PIE, APPLE);
    public static final Pie CHERRY_PIE = new Pie(ItemNamesV2.CHERRY_PIE, CHERRY);
    public static final Pie PECAN_PIE = new Pie(ItemNamesV2.PECAN_PIE, PECAN);
    public static final Pie RHUBARB_PIE = new Pie(ItemNamesV2.RHUBARB_PIE, RHUBARB);

    public static final Utensil COOKING_POT = new Utensil(ItemNamesV2.COOKING_POT, true);
    public static final Utensil FOOD_PRESS = new Utensil(ItemNamesV2.FOOD_PRESS, false);
    public static final Utensil FRYING_PAN = new Utensil(ItemNamesV2.FRYING_PAN, true);
    public static final Utensil KNIFE = new Utensil(ItemNamesV2.KNIFE, true);
    public static final Utensil MORTAR_AND_PESTLE = new Utensil(ItemNamesV2.MORTAR_AND_PESTLE, true);

    // Spices
    public static Item PAPRIKA; // TODO need recipe to make paprika in future update
    public static Item SALT;

    // secondary ingredients?
    public static Item OLIVE_OIL;
    public static Item CHEESE;
    public static Item FLOUR;
    public static Item BUTTER;
    public static Item NOODLE;
    public static Item TOFU;
    public static Item CHOCOLATE;
    public static Item TORTILLA;
    public static Item SOY_SAUCE;
    public static Item DOUGH;
    public static Item RAVIOLI;
    public static Item SALSA;
    public static Item ARTICHOKE_DIP;
    public static Item PEPPERONI;

    // drinks
    public static Item COFFEE;
    public static Item LEMONADE;
    public static Item LIMEADE;
    public static Item SOY_MILK;

    public static Item KALE_SMOOTHIE;
    public static Item FRUIT_SMOOTHIE;

    public static Item CHOCOLATE_MILKSHAKE;

    public static Item BEER;
    public static Item WINE;
    public static Item MEAD;
    public static Item RUM;
    public static Item PUMPKIN_SPICE_LATTE;

    // snacks?
    public static Item BEEF_JERKY;
    public static Item PORK_JERKY;
    public static Item KALE_CHIPS;
    public static Item POTATO_CHIPS;
    public static Item STEAMED_RICE;
    public static Item FRENCH_FRIES;
    public static Item SWEET_POTATO_FRIES;
    public static Item ONION_RINGS;
    public static Item DOUGHNUT;
    public static Item CUCUMBER_SALAD;
    public static Item CAESAR_SALAD;
    public static Item LEAFY_SALAD;
    public static Item FRUIT_SALAD;
    public static Item VEGGIE_SALAD;
    public static Item PORK_AND_BEANS;
    public static Item OATMEAL;
    public static Item LEEK_SOUP;
    public static Item YOGHURT;
    public static Item SAUCY_CHIPS;
    public static Item ROASTED_NUTS;
    public static Item TRAIL_MIX;
    public static Item PROTEIN_BAR;
    public static Item NOUGAT;

    // breakfast
    public static Item SCRAMBLED_EGGS;
    public static Item BUTTERED_TOAST;
    public static Item TOAST_WITH_JAM;


    // meals
    public static Item HAM_SANDWICH;
    public static Item PEANUT_BUTTER_AND_JAM;
    public static Item BLT;
    public static Item GRILLED_CHEESE;
    public static Item TUNA_SANDWICH;
    public static Item CHEESEBURGER;
    public static Item HAMBURGER;
    public static Item TOFUBURGER;
    public static Item PIZZA;
    public static Item SUPREME_PIZZA;
    public static Item CHEESE_PIZZA;
    public static Item PINEAPPLE_PEPPERONI_PIZZA;
    public static Item LEMON_CHICKEN;
    public static Item FRIED_CHICKEN;
    public static Item CHICKEN_AND_NOODLES;
    public static Item CHICKEN_AND_DUMPLINGS;
    public static Item TOFU_AND_DUMPLINGS;
    public static Item SPAGHETTI_SQUASH;
    public static Item CHICKEN_AND_RICE;
    public static Item TACO;
    public static Item SUSHI;
    public static Item EGG_ROLL;
    public static Item CASHEW_CHICKEN;

    // desert block?
    //public static final Item coffeeCake;
    //public static final Item chocolateCake;
    //public static final Item strawberryShortCake;
    //public static final Item carrotCake;
    //public static final Item turtleCake;

    // desert item
    public static Item YAM_JAM;
    public static Item BANANA_CREAM_PIE;
    public static Item CANDY_CORN;
    public static Item RUM_RAISIN_ICE_CREAM;
    public static Item CHEESE_CAKE;
    public static Item BROWNIES;
    public static Item SNICKER_DOODLE;
    public static Item BANANA_NUT_BREAD;
    public static Item CANDIED_NUTS;
    public static Item ALMOND_BRITTLE;
    public static Item OATMEAL_COOKIE;
    public static Item NUTTY_COOKIE;
    //public static final Item praline = new Item(createGroup(id).food(EDIBLE_5));

    public static Item BURRITO;
    public static Item TOSTADA;
    public static Item HORCHATA;
    public static Item CARNITAS;
    public static Item FAJITAS;
    public static Item ENCHILADA;
    public static Item CHURROS;
    public static Item TAMALES;
    public static Item TRES_LECHE_CAKE;
    public static Item STUFFED_POBLANOS;
    public static Item CHILI_RELLENO;
    public static Item CREMA;
    public static Item REFRIED_BEANS;
    public static Item CHIMICHANGA;
    public static Item QUESADILLA;

    public static Item CORN_HUSK;
    public static Item WHIPPING_CREAM;

    // 1.4.0
    public static Item SHEPHERDS_PIE;
    public static Item BEEF_WELLINGTON;
    public static Item FISH_AND_CHIPS;
    public static Item ETON_MESS;
    public static Item TEA;
    public static Item CORNISH_PASTY;
    public static Item SCONES;
    public static Item FIGGY_PUDDING;
    public static Item TREACLE_TART;
    public static Item STICKY_TOFFEE_PUDDING;
    public static Item TRIFLE;
    public static Item WATER_BOTTLE;
    public static Item MILK_BOTTLE;

    // 1.7.0
    public static Item AJVAR;
    public static Item AJVAR_TOAST;
    public static Item AVOCADO_TOAST;
    public static Item BEEF_STEW;
    public static Item BEEF_STIR_FRY;
    public static Item BUTTERED_GREEN_BEANS;
    public static Item CHEESY_ASPARAGUS;
    public static Item CHOCOLATE_ICE_CREAM;
    public static Item EGGPLANT_PARMESAN;
    public static Item FRUIT_CAKE;
    public static Item GRILLED_EGGPLANT;
    public static Item KIWI_SORBET;
    public static Item LEMON_COCONUT_BAR;
    public static Item NETHER_WART_STEW;
    public static Item PEANUT_BUTTER;
    public static Item PEANUT_BUTTER_W_CELERY;
    public static Item POTATO_SOUP;
    public static Item RATATOUILLE;
    public static Item RAW_BACON;
    public static Item RHUBARB_CRISP;
    public static Item ROASTED_ASPARAGUS;
    public static Item ROASTED_RADISHES;
    public static Item ROASTED_SQUASH;
    public static Item ROASTED_TURNIPS;
    public static Item STEAMED_BROCCOLI;
    public static Item STEAMED_GREEN_BEANS;
    public static Item STIR_FRY;
    public static Item STUFFED_ARTICHOKE;
    public static Item TOAST_SANDWICH;

    // 2.0.0
    public static Item ROASTED_PUMPKIN_SEEDS;
    public static Item ROASTED_SUNFLOWER_SEEDS;
    public static Item PUMPKIN_BARS;
    public static Item CORN_BREAD;
    public static Item PUMPKIN_SOUP;
    public static Item MERINGUE;
    public static Item CABBAGE_ROLL;
    public static Item BORSCHT;
    public static Item GOULASH;
    public static Item BEETROOT_SALAD;
    public static Item CANDIED_KUMQUATS;
    public static Item STEAMED_CRAB;
    public static Item SEA_LETTUCE;
    public static Item DEEP_FRIED_SHRIMP;
    public static Item TUNA_ROLL;
    public static Item FRIED_CALAMARI;
    public static Item CRAB_LEGS;
    public static Item STEAMED_CLAMS;
    public static Item GRILLED_OYSTERS;
    public static Item ANCHOVY_PIZZA;
    public static Item MASHED_POTATOES;

    // 2.1.0
    public static Item BAKED_CREPES;
    public static Item CINNAMON_ROLL; // 3
    public static Item CROQUE_MADAME;
    public static Item CROQUE_MONSIEUR;
    public static Item DAUPHINE_POTATOES;
    public static Item FRIED_FROG_LEGS;
    public static Item FROG_LEGS;
    public static Item GROUND_PORK;
    public static Item HASHED_BROWN;
    public static Item MACARON;
    public static Item QUICHE;
    public static Item SAUSAGE;
    public static Item SUNNY_SIDE_EGGS;
    public static Item SWEET_CREPES;
    public static Item THE_BIG_BREAKFAST;

    public static Item CARROT_CAKE; // SHAPED sugar, milk, 3x carrots, flour, result 1 cake
    public static Item PICKLED_CUCUMBER; // shapeless, water bottle from croptopia, salt, 2x cucumber. Result 2 pickled cucumber
    public static Item PICKLED_BEETS; // shapeless, water bottle from croptopai, salt, 2x MINECRAFT beets. Result 2 pickled beets
    public static Item PICKLED_RADISH; // shapeless water bottle from croptopia, salt, 2x radish, result 2 pickled radish
    public static Item PICKLED_GARLIC; // shapeless water btotle from croptopia, salt, 2x garlic, result 2 pickled garlic
    public static Item PICKLED_ONIONS; // shapeless water bottle from croptopia, salt, 2x onion, result 2 pickled onion
    public static Item PICKLED_GINGER; // shapeless water bottle from croptopia, salt, 2x ginger, result 2 pickled ginger
    public static Item KIMCHI; // shapeless water bottle from croptopia, salt, 2x cabbage, result 2 kimchi
    public static Item SAUERKRAUT; // shapeless milk bottle from croptopia, salt, 2x cabbage, result 2 sauerkraut
    public static Item PICKLED_ANCHOVIES; // shapeless water bottle from croptopia, salt 2x anchovy, result 2 pickled anchovie
    public static Item PICKLED_EGGS; // shapeless water bottle from croptopia, salt, 2x MINECRAFT eggs, result 2 pickled eggs
    public static Item BIBIMBAP; // SHAPED rice, vegetable tag, sunny side eggs, beef, soy sauce result 1 bibimbap
    public static Item TTEOKBOKKI; // no recipe.
    public static Item BIBIM_NENGMYUM; // Shaped noodles, wheat, cucumber, pickled radish, egg. result 1.
    public static Item EGG_FRIED_RICE; // rice, egg, soy sauce, salt,
    public static Item FRIED_RICE; // rice, soy sauce, <MIXED INGREDIENT (beef, pork, shrimp, tofu) (create tag)>, salt,
    public static Item VEGGIE_FRIED_RICE; // rice, soy sauce, green onion, carrot, green beans, salt
    public static Item SESAME_CHICKEN; // SHAPED, 1x sesame (#c:sesames), 1x minecraft chicken.
    public static Item ORANGE_CHICKEN; // SHAPED, 1x orange, 1x minecraft chicken, pepper.
    public static Item PINEAPPLE_CHICKEN; // Shaped 1x pineapple, 1x minecraft chicken
    public static Item TERYAKI_CHICKEN; // 1x Chicken, 1x soy sauce, pepper
    public static Item COOKING_OIL; // crafted by using (avocado/walnut/almond/corn/vegetables/w/e else for oils). Create a tag called converts_to_cooking_oil and add all those crops to it.



    public static Furnace COOKED_RAVAGER_MEAT = new Furnace(ItemNamesV2.COOKED_RAVAGER_MEAT, false, REG_10);
    public static Item DRAGON_EGG_OMELETTE;
    public static Item MOUNTAIN_SALT;
    public static Item NETHER_STAR_CAKE;
    public static Item RAW_RAVAGER_MEAT;
    public static Item TRANSCENDENTAL_BREAKFAST;


    public static Block SALT_ORE_BLOCK;
    public static Item SALT_ORE;

    public static Item GUIDE;

    public static void registerBlocks(RegisterFunction<Block> register) {
        for (Consumer<RegisterFunction<Block>> entry : BLOCK_REGISTER.getEntries()) {
            entry.accept(register);
        }

        SALT_ORE_BLOCK = register.register(createIdentifier(BlockNames.SALT_ORE), (id) -> new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, id)).mapColor(MapColor.SAND).strength(0.5F).sound(SoundType.SAND)));
    }


    public static void registerItems(RegisterFunction<Item> register) {
        for (Consumer<RegisterFunction<Item>> entry : ITEM_REGISTER.getEntries()) {
            entry.accept(register);
        }

        PAPRIKA = register.register(createIdentifier(ItemNamesV2.PAPRIKA), (id) -> new Item(createGroup(id)));
        SALT = register.register(createIdentifier(ItemNamesV2.SALT), (id) -> new Item(createGroup(id)));
        OLIVE_OIL = register.register(createIdentifier(ItemNamesV2.OLIVE_OIL), (id) -> new Item(createGroup(id)));
        CHEESE = register.register(createIdentifier(ItemNamesV2.CHEESE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_3))));
        FLOUR = register.register(createIdentifier(ItemNamesV2.FLOUR), (id) -> new Item(createGroup(id)));
        BUTTER = register.register(createIdentifier(ItemNamesV2.BUTTER), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_3))));
        NOODLE = register.register(createIdentifier(ItemNamesV2.NOODLE), (id) -> new Item(createGroup(id)));
        TOFU = register.register(createIdentifier(ItemNamesV2.TOFU), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        CHOCOLATE = register.register(createIdentifier(ItemNamesV2.CHOCOLATE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        TORTILLA = register.register(createIdentifier(ItemNamesV2.TORTILLA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        SOY_SAUCE = register.register(createIdentifier(ItemNamesV2.SOY_SAUCE), (id) -> new Item(createGroup(id)));
        DOUGH = register.register(createIdentifier(ItemNamesV2.DOUGH), (id) -> new Item(createGroup(id)));
        RAVIOLI = register.register(createIdentifier(ItemNamesV2.RAVIOLI), (id) -> new Item(createGroup(id)));
        SALSA = register.register(createIdentifier(ItemNamesV2.SALSA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        ARTICHOKE_DIP = register.register(createIdentifier(ItemNamesV2.ARTICHOKE_DIP), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        PEPPERONI = register.register(createIdentifier(ItemNamesV2.PEPPERONI), (id) -> new Item(createGroup(id).food(FoodConstructor.createBuilder(REG_5).build())));
        COFFEE = register.register(createIdentifier(ItemNamesV2.COFFEE), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_5).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        LEMONADE = register.register(createIdentifier(ItemNamesV2.LEMONADE), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_5).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        LIMEADE = register.register(createIdentifier(ItemNamesV2.LIMEADE), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_5).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        SOY_MILK = register.register(createIdentifier(ItemNamesV2.SOY_MILK), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_5).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        KALE_SMOOTHIE = register.register(createIdentifier(ItemNamesV2.KALE_SMOOTHIE), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_14).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        FRUIT_SMOOTHIE = register.register(createIdentifier(ItemNamesV2.FRUIT_SMOOTHIE), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_7).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        CHOCOLATE_MILKSHAKE = register.register(createIdentifier(ItemNamesV2.CHOCOLATE_MILKSHAKE), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_7).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        BEER = register.register(createIdentifier(ItemNamesV2.BEER), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_7).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        WINE = register.register(createIdentifier(ItemNamesV2.WINE), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_7).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        MEAD = register.register(createIdentifier(ItemNamesV2.MEAD), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_7).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        RUM = register.register(createIdentifier(ItemNamesV2.RUM), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_7).alwaysEdible().build()).craftRemainder(Items.GLASS_BOTTLE)));
        PUMPKIN_SPICE_LATTE = register.register(createIdentifier(ItemNamesV2.PUMPKIN_SPICE_LATTE), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_14).alwaysEdible().build())));
        BEEF_JERKY = register.register(createIdentifier(ItemNamesV2.BEEF_JERKY), (id) -> new Item(createGroup(id).food(FoodConstructor.createBuilder(REG_5).build())));
        PORK_JERKY = register.register(createIdentifier(ItemNamesV2.PORK_JERKY), (id) -> new Item(createGroup(id).food(FoodConstructor.createBuilder(REG_5).build())));
        KALE_CHIPS = register.register(createIdentifier(ItemNamesV2.KALE_CHIPS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        POTATO_CHIPS = register.register(createIdentifier(ItemNamesV2.POTATO_CHIPS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        STEAMED_RICE = register.register(createIdentifier(ItemNamesV2.STEAMED_RICE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        FRENCH_FRIES = register.register(createIdentifier(ItemNamesV2.FRENCH_FRIES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        SWEET_POTATO_FRIES = register.register(createIdentifier(ItemNamesV2.SWEET_POTATO_FRIES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        ONION_RINGS = register.register(createIdentifier(ItemNamesV2.ONION_RINGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        DOUGHNUT = register.register(createIdentifier(ItemNamesV2.DOUGHNUT), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        CUCUMBER_SALAD = register.register(createIdentifier(ItemNamesV2.CUCUMBER_SALAD), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_10)).usingConvertsTo(Items.BOWL)));
        CAESAR_SALAD = register.register(createIdentifier(ItemNamesV2.CAESAR_SALAD), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_10)).usingConvertsTo(Items.BOWL)));
        LEAFY_SALAD = register.register(createIdentifier(ItemNamesV2.LEAFY_SALAD), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_10)).usingConvertsTo(Items.BOWL)));
        FRUIT_SALAD = register.register(createIdentifier(ItemNamesV2.FRUIT_SALAD), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_10)).usingConvertsTo(Items.BOWL)));
        VEGGIE_SALAD = register.register(createIdentifier(ItemNamesV2.VEGGIE_SALAD), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_10)).usingConvertsTo(Items.BOWL)));
        PORK_AND_BEANS = register.register(createIdentifier(ItemNamesV2.PORK_AND_BEANS), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_10)).usingConvertsTo(Items.BOWL)));
        OATMEAL = register.register(createIdentifier(ItemNamesV2.OATMEAL), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_7)).usingConvertsTo(Items.BOWL)));
        LEEK_SOUP = register.register(createIdentifier(ItemNamesV2.LEEK_SOUP), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_7)).usingConvertsTo(Items.BOWL)));
        YOGHURT = register.register(createIdentifier(ItemNamesV2.YOGHURT), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_5)).usingConvertsTo(Items.BOWL)));
        SAUCY_CHIPS = register.register(createIdentifier(ItemNamesV2.SAUCY_CHIPS), (id) -> new Item(createSoup(id).food(FoodConstructor.createFoodBowl(REG_7)).usingConvertsTo(Items.BOWL)));
        ROASTED_NUTS = register.register(createIdentifier(ItemNamesV2.ROASTED_NUTS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        TRAIL_MIX = register.register(createIdentifier(ItemNamesV2.TRAIL_MIX), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        PROTEIN_BAR = register.register(createIdentifier(ItemNamesV2.PROTEIN_BAR), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        NOUGAT = register.register(createIdentifier(ItemNamesV2.NOUGAT), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        SCRAMBLED_EGGS = register.register(createIdentifier(ItemNamesV2.SCRAMBLED_EGGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        BUTTERED_TOAST = register.register(createIdentifier(ItemNamesV2.BUTTERED_TOAST), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_9))));
        TOAST_WITH_JAM = register.register(createIdentifier(ItemNamesV2.TOAST_WITH_JAM), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_9))));
        HAM_SANDWICH = register.register(createIdentifier(ItemNamesV2.HAM_SANDWICH), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        PEANUT_BUTTER_AND_JAM = register.register(createIdentifier(ItemNamesV2.PEANUT_BUTTER_AND_JAM), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        BLT = register.register(createIdentifier(ItemNamesV2.BLT), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        GRILLED_CHEESE = register.register(createIdentifier(ItemNamesV2.GRILLED_CHEESE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        TUNA_SANDWICH = register.register(createIdentifier(ItemNamesV2.TUNA_SANDWICH), (id) -> new ReferenceItem(createGroup(id).food(FoodConstructor.createFood(REG_10)),
                Component.literal("A lost cuisine of legends past.").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("\"I waited years, for this!?!\"").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("Finally! a moldy sandwich inside of a decrepit dungeon, if only I could craft it...").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("An ancient food, unknown to the world in how to make.").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY)),
                Component.literal("A lost cuisine of legends past.").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))));
        CHEESEBURGER = register.register(createIdentifier(ItemNamesV2.CHEESEBURGER), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        HAMBURGER = register.register(createIdentifier(ItemNamesV2.HAMBURGER), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        TOFUBURGER = register.register(createIdentifier(ItemNamesV2.TOFUBURGER), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        PIZZA = register.register(createIdentifier(ItemNamesV2.PIZZA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        SUPREME_PIZZA = register.register(createIdentifier(ItemNamesV2.SUPREME_PIZZA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_18))));
        CHEESE_PIZZA = register.register(createIdentifier(ItemNamesV2.CHEESE_PIZZA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        PINEAPPLE_PEPPERONI_PIZZA = register.register(createIdentifier(ItemNamesV2.PINEAPPLE_PEPPERONI_PIZZA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_18))));
        LEMON_CHICKEN = register.register(createIdentifier(ItemNamesV2.LEMON_CHICKEN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        FRIED_CHICKEN = register.register(createIdentifier(ItemNamesV2.FRIED_CHICKEN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CHICKEN_AND_NOODLES = register.register(createIdentifier(ItemNamesV2.CHICKEN_AND_NOODLES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CHICKEN_AND_DUMPLINGS = register.register(createIdentifier(ItemNamesV2.CHICKEN_AND_DUMPLINGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        TOFU_AND_DUMPLINGS = register.register(createIdentifier(ItemNamesV2.TOFU_AND_DUMPLINGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        SPAGHETTI_SQUASH = register.register(createIdentifier(ItemNamesV2.SPAGHETTI_SQUASH), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CHICKEN_AND_RICE = register.register(createIdentifier(ItemNamesV2.CHICKEN_AND_RICE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        TACO = register.register(createIdentifier(ItemNamesV2.TACO), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        SUSHI = register.register(createIdentifier(ItemNamesV2.SUSHI), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        EGG_ROLL = register.register(createIdentifier(ItemNamesV2.EGG_ROLL), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CASHEW_CHICKEN = register.register(createIdentifier(ItemNamesV2.CASHEW_CHICKEN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        YAM_JAM = register.register(createIdentifier(ItemNamesV2.YAM_JAM), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        BANANA_CREAM_PIE = register.register(createIdentifier(ItemNamesV2.BANANA_CREAM_PIE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        CANDY_CORN = register.register(createIdentifier(ItemNamesV2.CANDY_CORN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        RUM_RAISIN_ICE_CREAM = register.register(createIdentifier(ItemNamesV2.RUM_RAISIN_ICE_CREAM), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        CHEESE_CAKE = register.register(createIdentifier(ItemNamesV2.CHEESE_CAKE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        BROWNIES = register.register(createIdentifier(ItemNamesV2.BROWNIES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        SNICKER_DOODLE = register.register(createIdentifier(ItemNamesV2.SNICKER_DOODLE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        BANANA_NUT_BREAD = register.register(createIdentifier(ItemNamesV2.BANANA_NUT_BREAD), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CANDIED_NUTS = register.register(createIdentifier(ItemNamesV2.CANDIED_NUTS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        ALMOND_BRITTLE = register.register(createIdentifier(ItemNamesV2.ALMOND_BRITTLE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        OATMEAL_COOKIE = register.register(createIdentifier(ItemNamesV2.RAISIN_OATMEAL_COOKIE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        NUTTY_COOKIE = register.register(createIdentifier(ItemNamesV2.NUTTY_COOKIE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        BURRITO = register.register(createIdentifier(ItemNamesV2.BURRITO), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        TOSTADA = register.register(createIdentifier(ItemNamesV2.TOSTADA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        HORCHATA = register.register(createIdentifier(ItemNamesV2.HORCHATA), (id) -> new Drink(createDrink(id).food(FoodConstructor.createFood(REG_10))));
        CARNITAS = register.register(createIdentifier(ItemNamesV2.CARNITAS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        FAJITAS = register.register(createIdentifier(ItemNamesV2.FAJITAS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        ENCHILADA = register.register(createIdentifier(ItemNamesV2.ENCHILADA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CHURROS = register.register(createIdentifier(ItemNamesV2.CHURROS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        TAMALES = register.register(createIdentifier(ItemNamesV2.TAMALES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        TRES_LECHE_CAKE = register.register(createIdentifier(ItemNamesV2.TRES_LECHE_CAKE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_18))));
        STUFFED_POBLANOS = register.register(createIdentifier(ItemNamesV2.STUFFED_POBLANOS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        CHILI_RELLENO = register.register(createIdentifier(ItemNamesV2.CHILI_RELLENO), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        CREMA = register.register(createIdentifier(ItemNamesV2.CREMA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_3))));
        REFRIED_BEANS = register.register(createIdentifier(ItemNamesV2.REFRIED_BEANS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        CHIMICHANGA = register.register(createIdentifier(ItemNamesV2.CHIMICHANGA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        QUESADILLA = register.register(createIdentifier(ItemNamesV2.QUESADILLA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CORN_HUSK = register.register(createIdentifier(ItemNamesV2.CORN_HUSK), (id) -> new Item(createGroup(id)));
        WHIPPING_CREAM = register.register(createIdentifier(ItemNamesV2.WHIPPING_CREAM), (id) -> new Item(createGroup(id)));
        SHEPHERDS_PIE = register.register(createIdentifier(ItemNamesV2.SHEPHERDS_PIE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_18))));
        BEEF_WELLINGTON = register.register(createIdentifier(ItemNamesV2.BEEF_WELLINGTON), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_18))));
        FISH_AND_CHIPS = register.register(createIdentifier(ItemNamesV2.FISH_AND_CHIPS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        ETON_MESS = register.register(createIdentifier(ItemNamesV2.ETON_MESS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        TEA = register.register(createIdentifier(ItemNamesV2.TEA), (id) -> new Drink(createDrink(id).food(FoodConstructor.createBuilder(REG_5).alwaysEdible().build())));
        CORNISH_PASTY = register.register(createIdentifier(ItemNamesV2.CORNISH_PASTY), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        SCONES = register.register(createIdentifier(ItemNamesV2.SCONES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        FIGGY_PUDDING = register.register(createIdentifier(ItemNamesV2.FIGGY_PUDDING), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        TREACLE_TART = register.register(createIdentifier(ItemNamesV2.TREACLE_TART), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        STICKY_TOFFEE_PUDDING = register.register(createIdentifier(ItemNamesV2.STICKY_TOFFEE_PUDDING), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        TRIFLE = register.register(createIdentifier(ItemNamesV2.TRIFLE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        WATER_BOTTLE = register.register(createIdentifier(ItemNamesV2.WATER_BOTTLE), (id) -> new Item(createGroup(id)));
        MILK_BOTTLE = register.register(createIdentifier(ItemNamesV2.MILK_BOTTLE), (id) -> new Item(createGroup(id)));
        AJVAR = register.register(createIdentifier(ItemNamesV2.AJVAR), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        AJVAR_TOAST = register.register(createIdentifier(ItemNamesV2.AJVAR_TOAST), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        AVOCADO_TOAST = register.register(createIdentifier(ItemNamesV2.AVOCADO_TOAST), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        BEEF_STEW = register.register(createIdentifier(ItemNamesV2.BEEF_STEW), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        BEEF_STIR_FRY = register.register(createIdentifier(ItemNamesV2.BEEF_STIR_FRY), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        BUTTERED_GREEN_BEANS = register.register(createIdentifier(ItemNamesV2.BUTTERED_GREEN_BEANS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CHEESY_ASPARAGUS = register.register(createIdentifier(ItemNamesV2.CHEESY_ASPARAGUS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CHOCOLATE_ICE_CREAM = register.register(createIdentifier(ItemNamesV2.CHOCOLATE_ICE_CREAM), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        EGGPLANT_PARMESAN = register.register(createIdentifier(ItemNamesV2.EGGPLANT_PARMESAN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_18))));
        FRUIT_CAKE = register.register(createIdentifier(ItemNamesV2.FRUIT_CAKE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        GRILLED_EGGPLANT = register.register(createIdentifier(ItemNamesV2.GRILLED_EGGPLANT), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        KIWI_SORBET = register.register(createIdentifier(ItemNamesV2.KIWI_SORBET), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        LEMON_COCONUT_BAR = register.register(createIdentifier(ItemNamesV2.LEMON_COCONUT_BAR), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        NETHER_WART_STEW = register.register(createIdentifier(ItemNamesV2.NETHER_WART_STEW), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        PEANUT_BUTTER = register.register(createIdentifier(ItemNamesV2.PEANUT_BUTTER), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        PEANUT_BUTTER_W_CELERY = register.register(createIdentifier(ItemNamesV2.PEANUT_BUTTER_W_CELERY), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        POTATO_SOUP = register.register(createIdentifier(ItemNamesV2.POTATO_SOUP), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        RATATOUILLE = register.register(createIdentifier(ItemNamesV2.RATATOUILLE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_18))));
        RAW_BACON = register.register(createIdentifier(ItemNamesV2.RAW_BACON), (id) -> new Item(createGroup(id).food(FoodConstructor.createBuilder(REG_1).build())));
        RHUBARB_CRISP = register.register(createIdentifier(ItemNamesV2.RHUBARB_CRISP), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        ROASTED_ASPARAGUS = register.register(createIdentifier(ItemNamesV2.ROASTED_ASPARAGUS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        ROASTED_RADISHES = register.register(createIdentifier(ItemNamesV2.ROASTED_RADISHES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        ROASTED_SQUASH = register.register(createIdentifier(ItemNamesV2.ROASTED_SQUASH), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        ROASTED_TURNIPS = register.register(createIdentifier(ItemNamesV2.ROASTED_TURNIPS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        STEAMED_BROCCOLI = register.register(createIdentifier(ItemNamesV2.STEAMED_BROCCOLI), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        STEAMED_GREEN_BEANS = register.register(createIdentifier(ItemNamesV2.STEAMED_GREEN_BEANS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_7))));
        STIR_FRY = register.register(createIdentifier(ItemNamesV2.STIR_FRY), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        STUFFED_ARTICHOKE = register.register(createIdentifier(ItemNamesV2.STUFFED_ARTICHOKE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_18))));
        TOAST_SANDWICH = register.register(createIdentifier(ItemNamesV2.TOAST_SANDWICH), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        ROASTED_PUMPKIN_SEEDS = register.register(createIdentifier(ItemNamesV2.ROASTED_PUMPKIN_SEEDS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_4))));
        ROASTED_SUNFLOWER_SEEDS = register.register(createIdentifier(ItemNamesV2.ROASTED_SUNFLOWER_SEEDS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_4))));
        PUMPKIN_BARS = register.register(createIdentifier(ItemNamesV2.PUMPKIN_BARS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_6))));
        CORN_BREAD = register.register(createIdentifier(ItemNamesV2.CORN_BREAD), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        PUMPKIN_SOUP = register.register(createIdentifier(ItemNamesV2.PUMPKIN_SOUP), (id) -> new Item(createSoup(id).food(FoodConstructor.createFood(REG_10))));
        MERINGUE = register.register(createIdentifier(ItemNamesV2.MERINGUE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_6))));
        CABBAGE_ROLL = register.register(createIdentifier(ItemNamesV2.CABBAGE_ROLL), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        BORSCHT = register.register(createIdentifier(ItemNamesV2.BORSCHT), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        GOULASH = register.register(createIdentifier(ItemNamesV2.GOULASH), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_16))));
        BEETROOT_SALAD = register.register(createIdentifier(ItemNamesV2.BEETROOT_SALAD), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CANDIED_KUMQUATS = register.register(createIdentifier(ItemNamesV2.CANDIED_KUMQUATS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_6))));
        STEAMED_CRAB = register.register(createIdentifier(ItemNamesV2.STEAMED_CRAB), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_6))));
        SEA_LETTUCE = register.register(createIdentifier(ItemNamesV2.SEA_LETTUCE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_1))));
        DEEP_FRIED_SHRIMP = register.register(createIdentifier(ItemNamesV2.DEEP_FRIED_SHRIMP), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        TUNA_ROLL = register.register(createIdentifier(ItemNamesV2.TUNA_ROLL), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        FRIED_CALAMARI = register.register(createIdentifier(ItemNamesV2.FRIED_CALAMARI), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        CRAB_LEGS = register.register(createIdentifier(ItemNamesV2.CRAB_LEGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_11))));
        STEAMED_CLAMS = register.register(createIdentifier(ItemNamesV2.STEAMED_CLAMS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_11))));
        GRILLED_OYSTERS = register.register(createIdentifier(ItemNamesV2.GRILLED_OYSTERS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_11))));
        ANCHOVY_PIZZA = register.register(createIdentifier(ItemNamesV2.ANCHOVY_PIZZA), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_15))));
        MASHED_POTATOES = register.register(createIdentifier(ItemNamesV2.MASHED_POTATOES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_9))));

        BAKED_CREPES = register.register(createIdentifier(ItemNamesV2.BAKED_CREPES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        CINNAMON_ROLL = register.register(createIdentifier(ItemNamesV2.CINNAMON_ROLL), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_8))));
        CROQUE_MADAME = register.register(createIdentifier(ItemNamesV2.CROQUE_MADAME), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        CROQUE_MONSIEUR = register.register(createIdentifier(ItemNamesV2.CROQUE_MONSIEUR), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_13))));
        DAUPHINE_POTATOES = register.register(createIdentifier(ItemNamesV2.DAUPHINE_POTATOES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        FRIED_FROG_LEGS = register.register(createIdentifier(ItemNamesV2.FRIED_FROG_LEGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_6))));
        FROG_LEGS = register.register(createIdentifier(ItemNamesV2.FROG_LEGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_3))));
        GROUND_PORK = register.register(createIdentifier(ItemNamesV2.GROUND_PORK), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_1))));
        HASHED_BROWN = register.register(createIdentifier(ItemNamesV2.HASHED_BROWN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_2))));
        MACARON = register.register(createIdentifier(ItemNamesV2.MACARON), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        QUICHE = register.register(createIdentifier(ItemNamesV2.QUICHE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        SAUSAGE = register.register(createIdentifier(ItemNamesV2.SAUSAGE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_3))));
        SUNNY_SIDE_EGGS = register.register(createIdentifier(ItemNamesV2.SUNNY_SIDE_EGGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        SWEET_CREPES = register.register(createIdentifier(ItemNamesV2.SWEET_CREPES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_8))));
        THE_BIG_BREAKFAST = register.register(createIdentifier(ItemNamesV2.THE_BIG_BREAKFAST), (id) -> new ReferenceItem(createGroup(id).food(FoodConstructor.createFood(REG_20)),
                Component.literal("Patricia! Daddy want the Big Breakfast").setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))));

        CARROT_CAKE = register.register(createIdentifier(ItemNamesV2.CARROT_CAKE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        PICKLED_CUCUMBER = register.register(createIdentifier(ItemNamesV2.PICKLED_CUCUMBER), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_4))));
        PICKLED_BEETS = register.register(createIdentifier(ItemNamesV2.PICKLED_BEETS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_4))));
        PICKLED_RADISH = register.register(createIdentifier(ItemNamesV2.PICKLED_RADISH), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_4))));
        PICKLED_GARLIC = register.register(createIdentifier(ItemNamesV2.PICKLED_GARLIC), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_3))));
        PICKLED_ONIONS = register.register(createIdentifier(ItemNamesV2.PICKLED_ONIONS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_4))));
        PICKLED_GINGER = register.register(createIdentifier(ItemNamesV2.PICKLED_GINGER), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_3))));
        KIMCHI = register.register(createIdentifier(ItemNamesV2.KIMCHI), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        SAUERKRAUT = register.register(createIdentifier(ItemNamesV2.SAUERKRAUT), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        PICKLED_ANCHOVIES = register.register(createIdentifier(ItemNamesV2.PICKLED_ANCHOVIES), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_5))));
        PICKLED_EGGS = register.register(createIdentifier(ItemNamesV2.PICKLED_EGGS), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_6))));
        BIBIMBAP = register.register(createIdentifier(ItemNamesV2.BIBIMBAP), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_16))));
        TTEOKBOKKI = register.register(createIdentifier(ItemNamesV2.TTEOKBOKKI), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        BIBIM_NENGMYUM = register.register(createIdentifier(ItemNamesV2.BIBIM_NENGMYUM), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        EGG_FRIED_RICE = register.register(createIdentifier(ItemNamesV2.EGG_FRIED_RICE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        FRIED_RICE = register.register(createIdentifier(ItemNamesV2.FRIED_RICE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        VEGGIE_FRIED_RICE = register.register(createIdentifier(ItemNamesV2.VEGGIE_FRIED_RICE), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_10))));
        SESAME_CHICKEN = register.register(createIdentifier(ItemNamesV2.SESAME_CHICKEN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_14))));
        ORANGE_CHICKEN = register.register(createIdentifier(ItemNamesV2.ORANGE_CHICKEN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        PINEAPPLE_CHICKEN = register.register(createIdentifier(ItemNamesV2.PINEAPPLE_CHICKEN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        TERYAKI_CHICKEN = register.register(createIdentifier(ItemNamesV2.TERYAKI_CHICKEN), (id) -> new Item(createGroup(id).food(FoodConstructor.createFood(REG_12))));
        COOKING_OIL = register.register(createIdentifier(ItemNamesV2.COOKING_OIL), (id) ->
                new Item(createGroup(id).food(FoodConstructor.createBuilder(REG_1).alwaysEdible().build())));

        DRAGON_EGG_OMELETTE = register.register(createIdentifier(ItemNamesV2.DRAGON_EGG_OMELETTE), (id) ->
                new ReferenceItem(createGroup(id).food(FoodConstructor.createBuilder(REG_20)
                                .alwaysEdible().build(), Consumables.defaultFood()
                                .onConsume(
                                        new ApplyStatusEffectsConsumeEffect(
                                                new MobEffectInstance(MobEffects.STRENGTH, 6000)
                                        )
                                ).build())
                        .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true),
                        Component.literal("A tier 3 food, requiring chef level 30")));
        MOUNTAIN_SALT = register.register(createIdentifier(ItemNamesV2.MOUNTAIN_SALT), (id) ->
                new Item(createGroup(id).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));
        NETHER_STAR_CAKE = register.register(createIdentifier(ItemNamesV2.NETHER_STAR_CAKE), (id) ->
                new Item(createGroup(id).food(FoodConstructor.createBuilder(REG_20)
                                .alwaysEdible().build(), Consumables.defaultDrink()
                                .onConsume(
                                        new ApplyStatusEffectsConsumeEffect(
                                                new MobEffectInstance(MobEffects.RESISTANCE, 6000)
                                        )
                                ).build())
                        .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));
        RAW_RAVAGER_MEAT = register.register(createIdentifier(ItemNamesV2.RAW_RAVAGER_MEAT), (id) ->
                new Item(createGroup(id).food(FoodConstructor.createBuilder(REG_3)
                                .build(), Consumables.defaultFood()
                                .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.POISON, 200), 0.25F))
                                .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.HUNGER, 400), 0.15F))
                                .build())));
        TRANSCENDENTAL_BREAKFAST = register.register(createIdentifier(ItemNamesV2.TRANSCENDENTAL_BREAKFAST), (id) ->
                new ReferenceInfiniteItem(createGroup(id).food(FoodConstructor.createBuilder(REG_20)
                                .build(), Consumables.defaultFood()
                                .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 100), 0.1F))
                                .build())
                        .delayedComponent(DataComponents.USE_REMAINDER, context -> new UseRemainder(new ItemStackTemplate(TRANSCENDENTAL_BREAKFAST)))  // doe sthis work? no probably not...
                        .stacksTo(1)
                        .fireResistant()
                        .rarity(Rarity.EPIC)
                        .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true),
                        Component.literal("Some say there are 7 billion bellinis in here...")));

        SALT_ORE = register.register(createIdentifier(ItemNamesV2.SALT_ORE), (id) -> new BlockItem(SALT_ORE_BLOCK, createGroup(id).useItemDescriptionPrefix()));
    }

    public static Stream<Item> createCropStream() {
        return Stream.concat(
                Arrays.stream(FarmlandCrop.FARMLAND_CROPS.toArray(new FarmlandCrop[0])),
                Stream.concat(Arrays.stream(TreeCrop.TREE_CROPS.toArray(new TreeCrop[0])), Arrays.stream(Tree.copy().toArray(new Tree[0])))
        ).map(ItemLike::asItem);
    }

    public static <FC extends FeatureConfiguration, F extends Feature<FC>> Holder<ConfiguredFeature<FC, ?>> register(Identifier id, ConfiguredFeature<FC, F> feature) {
        return Holder.direct(feature);
    }
}
