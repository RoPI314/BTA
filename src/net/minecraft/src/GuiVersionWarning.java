package net.minecraft.src;

public class GuiVersionWarning extends GuiScreen {
	private GuiScreen parentScreen;
	private String worldName;
	private String savedVersion;
	private String createdVersion;

	public GuiVersionWarning(GuiScreen var1, String var2, String var3, String var4) {
		this.parentScreen = var1;
		this.worldName = var2;
		this.savedVersion = var3;
		this.createdVersion = var4;
	}

	public void initGui() {
		this.controlList.clear();
		this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96, 200, 20, "Nevermind!"));
		this.controlList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120, 200, 20, "I know what I'm doing!"));
	}

	private void goBack() {
		this.mc.displayGuiScreen(this.parentScreen);
	}

	protected void keyTyped(char var1, int var2) {
		if(var2 == 1) {
			this.goBack();
		}
	}

	protected void actionPerformed(GuiButton var1) {
		if(var1.id == 0) {
			this.goBack();
		} else if(var1.id == 1) {
			this.mc.loadWorldAfterWarning(this.worldName);
		}
	}

	public void drawScreen(int var1, int var2, float var3) {
		this.drawDefaultBackground();
		String var4 = this.savedVersion != null ? "version " + this.savedVersion : "an unknown (older) version";
		this.drawCenteredString(this.fontRenderer, "Different game version!", this.width / 2, this.height / 4 - 20, 16777215);
		this.drawCenteredString(this.fontRenderer, "This world was last played in " + var4 + ".", this.width / 2, this.height / 4 + 8, 16777215);
		int var5 = this.height / 4 + 24;
		if(this.createdVersion != null) {
			this.drawCenteredString(this.fontRenderer, "It was created in version " + this.createdVersion + ".", this.width / 2, var5, 10526880);
			var5 += 12;
		}

		this.drawCenteredString(this.fontRenderer, "You are running version " + net.minecraft.client.Minecraft.version + ".", this.width / 2, var5, 10526880);
		this.drawCenteredString(this.fontRenderer, "Loading it may break or corrupt the world. Back it up first!", this.width / 2, var5 + 20, 16755285);
		super.drawScreen(var1, var2, var3);
	}
}
