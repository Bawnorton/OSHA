//? if neoforge {
/*package com.bawnorton.osha.data.provider.platform.neoforge;

import com.bawnorton.osha.data.provider.OSHARecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

import java.util.concurrent.CompletableFuture;

public class NeoOSHARecipeProvider extends RecipeProvider implements OSHARecipeProvider {
	public NeoOSHARecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	public void buildRecipes(RecipeOutput output) {
		OSHARecipeProvider.super.buildRecipes(output);
	}
}
*///?}