package com.bawnorton.osha.item;

import com.bawnorton.osha.OSHA;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SignItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class OSHAComplianceSignItem extends SignItem {
	public OSHAComplianceSignItem(Properties properties, Block standingBlock, Block wallBlock) {
		super(properties, standingBlock, wallBlock);
	}

	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
		OSHA.oshaItemTick(entity, stack);
	}
}
