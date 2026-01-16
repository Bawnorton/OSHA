package com.bawnorton.osha;

import com.bawnorton.configurable.Configurable;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.UUID;

public class OSHA {
	public static final String MOD_ID = "osha";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	/**
	 * A list of player UUIDs who are considered OSHA Officers.
	 * Non OSHA Officers will not be able to use OSHA items.
	 */
	@Configurable(value = "officers", onSet = "onOfficersSet")
	public static List<String> serialisedOfficerList = List.of();
	private static List<UUID> officers = List.of();

	public static void init() {
	}

	public static void onOfficersSet(List<String> newOfficers, boolean fromSync) {
		officers = newOfficers.stream().map(UUID::fromString).toList();
		LOGGER.info("OSHA Officers: {}", officers);
	}

	public static boolean isOfficer(UUID uuid) {
		return officers.contains(uuid);
	}

	public static void oshaItemTick(Entity entity, ItemStack stack) {
		if (entity instanceof Player player && !OSHA.isOfficer(player.getUUID())) {
			player.drop(stack.copyAndClear(), true);
			player.displayClientMessage(Component.translatable("message.osha.not_officer"), true);
		}
	}

	public static ResourceLocation rl(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
