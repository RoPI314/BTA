package net.minecraft.src;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;

/** Parser and registry for the debug menu's command line. */
public class DebugCommands {
	public abstract static class Command {
		public final String name;
		public final String usage;

		protected Command(String name, String usage) {
			this.name = name;
			this.usage = usage;
		}

		/** Returns the text to print. Throw IllegalArgumentException for bad input. */
		public abstract String run(Minecraft mc, String[] args);
	}

	private static final Map<String, Command> commands = new LinkedHashMap<String, Command>();

	public static void register(Command command) {
		commands.put(command.name, command);
	}

	public static String execute(Minecraft mc, String line) {
		List<String> tokens = tokenize(line);
		if(tokens.isEmpty()) return "";

		Command command = commands.get(tokens.get(0).toLowerCase());
		if(command == null) return "Unknown command: " + tokens.get(0) + " (try help)";

		if(!mc.theWorld.cheatsEnabled && !command.name.equals("help")) return "Cheats are disabled in this world";

		tokens.remove(0);
		try {
			return command.run(mc, tokens.toArray(new String[tokens.size()]));
		} catch(IllegalArgumentException e) { // includes NumberFormatException
			return "Error: " + e.getMessage() + " | Usage: " + command.usage;
		}
	}

	/** Splits on whitespace, keeping "quoted text" together. A leading / is optional. */
	private static List<String> tokenize(String line) {
		line = line.trim();
		if(line.startsWith("/")) line = line.substring(1);

		List<String> tokens = new ArrayList<String>();
		StringBuilder current = new StringBuilder();
		boolean quoted = false;
		for(int i = 0; i < line.length(); ++i) {
			char c = line.charAt(i);
			if(c == '"') {
				quoted = !quoted;
			} else if(!quoted && Character.isWhitespace(c)) {
				if(current.length() > 0) tokens.add(current.toString());
				current.setLength(0);
			} else {
				current.append(c);
			}
		}

		if(current.length() > 0) tokens.add(current.toString());
		return tokens;
	}

	/** "tile.name" for blocks, "item.name" for items, or null if unnamed. */
	public static String internalName(Item item) {
		if(item.shiftedIndex < 256 && Block.blocksList[item.shiftedIndex] != null) {
			String name = Block.blocksList[item.shiftedIndex].getBlockName();
			return name == null ? null : "tile." + name;
		}

		return item.getItemName() == null ? null : "item." + item.getItemName();
	}

	private static Item findItem(String query) {
		if(query.matches("\\d+")) {
			int id = Integer.parseInt(query);
			if(id > 0 && id < Item.itemsList.length && Item.itemsList[id] != null) return Item.itemsList[id];
		} else {
			// items first, then blocks; "tile.x" or "item.x" picks one explicitly
			for(int i = Item.itemsList.length - 1; i >= 0; --i) {
				Item item = Item.itemsList[i];
				if(item == null) continue;
				String name = internalName(item);
				if(name != null && (name.equalsIgnoreCase(query) || name.substring(5).equalsIgnoreCase(query))) return item;
			}
		}

		throw new IllegalArgumentException("no item or block called " + query);
	}

	/** Adds items to the inventory and returns how many fit. */
	public static int give(Minecraft mc, Item item, int count) {
		int given = 0;
		while(given < count) {
			int size = Math.min(count - given, item.getItemStackLimit());
			ItemStack stack = new ItemStack(item.shiftedIndex, size);
			boolean added = mc.thePlayer.inventory.addItemStackToInventory(stack);
			if(!added) return given + size - stack.stackSize;
			given += size;
		}

		return given;
	}

	private static void requireArgs(String[] args, int min, int max) {
		if(args.length < min || args.length > max) throw new IllegalArgumentException("wrong number of arguments");
	}

	/** A number, or ~ / ~5 relative to the current value. */
	private static double coordinate(String arg, double current) {
		double value;
		if(arg.startsWith("~")) {
			value = current + (arg.length() == 1 ? 0.0D : Double.parseDouble(arg.substring(1)));
		} else {
			value = Double.parseDouble(arg);
		}

		if(Double.isNaN(value) || Math.abs(value) > 3.0E7D) throw new IllegalArgumentException("coordinate out of range");
		return value;
	}

	static {
		register(new Command("help", "help") {
			public String run(Minecraft mc, String[] args) {
				StringBuilder out = new StringBuilder();
				for(Command c : commands.values()) {
					if(out.length() > 0) out.append('\n');
					out.append(c.usage);
				}

				return out.toString();
			}
		});
		register(new Command("give", "give <id or name> [count]") {
			public String run(Minecraft mc, String[] args) {
				requireArgs(args, 1, 2);
				Item item = findItem(args[0]);
				int count = args.length > 1 ? Integer.parseInt(args[1]) : 1;
				if(count < 1 || count > 2304) throw new IllegalArgumentException("count must be 1 to 2304");
				return "Gave " + give(mc, item, count) + " x " + item.getDisplayName();
			}
		});
		register(new Command("clear", "clear") {
			public String run(Minecraft mc, String[] args) {
				requireArgs(args, 0, 0);
				InventoryPlayer inventory = mc.thePlayer.inventory;
				for(int i = 0; i < inventory.mainInventory.length; ++i) inventory.mainInventory[i] = null;
				for(int i = 0; i < inventory.armorInventory.length; ++i) inventory.armorInventory[i] = null;
				for(int i = 0; i < inventory.craftingInventory.length; ++i) inventory.craftingInventory[i] = null;
				inventory.draggedItemStack = null;
				mc.playerController.resetBlockRemoving();
				return "Inventory cleared";
			}
		});
		register(new Command("heal", "heal") {
			public String run(Minecraft mc, String[] args) {
				requireArgs(args, 0, 0);
				mc.thePlayer.heal(20);
				mc.thePlayer.fire = 0;
				mc.thePlayer.air = 300;
				return "Healed";
			}
		});
		register(new Command("kill", "kill") {
			public String run(Minecraft mc, String[] args) {
				requireArgs(args, 0, 0);
				mc.thePlayer.kill();
				return "Killed. Close the menu to respawn.";
			}
		});
		register(new Command("time", "time <ticks|day|noon|night|midnight>") {
			public String run(Minecraft mc, String[] args) {
				requireArgs(args, 1, 1);
				long dayStart = mc.theWorld.worldTime / 24000L * 24000L;
				long time;
				if(args[0].equalsIgnoreCase("day")) time = dayStart + 1000L;
				else if(args[0].equalsIgnoreCase("noon")) time = dayStart + 6000L;
				else if(args[0].equalsIgnoreCase("night")) time = dayStart + 13000L;
				else if(args[0].equalsIgnoreCase("midnight")) time = dayStart + 18000L;
				else time = Long.parseLong(args[0]);

				if(time < 0L) throw new IllegalArgumentException("time can't be negative");
				mc.theWorld.setWorldTime(time);
				return "Time set to " + time;
			}
		});
		register(new Command("tp", "tp <x> <y> <z>") {
			public String run(Minecraft mc, String[] args) {
				requireArgs(args, 3, 3);
				EntityPlayer player = mc.thePlayer;
				double x = coordinate(args[0], player.posX);
				double y = coordinate(args[1], player.boundingBox.minY); // feet
				double z = coordinate(args[2], player.posZ);
				player.setLocationAndAngles(x, y, z, player.rotationYaw, player.rotationPitch);
				player.motionX = player.motionY = player.motionZ = 0.0D;
				player.fallDistance = 0.0F;
				return "Teleported to " + x + " " + y + " " + z;
			}
		});
	}
}
