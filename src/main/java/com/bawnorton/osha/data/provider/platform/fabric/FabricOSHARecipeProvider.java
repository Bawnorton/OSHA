//? if fabric {
package com.bawnorton.osha.data.provider.platform.fabric;

import com.bawnorton.osha.data.provider.OSHARecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class FabricOSHARecipeProvider extends FabricRecipeProvider implements OSHARecipeProvider {
	public FabricOSHARecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	public void buildRecipes(RecipeOutput exporter) {
		OSHARecipeProvider.super.buildRecipes(exporter);
	}

	@Override
	public @NotNull String getName() {
		return "OSHA Recipe Provider";
	}
}
//?}