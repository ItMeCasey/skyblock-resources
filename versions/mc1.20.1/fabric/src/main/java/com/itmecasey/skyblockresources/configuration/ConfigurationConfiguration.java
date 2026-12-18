package com.itmecasey.skyblockresources.configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import net.fabricmc.loader.api.FabricLoader;

/** Common configuration persisted at {@code config/skyblock_resources.toml} on Fabric. */
public class ConfigurationConfiguration {
	private static final String TICKS_COMMENT = "Ticks between item generation";
	private static final String TRANSFER_COMMENT = "Max items pushed to output storage per generation cycle (max 64)";
	private static final String SLOTS_COMMENT = "Internal storage slots, each holding up to 64 items";

	private static final List<ConfigValue<?>> ALL = new ArrayList<>();

	public static final ConfigValue<Double> WOODEN_MAX_TICKS = dbl("wooden", "wooden_max_ticks_per_generation", TICKS_COMMENT, 40.0);
	public static final ConfigValue<Double> WOODEN_MAX_TRANSFER = dbl("wooden", "wooden_item_transfer_per_generation", TRANSFER_COMMENT, 2.0);
	public static final ConfigValue<Integer> WOODEN_SLOTS = integer("wooden", "wooden_storage_slots", SLOTS_COMMENT, 4, 1, 256);

	public static final ConfigValue<Double> STONE_MAX_TICKS = dbl("stone", "stone_max_ticks_per_generation", TICKS_COMMENT, 40.0);
	public static final ConfigValue<Double> STONE_MAX_TRANSFER = dbl("stone", "stone_item_transfer_per_generation", TRANSFER_COMMENT, 4.0);
	public static final ConfigValue<Integer> STONE_SLOTS = integer("stone", "stone_storage_slots", SLOTS_COMMENT, 8, 1, 256);

	public static final ConfigValue<Double> IRON_MAX_TICKS = dbl("iron", "iron_max_ticks_per_generation", TICKS_COMMENT, 20.0);
	public static final ConfigValue<Double> IRON_MAX_TRANSFER = dbl("iron", "iron_item_transfer_per_generation", TRANSFER_COMMENT, 4.0);
	public static final ConfigValue<Integer> IRON_SLOTS = integer("iron", "iron_storage_slots", SLOTS_COMMENT, 16, 1, 256);

	public static final ConfigValue<Double> DIAMOND_MAX_TICKS = dbl("diamond", "diamond_max_ticks_per_generation", TICKS_COMMENT, 10.0);
	public static final ConfigValue<Double> DIAMOND_MAX_TRANSFER = dbl("diamond", "diamond_item_transfer_per_generation", TRANSFER_COMMENT, 16.0);
	public static final ConfigValue<Integer> DIAMOND_SLOTS = integer("diamond", "diamond_storage_slots", SLOTS_COMMENT, 32, 1, 256);

	public static final ConfigValue<Double> NETHERITE_MAX_TICKS = dbl("netherite", "netherite_max_ticks_per_generation", TICKS_COMMENT, 10.0);
	public static final ConfigValue<Double> NETHERITE_MAX_TRANSFER = dbl("netherite", "netherite_item_transfer_per_generation", TRANSFER_COMMENT, 32.0);
	public static final ConfigValue<Integer> NETHERITE_SLOTS = integer("netherite", "netherite_storage_slots", SLOTS_COMMENT, 64, 1, 256);

	public static final ConfigValue<Double> WOODEN_TREE_MAX_TICKS = dbl("wooden_tree_generator", "wooden_tree_max_ticks_per_generation", TICKS_COMMENT, 1400.0);
	public static final ConfigValue<Double> WOODEN_TREE_MAX_TRANSFER = dbl("wooden_tree_generator", "wooden_tree_item_transfer_per_generation", TRANSFER_COMMENT, 4.0);
	public static final ConfigValue<Integer> WOODEN_TREE_SLOTS = integer("wooden_tree_generator", "wooden_tree_storage_slots", SLOTS_COMMENT, 8, 1, 256);

	public static final ConfigValue<Double> STONE_TREE_MAX_TICKS = dbl("stone_tree_generator", "stone_tree_max_ticks_per_generation", TICKS_COMMENT, 1000.0);
	public static final ConfigValue<Double> STONE_TREE_MAX_TRANSFER = dbl("stone_tree_generator", "stone_tree_item_transfer_per_generation", TRANSFER_COMMENT, 8.0);
	public static final ConfigValue<Integer> STONE_TREE_SLOTS = integer("stone_tree_generator", "stone_tree_storage_slots", SLOTS_COMMENT, 8, 1, 256);

