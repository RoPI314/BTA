package net.minecraft.src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public abstract class GuiContainer extends GuiScreen {
	private static final int HOTBAR_SIZE = 9;
	private static final int MAX_SHIFT_CRAFTS = 64 * 9;
	private static final int SORT_BUTTON_ID = 1000;
	private static final int SORT_BUTTON_WIDTH = 30;
	private static final int SORT_BUTTON_HEIGHT = 12;
	private static final int SORT_BUTTON_MARGIN = 7;   // distance from the right edge, in line with the slot grid
	private static final int TITLE_TEXT_Y = 6;         // where container titles are drawn
	private static final int FONT_HEIGHT = 8;
	private static final int SLOT_HIGHLIGHT_COLOR = -2130706433;
	private static final int TOOLTIP_BACKGROUND_COLOR = -1073741824;

	private static RenderItem itemRenderer = new RenderItem();
	protected int xSize = 176;
	protected int ySize = 166;
	protected List<SlotInventory> inventorySlots = new ArrayList<SlotInventory>();

	// updated every frame; key presses don't carry a mouse position
	private int lastMouseX;
	private int lastMouseY;

	// ------------------------------------------------------------------
	// Rendering
	// ------------------------------------------------------------------

	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		this.lastMouseX = mouseX;
		this.lastMouseY = mouseY;
		this.drawDefaultBackground();
		int guiLeft = this.getGuiLeft();
		int guiTop = this.getGuiTop();
		this.drawGuiContainerBackgroundLayer(partialTicks);

		GL11.glPushMatrix();
		GL11.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
		RenderHelper.enableStandardItemLighting();
		GL11.glPopMatrix();

		GL11.glPushMatrix();
		GL11.glTranslatef((float)guiLeft, (float)guiTop, 0.0F);
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glEnable(GL12.GL_RESCALE_NORMAL);

		SlotInventory hoveredSlot = null;
		for(SlotInventory slot : this.inventorySlots) {
			this.drawSlotInventory(slot);
			if(slot.getIsMouseOverSlot(mouseX, mouseY)) {
				hoveredSlot = slot;
				this.drawSlotHighlight(slot);
			}
		}

		InventoryPlayer playerInventory = this.mc.thePlayer.inventory;
		ItemStack cursorStack = playerInventory.draggedItemStack;
		if(cursorStack != null) {
			GL11.glTranslatef(0.0F, 0.0F, 32.0F);
			itemRenderer.renderItemIntoGUI(this.fontRenderer, this.mc.renderEngine, cursorStack, mouseX - guiLeft - 8, mouseY - guiTop - 8);
			itemRenderer.renderItemOverlayIntoGUI(this.fontRenderer, this.mc.renderEngine, cursorStack, mouseX - guiLeft - 8, mouseY - guiTop - 8);
		}

		GL11.glDisable(GL12.GL_RESCALE_NORMAL);
		RenderHelper.disableStandardItemLighting();
		GL11.glDisable(GL11.GL_LIGHTING);
		GL11.glDisable(GL11.GL_DEPTH_TEST);
		this.drawGuiContainerForegroundLayer();

		if(cursorStack == null && hoveredSlot != null) {
			this.drawItemTooltip(hoveredSlot.getStack(), mouseX - guiLeft, mouseY - guiTop, guiLeft);
		}

		GL11.glEnable(GL11.GL_LIGHTING);
		GL11.glEnable(GL11.GL_DEPTH_TEST);
		GL11.glPopMatrix();

		// buttons use screen coordinates and are drawn on top of everything else
		GL11.glDisable(GL11.GL_LIGHTING);
		GL11.glDisable(GL11.GL_DEPTH_TEST);
		super.drawScreen(mouseX, mouseY, partialTicks);
		this.drawSortButtonBottomEdge(mouseX, mouseY);
		GL11.glEnable(GL11.GL_LIGHTING);
		GL11.glEnable(GL11.GL_DEPTH_TEST);
	}

	protected void drawGuiContainerForegroundLayer() {
	}

	protected abstract void drawGuiContainerBackgroundLayer(float partialTicks);

	private void drawSlotInventory(SlotInventory slot) {
		ItemStack stack = slot.inventory.getStackInSlot(slot.slotIndex);
		int x = slot.xDisplayPosition;
		int y = slot.yDisplayPosition;

		if(stack == null) {
			int iconIndex = slot.getBackgroundIconIndex();
			if(iconIndex >= 0) {
				GL11.glDisable(GL11.GL_LIGHTING);
				this.mc.renderEngine.bindTexture(this.mc.renderEngine.getTexture("/gui/items.png"));
				this.drawTexturedModalRect(x, y, iconIndex % 16 * 16, iconIndex / 16 * 16, 16, 16);
				GL11.glEnable(GL11.GL_LIGHTING);
				return;
			}
		}

		itemRenderer.renderItemIntoGUI(this.fontRenderer, this.mc.renderEngine, stack, x, y);
		itemRenderer.renderItemOverlayIntoGUI(this.fontRenderer, this.mc.renderEngine, stack, x, y);
	}

	private void drawSlotHighlight(SlotInventory slot) {
		GL11.glDisable(GL11.GL_LIGHTING);
		GL11.glDisable(GL11.GL_DEPTH_TEST);
		int x = slot.xDisplayPosition;
		int y = slot.yDisplayPosition;
		this.drawGradientRect(x, y, x + 16, y + 16, SLOT_HIGHLIGHT_COLOR, SLOT_HIGHLIGHT_COLOR);
		GL11.glEnable(GL11.GL_LIGHTING);
		GL11.glEnable(GL11.GL_DEPTH_TEST);
	}

	/**
	 * Draws the item name next to the cursor. Coordinates are relative to the GUI,
	 * since the matrix is already translated when this is called.
	 */
	private void drawItemTooltip(ItemStack stack, int relativeMouseX, int relativeMouseY, int guiLeft) {
		if(stack == null || stack.getItem() == null) {
			return;
		}

		String name = stack.getItem().getDisplayName();
		if(name == null || name.length() == 0) {
			return;
		}

		int textWidth = this.fontRenderer.getStringWidth(name);
		int tipX = relativeMouseX + 12;
		int tipY = relativeMouseY - 12;

		// flip to the left of the cursor if it would run off the right edge of the screen
		if(tipX + textWidth + 3 > this.width - guiLeft - 3) {
			tipX = relativeMouseX - 12 - textWidth;
		}

		this.drawGradientRect(tipX - 3, tipY - 3, tipX + textWidth + 3, tipY + 8 + 3, TOOLTIP_BACKGROUND_COLOR, TOOLTIP_BACKGROUND_COLOR);
		this.fontRenderer.drawStringWithShadow(name, tipX, tipY, -1);
	}

	private int getGuiLeft() {
		return (this.width - this.xSize) / 2;
	}

	private int getGuiTop() {
		return (this.height - this.ySize) / 2;
	}

	// ------------------------------------------------------------------
	// Mouse handling
	// ------------------------------------------------------------------

	private SlotInventory getSlotAtPosition(int mouseX, int mouseY) {
		for(SlotInventory slot : this.inventorySlots) {
			if(slot.getIsMouseOverSlot(mouseX, mouseY)) {
				return slot;
			}
		}

		return null;
	}

	protected void mouseClicked(int mouseX, int mouseY, int button) {
		if(button != 0 && button != 1) {
			return;
		}

		InventoryPlayer playerInventory = this.mc.thePlayer.inventory;
		SlotInventory slot = this.getSlotAtPosition(mouseX, mouseY);

		if(slot != null) {
			if(playerInventory.draggedItemStack == null && isShiftDown()) {
				this.shiftClickSlot(slot);
			} else {
				this.clickSlot(slot, button, playerInventory);
			}

			slot.onSlotChanged();
		} else {
			if(button == 0) {
				super.mouseClicked(mouseX, mouseY, button);   // buttons (plays the click sound)
			}

			if(playerInventory.draggedItemStack != null) {
				this.clickOutsideSlots(mouseX, mouseY, button, playerInventory);
			}
		}
	}

	/**
	 * Normal click on a slot: pick up, place, merge or swap with the stack on the cursor.
	 */
	private void clickSlot(SlotInventory slot, int button, InventoryPlayer playerInventory) {
		ItemStack slotStack = slot.getStack();
		ItemStack cursorStack = playerInventory.draggedItemStack;
		int stackLimit = slot.inventory.getInventoryStackLimit();

		if(slotStack == null && cursorStack == null) {
			return;
		}

		if(slotStack != null && cursorStack == null) {
			// pick up: left click takes everything, right click takes half
			int amount = button == 0 ? slotStack.stackSize : (slotStack.stackSize + 1) / 2;
			playerInventory.draggedItemStack = slot.inventory.decrStackSize(slot.slotIndex, amount);
			if(slotStack.stackSize == 0) {
				slot.putStack((ItemStack)null);
			}

			slot.onPickupFromSlot();
		} else if(slotStack == null) {
			// place into an empty slot: left click places everything, right click places one
			if(!slot.isItemValid(cursorStack)) {
				return;
			}

			int amount = button == 0 ? cursorStack.stackSize : 1;
			amount = Math.min(amount, stackLimit);

			slot.putStack(cursorStack.splitStack(amount));
			if(cursorStack.stackSize == 0) {
				playerInventory.draggedItemStack = null;
			}
		} else if(slot.isItemValid(cursorStack)) {
			if(!sameItem(slotStack, cursorStack)) {
				// different items: swap
				if(cursorStack.stackSize <= stackLimit) {
					slot.putStack(cursorStack);
					playerInventory.draggedItemStack = slotStack;
				}
			} else {
				// same item: merge the cursor stack into the slot
				int amount = button == 0 ? cursorStack.stackSize : 1;
				amount = Math.min(amount, stackLimit - slotStack.stackSize);
				amount = Math.min(amount, cursorStack.getMaxStackSize() - slotStack.stackSize);
				amount = Math.max(amount, 0);

				cursorStack.splitStack(amount);
				if(cursorStack.stackSize == 0) {
					playerInventory.draggedItemStack = null;
				}

				slotStack.stackSize += amount;
			}
		} else if(sameItem(slotStack, cursorStack) && cursorStack.getMaxStackSize() > 1) {
			// slot doesn't accept the cursor stack (e.g. an output slot): take its contents instead
			int amount = slotStack.stackSize;
			if(amount > 0 && amount + cursorStack.stackSize <= cursorStack.getMaxStackSize()) {
				cursorStack.stackSize += amount;
				slotStack.splitStack(amount);
				if(slotStack.stackSize == 0) {
					slot.putStack((ItemStack)null);
				}

				slot.onPickupFromSlot();
			}
		}
	}

	/**
	 * Click outside every slot: drops the cursor stack if the click is outside the GUI as well.
	 */
	private void clickOutsideSlots(int mouseX, int mouseY, int button, InventoryPlayer playerInventory) {
		int guiLeft = this.getGuiLeft();
		int guiTop = this.getGuiTop();
		boolean insideGui = mouseX >= guiLeft && mouseY >= guiTop && mouseX < guiLeft + this.xSize && mouseY < guiTop + this.ySize;
		if(insideGui) {
			return;
		}

		EntityPlayerSP player = this.mc.thePlayer;
		ItemStack cursorStack = playerInventory.draggedItemStack;

		if(button == 0) {
			player.dropPlayerItem(cursorStack);
			playerInventory.draggedItemStack = null;
		} else {
			player.dropPlayerItem(cursorStack.splitStack(1));
			if(cursorStack.stackSize == 0) {
				playerInventory.draggedItemStack = null;
			}
		}
	}

	protected void mouseMovedOrUp(int mouseX, int mouseY, int button) {
		super.mouseMovedOrUp(mouseX, mouseY, button);
	}

	// ------------------------------------------------------------------
	// Shift-clicking
	// ------------------------------------------------------------------

	/**
	 * Override this in screens that have storage slots (chest, furnace input, dispenser...).
	 * Shift-clicking `stack` in the player's inventory moves it into the slots where this returns true.
	 * Slots that are output-only (crafting result, furnace output) must return false.
	 * If no slot accepts the stack, it falls back to armor slots and then a hotbar/inventory swap.
	 */
	protected boolean isShiftClickTarget(SlotInventory slot, ItemStack stack) {
		return false;
	}

	private static boolean isShiftDown() {
		return Keyboard.isKeyDown(Keyboard.KEY_LSHIFT) || Keyboard.isKeyDown(Keyboard.KEY_RSHIFT);
	}

	private boolean isPlayerMainSlot(SlotInventory slot) {
		InventoryPlayer inventory = this.mc.thePlayer.inventory;
		return slot.inventory == inventory && slot.slotIndex < inventory.mainInventory.length;
	}

	private boolean isPlayerArmorSlot(SlotInventory slot) {
		InventoryPlayer inventory = this.mc.thePlayer.inventory;
		int first = inventory.mainInventory.length;
		return slot.inventory == inventory && slot.slotIndex >= first && slot.slotIndex < first + inventory.armorInventory.length;
	}

	/**
	 * Moves the stack in `source` as far as it will go:
	 *  - from the player's inventory: into storage slots if the screen has any,
	 *    otherwise into a matching armor slot, otherwise between hotbar and main inventory
	 *  - from anywhere else: into the player's inventory (filled from the end, hotbar first)
	 * Output-only slots (ones that refuse their own contents) are ignored.
	 */
	private void shiftClickSlot(SlotInventory source) {
		if(source instanceof SlotCrafting) {
			this.shiftCraft(source);
			return;
		}

		ItemStack stack = source.getStack();
		if(stack == null || !source.isItemValid(stack)) {
			return;
		}

		int mainSize = this.mc.thePlayer.inventory.mainInventory.length;

		if(this.isPlayerMainSlot(source)) {
			List<SlotInventory> storage = this.getSlots(stack, true, false);
			if(!storage.isEmpty()) {
				this.mergeIntoSlots(stack, storage);
			} else {
				this.mergeIntoSlots(stack, this.getSlots(stack, false, true));

				if(stack.stackSize > 0) {
					int hotbarSize = Math.min(HOTBAR_SIZE, mainSize);
					if(source.slotIndex < hotbarSize) {
						this.mergeIntoSlots(stack, this.getPlayerMainSlots(hotbarSize, mainSize, false));
					} else {
						this.mergeIntoSlots(stack, this.getPlayerMainSlots(0, hotbarSize, false));
					}
				}
			}
		} else {
			this.mergeIntoSlots(stack, this.getInventoryFillOrder());
		}

		if(stack.stackSize <= 0) {
			source.putStack((ItemStack)null);
		}
	}

	private List<SlotInventory> getSlots(ItemStack stack, boolean storage, boolean armor) {
		List<SlotInventory> result = new ArrayList<SlotInventory>();
		for(SlotInventory slot : this.inventorySlots) {
			if((storage && this.isShiftClickTarget(slot, stack)) || (armor && this.isPlayerArmorSlot(slot))) {
				result.add(slot);
			}
		}

		return result;
	}

	/**
	 * Slots for the player's main inventory with index in [from, to), ordered by index.
	 */
	private List<SlotInventory> getPlayerMainSlots(int from, int to, boolean reverse) {
		List<SlotInventory> result = new ArrayList<SlotInventory>();
		for(int index = from; index < to; ++index) {
			for(SlotInventory slot : this.inventorySlots) {
				if(slot.slotIndex == index && this.isPlayerMainSlot(slot)) {
					result.add(slot);
					break;
				}
			}
		}

		if(reverse) {
			Collections.reverse(result);
		}

		return result;
	}

	/**
	 * The player's main inventory in the order shift-clicked items fill it:
	 * the top-left slot first, row by row to the bottom-right, then the hotbar left to right.
	 */
	private List<SlotInventory> getInventoryFillOrder() {
		int mainSize = this.mc.thePlayer.inventory.mainInventory.length;
		int hotbarSize = Math.min(HOTBAR_SIZE, mainSize);

		List<SlotInventory> order = this.getPlayerMainSlots(hotbarSize, mainSize, false);
		order.addAll(this.getPlayerMainSlots(0, hotbarSize, false));
		return order;
	}

	/**
	 * Moves as much of `stack` as fits into `targets`: first by topping up matching stacks,
	 * then by filling empty slots. `stack.stackSize` is reduced by the amount moved.
	 */
	private void mergeIntoSlots(ItemStack stack, List<SlotInventory> targets) {
		if(stack.getMaxStackSize() > 1) {
			for(SlotInventory target : targets) {
				if(stack.stackSize <= 0) {
					return;
				}

				ItemStack existing = target.getStack();
				if(existing != null && sameItem(existing, stack) && target.isItemValid(stack)) {
					int limit = Math.min(existing.getMaxStackSize(), target.inventory.getInventoryStackLimit());
					int moved = Math.min(limit - existing.stackSize, stack.stackSize);
					if(moved > 0) {
						existing.stackSize += moved;
						stack.stackSize -= moved;
						target.onSlotChanged();
					}
				}
			}
		}

		for(SlotInventory target : targets) {
			if(stack.stackSize <= 0) {
				return;
			}

			if(target.getStack() == null && target.isItemValid(stack)) {
				int limit = Math.min(stack.getMaxStackSize(), target.inventory.getInventoryStackLimit());
				int moved = Math.min(limit, stack.stackSize);
				if(moved > 0) {
					target.putStack(stack.splitStack(moved));
					target.onSlotChanged();
				}
			}
		}
	}

	/**
	 * Shift-clicking a crafting result crafts repeatedly, sending every result straight to the
	 * player's inventory, until the ingredients run out or the next result no longer fits.
	 */
	private void shiftCraft(SlotInventory resultSlot) {
		List<SlotInventory> targets = this.getInventoryFillOrder();

		for(int crafts = 0; crafts < MAX_SHIFT_CRAFTS; ++crafts) {
			ItemStack result = resultSlot.getStack();
			if(result == null) {
				return;
			}

			// work on a copy: consuming the ingredients recalculates the result slot
			ItemStack crafted = result.copy();
			if(this.getRoomFor(crafted, targets) < crafted.stackSize) {
				return;
			}

			this.mergeIntoSlots(crafted, targets);
			resultSlot.putStack((ItemStack)null);
			resultSlot.onPickupFromSlot();
		}
	}

	/**
	 * How many items of this kind fit into the given slots in total.
	 */
	private int getRoomFor(ItemStack stack, List<SlotInventory> targets) {
		int room = 0;
		for(SlotInventory target : targets) {
			if(!target.isItemValid(stack)) {
				continue;
			}

			int limit = Math.min(stack.getMaxStackSize(), target.inventory.getInventoryStackLimit());
			ItemStack existing = target.getStack();
			if(existing == null) {
				room += limit;
			} else if(sameItem(existing, stack)) {
				room += Math.max(0, limit - existing.stackSize);
			}
		}

		return room;
	}

	/**
	 * Two stacks can be merged only if they have the same item and the same damage value
	 * (so differently colored wool, for example, don't combine).
	 */
	private static boolean sameItem(ItemStack a, ItemStack b) {
		return a.itemID == b.itemID && a.itemDmg == b.itemDmg;
	}

	// ------------------------------------------------------------------
	// Sort button
	// ------------------------------------------------------------------

	public void initGui() {
		super.initGui();
		int x = this.getSortButtonX();
		int y = this.getSortButtonY();
		this.controlList.add(new GuiButton(SORT_BUTTON_ID, x, y, SORT_BUTTON_WIDTH, SORT_BUTTON_HEIGHT, Localization.get("gui.container.sort")));
	}

	/** Right-aligned, in line with the right edge of the slot grid. */
	private int getSortButtonX() {
		return this.getGuiLeft() + this.xSize - SORT_BUTTON_WIDTH - SORT_BUTTON_MARGIN;
	}

	/** Vertically centered on the container title, which is drawn at TITLE_TEXT_Y. */
	private int getSortButtonY() {
		return this.getGuiTop() + TITLE_TEXT_Y + (FONT_HEIGHT - SORT_BUTTON_HEIGHT) / 2;
	}

	/**
	 * The button texture is 20 pixels tall, so a shorter button only shows its top rows and loses
	 * the bottom edge. This redraws the last two rows of the texture over the bottom of the button.
	 */
	private void drawSortButtonBottomEdge(int mouseX, int mouseY) {
		int x = this.getSortButtonX();
		int y = this.getSortButtonY();
		boolean hovered = mouseX >= x && mouseY >= y && mouseX < x + SORT_BUTTON_WIDTH && mouseY < y + SORT_BUTTON_HEIGHT;

		// texture rows for the button state: 1 = normal, 2 = hovered
		int v = 46 + (hovered ? 2 : 1) * 20 + 18;

		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		this.mc.renderEngine.bindTexture(this.mc.renderEngine.getTexture("/gui/gui.png"));
		this.drawTexturedModalRect(x, y + SORT_BUTTON_HEIGHT - 2, 0, v, SORT_BUTTON_WIDTH / 2, 2);
		this.drawTexturedModalRect(x + SORT_BUTTON_WIDTH / 2, y + SORT_BUTTON_HEIGHT - 2, 200 - SORT_BUTTON_WIDTH / 2, v, SORT_BUTTON_WIDTH / 2, 2);
	}

	protected void actionPerformed(GuiButton button) {
		if(button.id == SORT_BUTTON_ID) {
			this.sortInventory();
		}
	}

	/**
	 * Which inventory the Sort button sorts. Return null (the default) to sort the player's
	 * main inventory (the hotbar is left alone). Screens with their own storage, such as
	 * chests, return that inventory instead.
	 */
	protected IInventory getSortInventory() {
		return null;
	}

	private List<SlotInventory> getSortSlots() {
		IInventory inventory = this.getSortInventory();
		if(inventory == null) {
			int mainSize = this.mc.thePlayer.inventory.mainInventory.length;
			int hotbarSize = Math.min(HOTBAR_SIZE, mainSize);
			return this.getPlayerMainSlots(hotbarSize, mainSize, false);
		}

		List<SlotInventory> result = new ArrayList<SlotInventory>();
		for(SlotInventory slot : this.inventorySlots) {
			if(slot.inventory == inventory) {
				result.add(slot);
			}
		}

		return result;
	}

	/**
	 * Merges partial stacks, then orders everything by item ID, damage value and stack size
	 * (largest first), filling the slots from the top-left.
	 */
	private void sortInventory() {
		List<SlotInventory> slots = this.getSortSlots();
		if(slots.isEmpty()) {
			return;
		}

		int slotLimit = slots.get(0).inventory.getInventoryStackLimit();

		List<ItemStack> stacks = new ArrayList<ItemStack>();
		for(SlotInventory slot : slots) {
			ItemStack stack = slot.getStack();
			if(stack != null) {
				stacks.add(stack);
			}
		}

		// merge partial stacks, pulling from the back of the list into the front
		for(int i = 0; i < stacks.size(); ++i) {
			ItemStack target = stacks.get(i);
			int limit = Math.min(target.getMaxStackSize(), slotLimit);

			for(int j = stacks.size() - 1; j > i && target.stackSize < limit; --j) {
				ItemStack source = stacks.get(j);
				if(!sameItem(source, target)) {
					continue;
				}

				int moved = Math.min(limit - target.stackSize, source.stackSize);
				target.stackSize += moved;
				source.stackSize -= moved;
				if(source.stackSize <= 0) {
					stacks.remove(j);
				}
			}
		}

		Collections.sort(stacks, new Comparator<ItemStack>() {
			public int compare(ItemStack a, ItemStack b) {
				if(a.itemID != b.itemID) {
					return a.itemID < b.itemID ? -1 : 1;
				}

				if(a.itemDmg != b.itemDmg) {
					return a.itemDmg < b.itemDmg ? -1 : 1;
				}

				return b.stackSize - a.stackSize;
			}
		});

		for(int i = 0; i < slots.size(); ++i) {
			SlotInventory slot = slots.get(i);
			slot.putStack(i < stacks.size() ? stacks.get(i) : null);
			slot.onSlotChanged();
		}
	}

	// ------------------------------------------------------------------
	// Keyboard / lifecycle
	// ------------------------------------------------------------------

	protected void keyTyped(char character, int keyCode) {
		if(keyCode == Keyboard.KEY_ESCAPE || keyCode == this.mc.options.keyBindInventory.keyCode) {
			this.mc.displayGuiScreen((GuiScreen)null);
			return;
		}

		SlotInventory hovered = this.getSlotAtPosition(this.lastMouseX, this.lastMouseY);

		// number keys 1-9: swap the hovered slot with that hotbar slot
		int hotbarIndex = keyCode - Keyboard.KEY_1;
		if(hotbarIndex >= 0 && hotbarIndex < HOTBAR_SIZE && this.mc.thePlayer.inventory.draggedItemStack == null) {
			if(hovered != null) {
				this.swapWithHotbar(hovered, hotbarIndex);
			}
		}

		// pressing Q drops one item from the slot currently hovered over, holding CTRL at the same time drops the whole stack.
		if(hovered != null && keyCode == Keyboard.KEY_Q) {
			if(hovered instanceof SlotCrafting) {
				this.dropCraftingResult(hovered, Keyboard.isKeyDown(this.mc.options.keyBindDropModifier.keyCode));
				return;
			}

			ItemStack slotStack = hovered.getStack();
			if (slotStack != null) {
				int amount = Keyboard.isKeyDown(this.mc.options.keyBindDropModifier.keyCode) ? slotStack.stackSize : 1;
				ItemStack dropped = slotStack.splitStack(amount);
				if(slotStack.stackSize <= 0) {
					hovered.putStack(null);
				}
				this.mc.thePlayer.dropPlayerItem(dropped);
			}
		}
	}

	/**
	 * Drops the crafting result into the world, consuming one set of ingredients per craft.
	 * With `all` set it keeps crafting until the ingredients run out. Results of the same item
	 * are bundled into full stacks so a long run doesn't spawn hundreds of item entities.
	 */
	private void dropCraftingResult(SlotInventory resultSlot, boolean all) {
		ItemStack pending = null;

		for(int crafts = 0; crafts < MAX_SHIFT_CRAFTS; ++crafts) {
			ItemStack result = resultSlot.getStack();
			if(result == null) {
				break;
			}

			// work on a copy: consuming the ingredients recalculates the result slot
			ItemStack crafted = result.copy();
			resultSlot.putStack((ItemStack)null);
			resultSlot.onPickupFromSlot();

			if(pending != null && sameItem(pending, crafted) && pending.stackSize + crafted.stackSize <= pending.getMaxStackSize()) {
				pending.stackSize += crafted.stackSize;
			} else {
				if(pending != null) {
					this.mc.thePlayer.dropPlayerItem(pending);
				}

				pending = crafted;
			}

			if(!all) {
				break;
			}
		}

		if(pending != null) {
			this.mc.thePlayer.dropPlayerItem(pending);
		}

		resultSlot.onSlotChanged();
	}

	private SlotInventory getPlayerMainSlot(int index) {
		for(SlotInventory slot : this.inventorySlots) {
			if(slot.slotIndex == index && this.isPlayerMainSlot(slot)) {
				return slot;
			}
		}

		return null;
	}

	/**
	 * Swaps the stack in `slot` with the given hotbar slot, if both slots accept the other's stack.
	 * A crafting result can only be sent to an empty hotbar slot (it is crafted once).
	 */
	private void swapWithHotbar(SlotInventory slot, int hotbarIndex) {
		SlotInventory hotbarSlot = this.getPlayerMainSlot(hotbarIndex);
		if(hotbarSlot == null || hotbarSlot == slot) {
			return;
		}

		ItemStack slotStack = slot.getStack();
		ItemStack hotbarStack = hotbarSlot.getStack();
		if(slotStack == null && hotbarStack == null) {
			return;
		}

		if(slot instanceof SlotCrafting) {
			if(slotStack != null && hotbarStack == null) {
				hotbarSlot.putStack(slotStack);
				slot.putStack((ItemStack)null);
				slot.onPickupFromSlot();
				hotbarSlot.onSlotChanged();
				slot.onSlotChanged();
			}

			return;
		}

		if(hotbarStack != null && (!slot.isItemValid(hotbarStack) || hotbarStack.stackSize > slot.inventory.getInventoryStackLimit())) {
			return;
		}

		if(slotStack != null && (!hotbarSlot.isItemValid(slotStack) || slotStack.stackSize > hotbarSlot.inventory.getInventoryStackLimit())) {
			return;
		}

		slot.putStack(hotbarStack);
		hotbarSlot.putStack(slotStack);
		slot.onSlotChanged();
		hotbarSlot.onSlotChanged();
	}

	public void onGuiClosed() {
		InventoryPlayer inventory = this.mc.thePlayer.inventory;
		if(inventory.draggedItemStack != null) {
			this.mc.thePlayer.dropPlayerItem(inventory.draggedItemStack);
			inventory.draggedItemStack = null;
		}
	}

	public boolean doesGuiPauseGame() {
		return false;
	}
}