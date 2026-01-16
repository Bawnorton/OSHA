package com.bawnorton.osha.data.provider;

import com.bawnorton.osha.item.OSHAItems;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public interface OSHARecipeProvider {
	default void buildRecipes(RecipeOutput output) {
		shaped(RecipeCategory.COMBAT, OSHAItems.OSHA_HELMET)
				.define('W', Items.IRON_INGOT)
				.define('X', Items.IRON_HELMET)
				.define('Y', Items.LEATHER)
				.define('Z', Items.YELLOW_DYE)
				.pattern("WWW")
				.pattern("ZXZ")
				.pattern(" Y ")
				.unlockedBy("has_iron_helmet", has(Items.IRON_HELMET))
				.save(output);
		shaped(RecipeCategory.COMBAT, OSHAItems.OSHA_CHESTPLATE)
				.define('W', Items.YELLOW_DYE)
				.define('X', Items.LEATHER_CHESTPLATE)
				.define('Y', Items.IRON_NUGGET)
				.define('Z', Items.ORANGE_DYE)
				.pattern("ZWZ")
				.pattern("YXY")
				.unlockedBy("has_leather_chestplate", has(Items.LEATHER_CHESTPLATE))
				.save(output);
		shaped(RecipeCategory.COMBAT, OSHAItems.OSHA_LEGGINGS)
				.define('X', Items.LEATHER_LEGGINGS)
				.define('Y', Items.IRON_NUGGET)
				.define('Z', Items.BLUE_DYE)
				.pattern("YXY")
				.pattern("Z Z")
				.unlockedBy("has_leather_leggings", has(Items.LEATHER_LEGGINGS))
				.save(output);
		shaped(RecipeCategory.COMBAT, OSHAItems.OSHA_BOOTS)
				.define('X', Items.IRON_BOOTS)
				.define('Y', Items.IRON_INGOT)
				.define('Z', Items.ORANGE_DYE)
				.pattern("YYY")
				.pattern("ZXZ")
				.unlockedBy("has_iron_boots", has(Items.IRON_BOOTS))
				.save(output);
		shaped(RecipeCategory.DECORATIONS, OSHAItems.OSHA_COMPLIANCE_SIGN)
				.define('X', ItemTags.SIGNS)
				.define('Y', Items.IRON_NUGGET)
				.pattern("YYY")
				.pattern("YXY")
				.pattern("YYY")
				.unlockedBy("has_sign", has(ItemTags.SIGNS))
				.save(output);
	}

	static ShapedRecipeBuilder shaped(RecipeCategory recipeCategory, Item item) {
		return ShapedRecipeBuilder.shaped(recipeCategory, item);
	}

	static Criterion<InventoryChangeTrigger.TriggerInstance> has(Item item) {
		return InventoryChangeTrigger.TriggerInstance.hasItems(item);
	}

	static Criterion<InventoryChangeTrigger.TriggerInstance> has(TagKey<Item> items) {
		return InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items).build());
	}
}