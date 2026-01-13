package com.bawnorton.osha.item.armour;

import com.bawnorton.osha.OSHA;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class OSHAArmourMaterials {
	public static final Holder<ArmorMaterial> OSHA_MATERIAL = register(
			"osha",
			Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
				map.put(ArmorItem.Type.HELMET, 6);
				map.put(ArmorItem.Type.CHESTPLATE, 2);
				map.put(ArmorItem.Type.LEGGINGS, 2);
				map.put(ArmorItem.Type.BOOTS, 5);
			}),
			1,
			SoundEvents.ARMOR_EQUIP_LEATHER,
			0f,
			0f,
			() -> Ingredient.of(Items.LEATHER)
	);

	private static Holder<ArmorMaterial> register(
			String name,
			EnumMap<ArmorItem.Type, Integer> defense,
			int enchantmentValue,
			Holder<SoundEvent> equipSound,
			float toughness,
			float knockbackResistance,
			Supplier<Ingredient> repairIngridient
	) {
		EnumMap<ArmorItem.Type, Integer> enummap = new EnumMap<>(ArmorItem.Type.class);

		for (ArmorItem.Type armoritem$type : ArmorItem.Type.values()) {
			enummap.put(armoritem$type, defense.get(armoritem$type));
		}

		List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(OSHA.rl(name)));
		return Registry.registerForHolder(
				BuiltInRegistries.ARMOR_MATERIAL,
				OSHA.rl(name),
				new ArmorMaterial(enummap, enchantmentValue, equipSound, repairIngridient, layers, toughness, knockbackResistance)
		);
	}

	public static void init() {
		// no-op
	}
}