	public static final ConfigValue<Double> IRON_TREE_MAX_TICKS = dbl("iron_tree_generator", "iron_tree_max_ticks_per_generation", TICKS_COMMENT, 800.0);
	public static final ConfigValue<Double> IRON_TREE_MAX_TRANSFER = dbl("iron_tree_generator", "iron_tree_item_transfer_per_generation", TRANSFER_COMMENT, 16.0);
	public static final ConfigValue<Integer> IRON_TREE_SLOTS = integer("iron_tree_generator", "iron_tree_storage_slots", SLOTS_COMMENT, 16, 1, 256);

	public static final ConfigValue<Double> DIAMOND_TREE_MAX_TICKS = dbl("diamond_tree_generator", "diamond_tree_max_ticks_per_generation", TICKS_COMMENT, 400.0);
	public static final ConfigValue<Double> DIAMOND_TREE_MAX_TRANSFER = dbl("diamond_tree_generator", "diamond_tree_item_transfer_per_generation", TRANSFER_COMMENT, 32.0);
	public static final ConfigValue<Integer> DIAMOND_TREE_SLOTS = integer("diamond_tree_generator", "diamond_tree_storage_slots", SLOTS_COMMENT, 32, 1, 256);

	public static final ConfigValue<Double> NETHERITE_TREE_MAX_TICKS = dbl("netherite_tree_generator", "netherite_tree_max_ticks_per_generation", TICKS_COMMENT, 200.0);
	public static final ConfigValue<Double> NETHERITE_TREE_MAX_TRANSFER = dbl("netherite_tree_generator", "netherite_tree_item_transfer_per_generation", TRANSFER_COMMENT, 64.0);
	public static final ConfigValue<Integer> NETHERITE_TREE_SLOTS = integer("netherite_tree_generator", "netherite_tree_storage_slots", SLOTS_COMMENT, 64, 1, 256);

	public static final ConfigValue<Double> WOODEN_CROP_MAX_TICKS = dbl("wooden_crop_generator", "wooden_crop_max_ticks_per_generation", TICKS_COMMENT, 1400.0);
	public static final ConfigValue<Double> WOODEN_CROP_MAX_TRANSFER = dbl("wooden_crop_generator", "wooden_crop_item_transfer_per_generation", TRANSFER_COMMENT, 4.0);
	public static final ConfigValue<Integer> WOODEN_CROP_SLOTS = integer("wooden_crop_generator", "wooden_crop_storage_slots", SLOTS_COMMENT, 8, 1, 256);

	public static final ConfigValue<Double> STONE_CROP_MAX_TICKS = dbl("stone_crop_generator", "stone_crop_max_ticks_per_generation", TICKS_COMMENT, 1000.0);
	public static final ConfigValue<Double> STONE_CROP_MAX_TRANSFER = dbl("stone_crop_generator", "stone_crop_item_transfer_per_generation", TRANSFER_COMMENT, 8.0);
	public static final ConfigValue<Integer> STONE_CROP_SLOTS = integer("stone_crop_generator", "stone_crop_storage_slots", SLOTS_COMMENT, 8, 1, 256);

	public static final ConfigValue<Double> IRON_CROP_MAX_TICKS = dbl("iron_crop_generator", "iron_crop_max_ticks_per_generation", TICKS_COMMENT, 800.0);
	public static final ConfigValue<Double> IRON_CROP_MAX_TRANSFER = dbl("iron_crop_generator", "iron_crop_item_transfer_per_generation", TRANSFER_COMMENT, 16.0);
	public static final ConfigValue<Integer> IRON_CROP_SLOTS = integer("iron_crop_generator", "iron_crop_storage_slots", SLOTS_COMMENT, 16, 1, 256);

	public static final ConfigValue<Double> DIAMOND_CROP_MAX_TICKS = dbl("diamond_crop_generator", "diamond_crop_max_ticks_per_generation", TICKS_COMMENT, 400.0);
	public static final ConfigValue<Double> DIAMOND_CROP_MAX_TRANSFER = dbl("diamond_crop_generator", "diamond_crop_item_transfer_per_generation", TRANSFER_COMMENT, 32.0);
	public static final ConfigValue<Integer> DIAMOND_CROP_SLOTS = integer("diamond_crop_generator", "diamond_crop_storage_slots", SLOTS_COMMENT, 32, 1, 256);

