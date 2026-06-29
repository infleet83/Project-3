package name.modid;

import name.modid.Block.ModBlocks;
import name.modid.Items.ModItems;
import net.fabricmc.api.ModInitializer;
import name.modid.CreativeModeTab.ModCreativeModeTabs;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Project3 implements ModInitializer {
	public static final String MOD_ID = "project3";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModCreativeModeTabs.registerModCreativeModeTabs();

		ModBlocks.registerModBlocks();

		ModItems.registerModItems();
	}
}