package net.minecraft.src;

public class GuiIngameMenu extends GuiScreen {
	private int saveCounter = 0;
	private int updateCounter = 0;
	private boolean couldSave = false;

	public void initGui() {
		this.saveCounter = 0;
		this.couldSave = false;
		this.controlList.clear();
		this.controlList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 48, "Save and quit to title"));
		if(this.mc.isMultiplayerWorld()) {
			((GuiButton)this.controlList.get(0)).displayString = "Disconnect";
		}

		this.controlList.add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 24, "Back to game"));
		this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96, "Options..."));
	}

	protected void actionPerformed(GuiButton var1) {
		if(var1.id == 0) {
			this.mc.displayGuiScreen(new GuiOptions(this, this.mc.options));
		}

		if(var1.id == 1) {
			if(this.mc.isMultiplayerWorld()) {
				this.mc.theWorld.sendQuittingDisconnectingPacket();
			}

			this.mc.changeWorld1((World)null);
			this.mc.displayGuiScreen(new GuiMainMenu());
		}

		if(var1.id == 4) {
			this.mc.displayGuiScreen((GuiScreen)null);
			this.mc.setIngameFocus();
		}

	}

	public void updateScreen() {
		super.updateScreen();
		++this.updateCounter;
	}

	public void drawScreen(int var1, int var2, float var3) {
		this.drawDefaultBackground();
		if(this.saveCounter <= 20) {
			this.couldSave = this.mc.theWorld.saveWorld(this.saveCounter);
			float var4 = ((float)(this.updateCounter % 10) + var3) / 10.0F;
			var4 = MathHelper.sin(var4 * (float)Math.PI * 2.0F) * 0.2F + 0.8F;
			int var5 = (int)(255.0F * var4);
			this.drawString(this.fontRenderer, "Saving level..", 8, this.height - 16, var5 << 16 | var5 << 8 | var5);
		} else if(this.saveCounter > 500) {
			this.saveCounter = 0;
		}

		++this.saveCounter;
		this.drawCenteredString(this.fontRenderer, "Game menu", this.width / 2, 40, 16777215);
		super.drawScreen(var1, var2, var3);
	}
}
