package daily.bible;

import daily.bible.init.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Dailybible implements ModInitializer {

	public static final String MOD_ID = "dailybible";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Daily Bible Mod Initialized");
		ModItems.registerModItems();
	}
}