	public static final ConfigValue<Double> NETHERITE_CROP_MAX_TICKS = dbl("netherite_crop_generator", "netherite_crop_max_ticks_per_generation", TICKS_COMMENT, 200.0);
	public static final ConfigValue<Double> NETHERITE_CROP_MAX_TRANSFER = dbl("netherite_crop_generator", "netherite_crop_item_transfer_per_generation", TRANSFER_COMMENT, 64.0);
	public static final ConfigValue<Integer> NETHERITE_CROP_SLOTS = integer("netherite_crop_generator", "netherite_crop_storage_slots", SLOTS_COMMENT, 64, 1, 256);

	public static final class ConfigValue<T> {
		final String section;
		final String key;
		final String comment;
		final T defaultValue;
		final boolean isInt;
		final int min;
		final int max;
		private volatile T value;

		private ConfigValue(String section, String key, String comment, T defaultValue, boolean isInt, int min, int max) {
			this.section = section;
			this.key = key;
			this.comment = comment;
			this.defaultValue = defaultValue;
			this.value = defaultValue;
			this.isInt = isInt;
			this.min = min;
			this.max = max;
		}

		public T get() {
			return value;
		}

		void setRaw(String raw) {
			try {
				if (isInt) {
					int parsed = Integer.parseInt(raw.trim());
					parsed = Math.max(min, Math.min(max, parsed));
					@SuppressWarnings("unchecked")
					T cast = (T) Integer.valueOf(parsed);
					this.value = cast;
				} else {
					double parsed = Double.parseDouble(raw.trim());
					@SuppressWarnings("unchecked")
					T cast = (T) Double.valueOf(parsed);
					this.value = cast;
				}
			} catch (NumberFormatException ignored) {
				this.value = defaultValue;
			}
		}
	}

	private static ConfigValue<Double> dbl(String section, String key, String comment, double def) {
		ConfigValue<Double> cv = new ConfigValue<>(section, key, comment, def, false, 0, 0);
		ALL.add(cv);
		return cv;
	}

	private static ConfigValue<Integer> integer(String section, String key, String comment, int def, int min, int max) {
		ConfigValue<Integer> cv = new ConfigValue<>(section, key, comment, def, true, min, max);
		ALL.add(cv);
		return cv;
	}

	public static void load() {
		Path path = FabricLoader.getInstance().getConfigDir().resolve("skyblock_resources.toml");
		Map<String, String> parsed = new LinkedHashMap<>();
		if (Files.isRegularFile(path)) {
			try {
				String section = "";
				for (String raw : Files.readAllLines(path)) {
					String line = raw.strip();
					if (line.isEmpty() || line.startsWith("#"))
						continue;
					if (line.startsWith("[") && line.endsWith("]")) {
						section = line.substring(1, line.length() - 1).strip() + ".";
						continue;
					}
					int eq = line.indexOf('=');
					if (eq < 0)
						continue;
					String val = line.substring(eq + 1).strip();
					int hash = val.indexOf('#');
					if (hash >= 0)
						val = val.substring(0, hash).strip();
					parsed.put(section + line.substring(0, eq).strip(), val);
				}
			} catch (IOException ignored) {
			}
		}
		boolean missing = !Files.isRegularFile(path);
		for (ConfigValue<?> cv : ALL) {
			String raw = parsed.get(cv.section + "." + cv.key);
			if (raw != null) {
				cv.setRaw(raw);
			} else {
				missing = true;
			}
		}
		if (missing) {
			Map<String, StringBuilder> sections = new LinkedHashMap<>();
			for (ConfigValue<?> cv : ALL) {
				StringBuilder sb = sections.computeIfAbsent(cv.section, k -> new StringBuilder());
				sb.append("# ").append(cv.comment).append('\n');
				sb.append(cv.key).append(" = ").append(cv.get()).append('\n');
			}
			StringBuilder out = new StringBuilder();
			sections.forEach((sec, sb) -> out.append('[').append(sec).append("]\n").append(sb).append('\n'));
			try {
				Files.createDirectories(path.getParent());
				Files.writeString(path, out.toString());
			} catch (IOException ignored) {
			}
		}
	}
}
