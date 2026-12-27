package net.minecraft.src;

import java.util.Random;
import org.lwjgl.input.Keyboard;

public class GuiCreateWorld extends GuiScreen {
    private final GuiScreen parentScreen;
    private final int slot;
    private String seedText = "";
    private int cursorCounter = 0;
    private boolean cheatsEnabled = false;

    public GuiCreateWorld(GuiScreen parentScreen, int worldNumber) {
        this.parentScreen = parentScreen;
        this.slot = worldNumber; // 1-5, same as selectWorld uses
    }

    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.controlList.clear();
        this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 108,
                Localization.get("gui.create_world.create")));
        this.controlList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 132,
                Localization.get("gui.create_world.cancel")));
        this.controlList.add(new GuiButton(2, this.width / 2 - 100, this.height / 4 + 84,
                this.getCheatsLabel()));
    }

    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    public void updateScreen() {
        ++this.cursorCounter;
    }

    private String getCheatsLabel() {
        return Localization.get(this.cheatsEnabled ? "gui.create_world.cheats_on" : "gui.create_world.cheats_off");
    }

    protected void actionPerformed(GuiButton button) {
        if (!button.enabled) return;

        if (button.id == 1) {
            this.mc.displayGuiScreen(this.parentScreen);
        } else if (button.id == 0) {
            ((GuiSelectWorld)this.parentScreen).selectWorld(this.slot, this.parseSeed(), this.cheatsEnabled);
        } else if (button.id == 2) {
            this.cheatsEnabled = !this.cheatsEnabled;
            button.displayString = this.getCheatsLabel();
        }
    }

    private long parseSeed() {
        String text = this.seedText.trim();
        long seed;
        if (text.length() == 0) {
            seed = (new Random()).nextLong();
        } else {
            try {
                seed = Long.parseLong(text);
            } catch (NumberFormatException e) {
                seed = text.hashCode();
            }
        }
        return seed == 0L ? 1L : seed; // 0 is reserved as "no seed" in World
    }

    protected void keyTyped(char character, int keyCode) {
        if (keyCode == Keyboard.KEY_ESCAPE) {
            // don't call super: it would close to the game with no world loaded
            this.mc.displayGuiScreen(this.parentScreen);
        } else if (keyCode == Keyboard.KEY_RETURN) {
            this.actionPerformed((GuiButton)this.controlList.get(0));
        } else if (keyCode == Keyboard.KEY_BACK) {
            if (this.seedText.length() > 0) {
                this.seedText = this.seedText.substring(0, this.seedText.length() - 1);
            }
        } else if (character >= 32 && character != 127 && this.seedText.length() < 32) {
            this.seedText += character;
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRenderer, Localization.get("gui.create_world.title"),
                this.width / 2, this.height / 4 - 20, 0xFFFFFF);

        int boxX = this.width / 2 - 100;
        int boxY = this.height / 4 + 40;
        this.drawString(this.fontRenderer, Localization.get("gui.create_world.seed"),
                boxX, boxY - 12, 0xA0A0A0);

        // text box: grey border, black fill
        this.drawRect(boxX - 1, boxY - 1, boxX + 201, boxY + 21, 0xFFA0A0A0);
        this.drawRect(boxX, boxY, boxX + 200, boxY + 20, 0xFF000000);

        String shown = this.seedText + (this.cursorCounter / 6 % 2 == 0 ? "_" : "");
        this.drawString(this.fontRenderer, shown, boxX + 4, boxY + 6, 0xE0E0E0);

        this.drawString(this.fontRenderer, Localization.get("gui.create_world.seed_hint"),
                boxX, boxY + 26, 0x707070);

        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}