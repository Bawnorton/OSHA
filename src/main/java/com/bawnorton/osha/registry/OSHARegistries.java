package com.bawnorton.osha.registry;

import com.bawnorton.osha.item.OSHAItems;
import com.bawnorton.osha.item.armour.OSHAArmourMaterials;

public class OSHARegistries {
	public static void createContent() {
		OSHAArmourMaterials.init();
		OSHAItems.init();
	}
}
