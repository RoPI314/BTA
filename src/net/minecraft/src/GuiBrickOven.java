package net.minecraft.src;

import org.lwjgl.opengl.GL11;

public class GuiBrickOven extends GuiContainer {
	private TileEntityBrickOven furnaceInventory;

	public GuiBrickOven(InventoryPlayer inventoryPlayer, TileEntityBrickOven tileEntity) {
		this.furnaceInventory = tileEntity;
		this.inventorySlots.add(new SlotInventory(this, tileEntity, 0, 56, 17));
		this.inventorySlots.add(new SlotInventory(this, tileEntity, 1, 56, 53));
		this.inventorySlots.add(new SlotInventory(this, tileEntity, 2, 116, 35));

		int var3;
		for(var3 = 0; var3 < 3; ++var3) {
			for(int var4 = 0; var4 < 9; ++var4) {
				this.inventorySlots.add(new SlotInventory(this, inventoryPlayer, var4 + (var3 + 1) * 9, 8 + var4 * 18, 84 + var3 * 18));
			}
		}

		for(var3 = 0; var3 < 9; ++var3) {
			this.inventorySlots.add(new SlotInventory(this, inventoryPlayer, var3, 8 + var3 * 18, 142));
		}

	}

	@Override
	protected boolean isShiftClickTarget(SlotInventory slot, ItemStack stack) {
		if(slot.inventory != this.furnaceInventory) return false;

		if(this.furnaceInventory.isSmeltable(stack)) return slot.slotIndex == 0;
		if(this.furnaceInventory.isFuel(stack))      return slot.slotIndex == 1;
		return false;
	}

	protected void drawGuiContainerForegroundLayer() {
		this.fontRenderer.drawString(Localization.get("gui.brick_oven"), 60, 6, 4210752);
		this.fontRenderer.drawString(Localization.get("gui.inventory"), 8, this.ySize - 96 + 2, 4210752);
	}

	public boolean blockActivated(World var1, int var2, int var3, int var4, EntityPlayer var5) {
		TileEntityBrickOven var6 = (TileEntityBrickOven)var1.getBlockTileEntity(var2, var3, var4);
		var5.displayGUIBrickOven(var6);
		return true;
	}

	protected void drawGuiContainerBackgroundLayer(float var1) {
		int var2 = this.mc.renderEngine.getTexture("/gui/furnace.png");
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		this.mc.renderEngine.bindTexture(var2);
		int var3 = (this.width - this.xSize) / 2;
		int var4 = (this.height - this.ySize) / 2;
		this.drawTexturedModalRect(var3, var4, 0, 0, this.xSize, this.ySize);
		int var5;
		if(this.furnaceInventory.isBurning()) {
			var5 = this.furnaceInventory.getBurnTimeRemainingScaled(12);
			this.drawTexturedModalRect(var3 + 56, var4 + 36 + 12 - var5, 176, 12 - var5, 14, var5 + 2);
		}

		var5 = this.furnaceInventory.getCookProgressScaled(24);
		this.drawTexturedModalRect(var3 + 79, var4 + 34, 176, 14, var5 + 1, 16);
	}
}
