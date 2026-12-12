package com.serilum.randommobeffects.config;

import com.serilum.collective.config.DuskConfig;
import com.serilum.randommobeffects.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<String, List<String>>();

	@Entry(min = 1, max = 50) public static int potionEffectLevel = 1;
	@Entry public static boolean hideEffectParticles = false;
	@Entry public static boolean disableCreepers = true;
	@Entry(registry = "mob_effect") public static String effectBlacklist = "minecraft:instant_health,minecraft:instant_damage,minecraft:invisibility,minecraft:wither,minecraft:glowing,minecraft:levitation,minecraft:bad_omen,minecraft:hero_of_the_village,minecells:protected";

	public static void initConfig() {
		configMetaData.put("potionEffectLevel", Arrays.asList(
			"The default level of the effects the mod applies, by default 1."
		));
		configMetaData.put("hideEffectParticles", Arrays.asList(
			"When enabled, hides the particles from the mobs with an effect."
		));
		configMetaData.put("disableCreepers", Arrays.asList(
			"Creepers can create infinite lingering potion effects which is probably not what you want. When enabled, the mod doesn't give creepers a random effect."
		));
		configMetaData.put("effectBlacklist", Arrays.asList(
			"A comma separated list of effect ids that mobs never get. Use * as a wildcard."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}