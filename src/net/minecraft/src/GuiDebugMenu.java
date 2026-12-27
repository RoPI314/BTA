package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public class GuiDebugMenu extends GuiScreen {
	private static final int CELL = 18;
	private static final int OUTPUT_LINES = 8;
	private static final int SEARCH_Y = 104;
	private static final int GRID_Y = 122;
	private static RenderItem itemRenderer = new RenderItem();

	// static, so they survive closing the menu
	private static final List<String> output = new ArrayList<String>();
	private static final List<String> history = new ArrayList<String>();

	private final List<Item> matches = new ArrayList<Item>();
	private String command = "";
	private String search = "";
	private boolean searching = false;
	private int historyIndex;
	private int scrollRow = 0;
	private int ticks = 0;

	public void initGui() {
		Keyboard.enableRepeatEvents(true);
		this.historyIndex = history.size();
		this.updateMatches();
	}

	public void onGuiClosed() {
		Keyboard.enableRepeatEvents(false);
	}

	public void updateScreen() {
		++this.ticks;
	}

	private void updateMatches() {
		this.matches.clear();
		String query = this.search.toLowerCase();
		for(Item item : Item.itemsList) {
			if(item == null) continue;
			String text = item.shiftedIndex + " " + item.getDisplayName() + " " + DebugCommands.internalName(item);
			if(item.tags != null) text += " " + item.tags;
			if(text.toLowerCase().indexOf(query) >= 0) this.matches.add(item);
		}
	}

	private int columns() {
		return Math.max(1, (this.width - 16) / CELL);
	}

	private int rows() {
		return Math.max(1, (this.height - GRID_Y - 4) / CELL);
	}

	private void scroll(int amount) {
		int maxRow = Math.max(0, (this.matches.size() + this.columns() - 1) / this.columns() - this.rows());
		this.scrollRow = Math.max(0, Math.min(maxRow, this.scrollRow + amount));
	}

	private Item itemAt(int mouseX, int mouseY) {
		int left = (this.width - this.columns() * CELL) / 2;
		if(mouseX < left || mouseY < GRID_Y) return null;

		int column = (mouseX - left) / CELL;
		int row = (mouseY - GRID_Y) / CELL;
		if(column >= this.columns() || row >= this.rows()) return null;

		int index = (row + this.scrollRow) * this.columns() + column;
		return index < this.matches.size() ? this.matches.get(index) : null;
	}

	protected void keyTyped(char character, int keyCode) {
		// the bound key also closes the menu, unless it types a character
		if(keyCode == Keyboard.KEY_ESCAPE || (keyCode == this.mc.options.keyBindDebug.keyCode && character < 32)) {
			this.mc.displayGuiScreen((GuiScreen)null);
		} else if(keyCode == Keyboard.KEY_RETURN && !this.searching) {
			this.runCommand();
		} else if(keyCode == Keyboard.KEY_TAB) {
			this.searching = !this.searching;
		} else if(keyCode == Keyboard.KEY_UP && !this.searching) {
			this.showHistory(this.historyIndex - 1);
		} else if(keyCode == Keyboard.KEY_DOWN && !this.searching) {
			this.showHistory(this.historyIndex + 1);
		} else {
			String text = this.searching ? this.search : this.command;
			if(keyCode == Keyboard.KEY_BACK) {
				if(text.length() > 0) text = text.substring(0, text.length() - 1);
			} else if(character >= 32 && character != 127 && text.length() < 100) {
				text += character;
			}

			if(!this.searching) {
				this.command = text;
			} else if(!text.equals(this.search)) {
				this.search = text;
				this.scrollRow = 0;
				this.updateMatches();
			}
		}
	}

	private void showHistory(int index) {
		if(index < 0 || index > history.size()) return;
		this.historyIndex = index;
		this.command = index == history.size() ? "" : history.get(index);
	}

	private void runCommand() {
		String line = this.command.trim();
		if(line.length() == 0) return;

		history.add(line);
		this.historyIndex = history.size();
		this.command = "";

		print("> " + line);
		for(String part : DebugCommands.execute(this.mc, line).split("\n")) print(part);
	}

	private static void print(String line) {
		output.add(line);
		while(output.size() > OUTPUT_LINES) output.remove(0);
	}

	protected void mouseClicked(int mouseX, int mouseY, int button) {
		if(mouseY >= 6 && mouseY < 20) this.searching = false;
		if(mouseY >= SEARCH_Y && mouseY < SEARCH_Y + 14) this.searching = true;

		Item item = this.itemAt(mouseX, mouseY);
		if(item != null && (button == 0 || button == 1)) {
			if(!this.mc.theWorld.cheatsEnabled) {
				print("Cheats are disabled in this world");
				return;
			}

			int given = DebugCommands.give(this.mc, item, button == 0 ? 1 : item.getItemStackLimit());
			print("Gave " + given + " x " + item.getDisplayName());
		}
	}

	public void handleMouseInput() {
		super.handleMouseInput();
		int wheel = Mouse.getEventDWheel();
		if(wheel != 0) this.scroll(wheel > 0 ? -1 : 1);
	}

	private void drawField(int y, String label, String text, boolean focused) {
		this.drawRect(8, y, this.width - 8, y + 14, Integer.MIN_VALUE);
		String cursor = focused && this.ticks / 6 % 2 == 0 ? "_" : "";
		this.drawString(this.fontRenderer, label + text + cursor, 12, y + 3, focused ? 0xFFFFFF : 0xA0A0A0);
	}

	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		this.drawDefaultBackground();
		this.scroll(0); // keep in range after a resize

		this.drawField(6, "> ", this.command, !this.searching);
		for(int i = 0; i < output.size(); ++i) {
			this.drawString(this.fontRenderer, output.get(i), 12, 23 + i * 10, 0xE0E0E0);
		}
		this.drawField(SEARCH_Y, "Search: ", this.search, this.searching);

		GL11.glPushMatrix();
		GL11.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
		RenderHelper.enableStandardItemLighting();
		GL11.glPopMatrix();
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glEnable(GL12.GL_RESCALE_NORMAL);

		int columns = this.columns();
		int left = (this.width - columns * CELL) / 2;
		int first = this.scrollRow * columns;
		for(int i = first; i < this.matches.size() && i < first + columns * this.rows(); ++i) {
			ItemStack stack = new ItemStack(this.matches.get(i).shiftedIndex, 1);
			int x = left + (i - first) % columns * CELL + 1;
			int y = GRID_Y + (i - first) / columns * CELL + 1;
			itemRenderer.renderItemIntoGUI(this.fontRenderer, this.mc.renderEngine, stack, x, y);
		}

		GL11.glDisable(GL12.GL_RESCALE_NORMAL);
		RenderHelper.disableStandardItemLighting();
		GL11.glDisable(GL11.GL_LIGHTING);
		GL11.glDisable(GL11.GL_DEPTH_TEST);

		Item hovered = this.itemAt(mouseX, mouseY);
		if(hovered != null) this.drawTooltip(hovered, mouseX, mouseY);

		GL11.glEnable(GL11.GL_DEPTH_TEST);
	}

	private void drawTooltip(Item item, int mouseX, int mouseY) {
		List<String> lines = new ArrayList<String>();
		lines.add(item.getDisplayName());
		lines.add("ID: " + item.shiftedIndex);
		lines.add("Name: " + DebugCommands.internalName(item));
		if(item.tags == null || item.tags.isEmpty()) {
			lines.add("Tags: none");
		} else {
			lines.add("Tags:");
			for(String tag : item.tags) lines.add("  " + tag);
		}

		int textWidth = 0;
		for(String line : lines) textWidth = Math.max(textWidth, this.fontRenderer.getStringWidth(line));
		int textHeight = lines.size() * 10;

		int x = mouseX + 12;
		int y = mouseY - 12;
		if(x + textWidth + 3 > this.width) x = mouseX - 12 - textWidth;
		if(y + textHeight + 3 > this.height) y = this.height - textHeight - 3;

		this.drawGradientRect(x - 3, y - 3, x + textWidth + 3, y + textHeight + 1, -268435456, -268435456);
		for(int i = 0; i < lines.size(); ++i) {
			this.fontRenderer.drawStringWithShadow(lines.get(i), x, y + i * 10, i == 0 ? 0xFFFFFF : 0xA0A0A0);
		}
	}
}
