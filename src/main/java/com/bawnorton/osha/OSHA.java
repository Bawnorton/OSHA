package com.bawnorton.osha;

import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OSHA {
	public static final String MOD_ID = "osha";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static void init() {
	}

	public static ResourceLocation rl(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
