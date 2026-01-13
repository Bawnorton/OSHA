package com.bawnorton.osha.platform;

import com.bawnorton.osha.client.OSHAClient;

//? if fabric {
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ClientModInitializer;

@Entrypoint
public class OSHAClientEntrypoint implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		OSHAClient.init();
	}
}
//?} else {
/*import com.bawnorton.osha.OSHA;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = OSHA.MOD_ID, dist = Dist.CLIENT)
public class OSHAClientEntrypoint {
    public OSHAClientEntrypoint() {
        OSHAClient.init();
    }
}
*///?}