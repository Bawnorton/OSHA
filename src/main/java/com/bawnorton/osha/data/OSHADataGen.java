package com.bawnorton.osha.data;

//? if fabric {

import com.bawnorton.osha.data.provider.platform.fabric.FabricOSHARecipeProvider;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.DetectedVersion;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;

import java.util.Optional;

@Entrypoint("fabric-datagen")
public final class OSHADataGen implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack mainPack = fabricDataGenerator.createPack();
		mainPack.addProvider((FabricDataGenerator.Pack.Factory<PackMetadataGenerator>) output -> new PackMetadataGenerator(output)
				.add(
						PackMetadataSection.TYPE,
						new PackMetadataSection(
								Component.literal("${mod_description}"),
								DetectedVersion.BUILT_IN.getPackVersion(PackType.SERVER_DATA),
								Optional.empty()
						)
				)
		);
		mainPack.addProvider(FabricOSHARecipeProvider::new);
	}
}
//?} else {
/*import com.bawnorton.osha.OSHA;
import com.bawnorton.osha.data.provider.platform.neoforge.NeoOSHARecipeProvider;
import net.minecraft.DetectedVersion;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = OSHA.MOD_ID)
public final class OSHADataGen {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
		DataGenerator gen = event.getGenerator();
		PackOutput mainPack = gen.getPackOutput();
		gen.addProvider(true, new PackMetadataGenerator(mainPack)
				.add(
						PackMetadataSection.TYPE,
						new PackMetadataSection(
								Component.literal("${mod_description}"),
								DetectedVersion.BUILT_IN.getPackVersion(PackType.SERVER_DATA),
								java.util.Optional.empty()
						)
				)
		);
		gen.addProvider(true, new NeoOSHARecipeProvider(mainPack, event.getLookupProvider()));
	}
}
*///?}