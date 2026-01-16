package com.bawnorton.osha.item;

import com.bawnorton.osha.OSHA;
import com.bawnorton.osha.block.OSHABlocks;
import com.bawnorton.osha.item.armour.OSHAArmourMaterials;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;

public class OSHAItems {
	public static final Item OSHA_HELMET = register(
			"osha_helmet",
			new OSHAArmorItem(
					OSHAArmourMaterials.OSHA_MATERIAL,
					ArmorItem.Type.HELMET,
					new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(45))
			)
	);

	public static final Item OSHA_CHESTPLATE = register(
			"osha_chestplate",
			new OSHAArmorItem(
					OSHAArmourMaterials.OSHA_MATERIAL,
					ArmorItem.Type.CHESTPLATE,
					new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(10))
			)
	);

	public static final Item OSHA_LEGGINGS = register(
			"osha_leggings",
			new OSHAArmorItem(
					OSHAArmourMaterials.OSHA_MATERIAL,
					ArmorItem.Type.LEGGINGS,
					new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(10))
			)
	);

	public static final Item OSHA_BOOTS = register(
			"osha_boots",
			new OSHAArmorItem(
					OSHAArmourMaterials.OSHA_MATERIAL,
					ArmorItem.Type.BOOTS,
					new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(45))
			)
	);

	public static final Item OSHA_COMPLIANCE_SIGN = register(
			"osha_compliance_sign",
			new OSHAComplianceSignItem(
					new Item.Properties(),
					OSHABlocks.OSHA_COMPLIANCE_SIGN,
					OSHABlocks.OSHA_COMPLIANCE_WALL_SIGN
			)
	);

	private static <T extends Item> T register(String name, T item) {
		return Registry.register(BuiltInRegistries.ITEM, OSHA.rl(name), item);
	}

	public static void init() {
		// no-op
	}
}
