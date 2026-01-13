package com.bawnorton.osha.platform;

import com.bawnorton.osha.OSHA;

//? if fabric {
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ModInitializer;

@Entrypoint
public class OSHAEntrypoint implements ModInitializer {
	@Override
	public void onInitialize() {
		OSHA.init();
	}
}
//?} else {
/*import net.neoforged.fml.common.Mod;

@Mod(OSHA.MOD_ID)
public class OSHAEntrypoint {
    public OSHAEntrypoint() {
        OSHA.init();
    }
}
*///?}
