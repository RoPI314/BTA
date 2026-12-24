package net.minecraft.src;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

public class GuiIngame extends Gui {
	private static RenderItem itemRenderer = new RenderItem();
	private List chatMessageList = new ArrayList();
	private Random rand = new Random();
	private Minecraft mc;
	public String testMessage = null;
	private int updateCounter = 0;
	private String recordPlaying = "";
	private int recordPlayingUpFor = 0;
	public float damageGuiPartialTime;
	float prevVignetteBrightness = 1.0F;

	public GuiIngame(Minecraft var1) {
		this.mc = var1;
	}

	public void renderGameOverlay(float var1, boolean var2, int var3, int var4) {
		ScaledResolution var5 = new ScaledResolution(this.mc.displayWidth, this.mc.displayHeight);
		int var6 = var5.getScaledWidth();
		int var7 = var5.getScaledHeight();
		FontRenderer fontRenderer = this.mc.fontRenderer;
		this.mc.entityRenderer.setupOverlayRendering();
		GL11.glEnable(GL11.GL_BLEND);
		if(this.mc.options.fancyGraphics) {
			this.renderVignette(this.mc.thePlayer.getBrightness(var1), var6, var7);
		}

		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.mc.renderEngine.getTexture("/gui/gui.png"));
		InventoryPlayer var9 = this.mc.thePlayer.inventory;
		this.zLevel = -90.0F;
		this.drawTexturedModalRect(var6 / 2 - 91, var7 - 22, 0, 0, 182, 22);
		this.drawTexturedModalRect(var6 / 2 - 91 - 1 + var9.currentItem * 20, var7 - 22 - 1, 0, 22, 24, 22);
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.mc.renderEngine.getTexture("/gui/icons.png"));
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glBlendFunc(GL11.GL_ONE_MINUS_DST_COLOR, GL11.GL_ONE_MINUS_SRC_COLOR);
		this.drawTexturedModalRect(var6 / 2 - 7, var7 / 2 - 7, 0, 0, 16, 16);
		GL11.glDisable(GL11.GL_BLEND);
		boolean var10 = this.mc.thePlayer.heartsLife / 3 % 2 == 1;
		if(this.mc.thePlayer.heartsLife < 10) {
			var10 = false;
		}

		int var11 = this.mc.thePlayer.health;
		int var12 = this.mc.thePlayer.prevHealth;
		this.rand.setSeed((long)(this.updateCounter * 312871));
		int var13;
		int a;
		int b;
		byte var17;

		if(this.mc.playerController.shouldDrawHUD()) {
			int armorValue = this.mc.thePlayer.getPlayerArmorValue();

			int index;
			for(int i = 0; i < 10; ++i) {
				b = var7 - 32;
				if(armorValue > 0) {
					index = var6 / 2 + 91 - i * 8 - 9;
					if(i * 2 + 1 < armorValue) {
						this.drawTexturedModalRect(index, b, 34, 9, 9, 9);
					}

					if(i * 2 + 1 == armorValue) {
						this.drawTexturedModalRect(index, b, 25, 9, 9, 9);
					}

					if(i * 2 + 1 > armorValue) {
						this.drawTexturedModalRect(index, b, 16, 9, 9, 9);
					}
				}

				var17 = 0;
				if(var10) {
					var17 = 1;
				}

				int var18 = var6 / 2 - 91 + i * 8;
				if(var11 <= 4) {
					b += this.rand.nextInt(2);
				}

				this.drawTexturedModalRect(var18, b, 16 + var17 * 9, 0, 9, 9);
				if(var10) {
					if(i * 2 + 1 < var12) {
						this.drawTexturedModalRect(var18, b, 70, 0, 9, 9);
					}

					if(i * 2 + 1 == var12) {
						this.drawTexturedModalRect(var18, b, 79, 0, 9, 9);
					}
				}

				if(i * 2 + 1 < var11) {
					this.drawTexturedModalRect(var18, b, 52, 0, 9, 9);
				}

				if(i * 2 + 1 == var11) {
					this.drawTexturedModalRect(var18, b, 61, 0, 9, 9);
				}
			}

			// Oxygen Bubbles //
			boolean showBubbles = this.mc.thePlayer.isInsideOfMaterial(Material.water) && this.mc.thePlayer.air > 0;
			if(showBubbles) {
				a = (int)Math.ceil((double)(this.mc.thePlayer.air - 2) * 10.0D / 300.0D);
				b = (int)Math.ceil((double)this.mc.thePlayer.air * 10.0D / 300.0D) - a;

				for(index = 0; index < a + b; ++index) {
					if(index < a) {
						this.drawTexturedModalRect(var6 / 2 - 91 + index * 8, var7 - 32 - 9, 16, 18, 9, 9);
					} else {
						this.drawTexturedModalRect(var6 / 2 - 91 + index * 8, var7 - 32 - 9, 25, 18, 9, 9);
					}
				}
			}

			// Health Status //
			int y = var7 - 32;
			if (armorValue > 0) y -= 9; // move health status up out of the way of the armor bar
			int x = var6 / 2 + 91;
			String healthStatus = this.mc.thePlayer.getHealthStatusString();
			int width = fontRenderer.getStringWidth(healthStatus);
			if(!Objects.equals(healthStatus, "")) {
				fontRenderer.drawStringWithShadow(healthStatus, x - width, y, 16777215);
			}
		}

		GL11.glDisable(GL11.GL_BLEND);
		GL11.glEnable(GL12.GL_RESCALE_NORMAL);
		GL11.glPushMatrix();
		GL11.glRotatef(180.0F, 1.0F, 0.0F, 0.0F);
		RenderHelper.enableStandardItemLighting();
		GL11.glPopMatrix();

		for(var13 = 0; var13 < 9; ++var13) {
			a = var6 / 2 - 90 + var13 * 20 + 2;
			b = var7 - 16 - 3;
			this.renderInventorySlot(var13, a, b, var1);
		}

		RenderHelper.disableStandardItemLighting();
		GL11.glDisable(GL12.GL_RESCALE_NORMAL);
		String var25;
		if(Keyboard.isKeyDown(Keyboard.KEY_F3)) {
			StringBuilder var10001 = new StringBuilder();
			Minecraft var10002 = this.mc;
			fontRenderer.drawStringWithShadow(var10001.append("Better Than Alpha v").append(Minecraft.version).append(" (").append(this.mc.debug).append(")").toString(), 2, 2, 16777215);
			fontRenderer.drawStringWithShadow(this.mc.debugInfoRenders(), 2, 12, 16777215);
			fontRenderer.drawStringWithShadow(this.mc.getEntityDebug(), 2, 22, 16777215);
			fontRenderer.drawStringWithShadow(this.mc.debugInfoEntities(), 2, 32, 16777215);
			fontRenderer.drawStringWithShadow(this.mc.debugInfoWorld(), 2, 42, 16777215);
			long var28 = Runtime.getRuntime().maxMemory();
			long var19 = Runtime.getRuntime().totalMemory();
			long var21 = Runtime.getRuntime().freeMemory();
			long var23 = var19 - var21;
			var25 = "Used memory: " + var23 * 100L / var28 + "% (" + var23 / 1024L / 1024L + "MB) of " + var28 / 1024L / 1024L + "MB";
			this.drawString(fontRenderer, var25, var6 - fontRenderer.getStringWidth(var25) - 2, 2, 14737632);
			var25 = "Allocated memory: " + var19 * 100L / var28 + "% (" + var19 / 1024L / 1024L + "MB)";
			this.drawString(fontRenderer, var25, var6 - fontRenderer.getStringWidth(var25) - 2, 12, 14737632);
		} else {
			Minecraft var34 = this.mc;
			fontRenderer.drawStringWithShadow("Better Than Alpha v" + Minecraft.version, 2, 2, 16777215);
		}

		if(this.recordPlayingUpFor > 0) {
			float var29 = (float)this.recordPlayingUpFor - var1;
			a = (int)(var29 * 256.0F / 20.0F);
			if(a > 255) {
				a = 255;
			}

			if(a > 0) {
				GL11.glPushMatrix();
				GL11.glTranslatef((float)(var6 / 2), (float)(var7 - 48), 0.0F);
				GL11.glEnable(GL11.GL_BLEND);
				GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
				b = Color.HSBtoRGB(var29 / 50.0F, 0.7F, 0.6F) & 16777215;
				fontRenderer.drawString(this.recordPlaying, -fontRenderer.getStringWidth(this.recordPlaying) / 2, -4, b + (a << 24));
				GL11.glDisable(GL11.GL_BLEND);
				GL11.glPopMatrix();
			}
		}

		// chat //
		var17 = 10;
		boolean var30 = false;
		if(this.mc.currentScreen instanceof GuiChat) {
			var17 = 20;
			var30 = true;
		}

		GL11.glEnable(GL11.GL_BLEND);
		GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		GL11.glPushMatrix();
		GL11.glTranslatef(0.0F, (float)(var7 - 48), 0.0F);

		for(b = 0; b < this.chatMessageList.size() && b < var17; ++b) {
			if(((ChatLine)this.chatMessageList.get(b)).updateCounter < 200 || var30) {
				double var31 = (double)((ChatLine)this.chatMessageList.get(b)).updateCounter / 200.0D;
				var31 = 1.0D - var31;
				var31 *= 10.0D;
				if(var31 < 0.0D) {
					var31 = 0.0D;
				}

				if(var31 > 1.0D) {
					var31 = 1.0D;
				}

				var31 *= var31;
				int var32 = (int)(255.0D * var31);
				if(var30) {
					var32 = 255;
				}

				if(var32 > 0) {
					byte var22 = 2;
					int var33 = -b * 9;
					var25 = ((ChatLine)this.chatMessageList.get(b)).message;
					this.drawRect(var22, var33 - 1, var22 + 320, var33 + 8, var32 / 2 << 24);
					GL11.glEnable(GL11.GL_BLEND);
					fontRenderer.drawStringWithShadow(var25, var22, var33, 16777215 + (var32 << 24));
				}
			}
		}

		GL11.glPopMatrix();
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glDisable(GL11.GL_BLEND);
	}

	private void renderVignette(float var1, int var2, int var3) {
		var1 = 1.0F - var1;
		if(var1 < 0.0F) {
			var1 = 0.0F;
		}

		if(var1 > 1.0F) {
			var1 = 1.0F;
		}

		this.prevVignetteBrightness = (float)((double)this.prevVignetteBrightness + (double)(var1 - this.prevVignetteBrightness) * 0.01D);
		GL11.glDisable(GL11.GL_DEPTH_TEST);
		GL11.glDepthMask(false);
		GL11.glBlendFunc(GL11.GL_ZERO, GL11.GL_ONE_MINUS_SRC_COLOR);
		GL11.glColor4f(this.prevVignetteBrightness, this.prevVignetteBrightness, this.prevVignetteBrightness, 1.0F);
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.mc.renderEngine.getTexture("/misc/vignette.png"));
		Tessellator var4 = Tessellator.instance;
		var4.startDrawingQuads();
		var4.addVertexWithUV(0.0D, (double)var3, -90.0D, 0.0D, 1.0D);
		var4.addVertexWithUV((double)var2, (double)var3, -90.0D, 1.0D, 1.0D);
		var4.addVertexWithUV((double)var2, 0.0D, -90.0D, 1.0D, 0.0D);
		var4.addVertexWithUV(0.0D, 0.0D, -90.0D, 0.0D, 0.0D);
		var4.draw();
		GL11.glDepthMask(true);
		GL11.glEnable(GL11.GL_DEPTH_TEST);
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
	}

	private void renderInventorySlot(int var1, int var2, int var3, float var4) {
		ItemStack var5 = this.mc.thePlayer.inventory.mainInventory[var1];
		if(var5 != null) {
			float var6 = (float)var5.animationsToGo - var4;
			if(var6 > 0.0F) {
				GL11.glPushMatrix();
				float var7 = 1.0F + var6 / 5.0F;
				GL11.glTranslatef((float)(var2 + 8), (float)(var3 + 12), 0.0F);
				GL11.glScalef(1.0F / var7, (var7 + 1.0F) / 2.0F, 1.0F);
				GL11.glTranslatef((float)(-(var2 + 8)), (float)(-(var3 + 12)), 0.0F);
			}

			itemRenderer.renderItemIntoGUI(this.mc.fontRenderer, this.mc.renderEngine, var5, var2, var3);
			if(var6 > 0.0F) {
				GL11.glPopMatrix();
			}

			itemRenderer.renderItemOverlayIntoGUI(this.mc.fontRenderer, this.mc.renderEngine, var5, var2, var3);
		}

	}

	public void updateTick() {
		if(this.recordPlayingUpFor > 0) {
			--this.recordPlayingUpFor;
		}

		++this.updateCounter;

		for(int var1 = 0; var1 < this.chatMessageList.size(); ++var1) {
			++((ChatLine)this.chatMessageList.get(var1)).updateCounter;
		}

	}

	public void addChatMessage(String var1) {
		while(this.mc.fontRenderer.getStringWidth(var1) > 320) {
			int var2;
			for(var2 = 1; var2 < var1.length() && this.mc.fontRenderer.getStringWidth(var1.substring(0, var2 + 1)) <= 320; ++var2) {
			}

			this.addChatMessage(var1.substring(0, var2));
			var1 = var1.substring(var2);
		}

		this.chatMessageList.add(0, new ChatLine(var1));

		while(this.chatMessageList.size() > 50) {
			this.chatMessageList.remove(this.chatMessageList.size() - 1);
		}

	}

	public void setRecordPlayingMessage(String var1) {
		this.recordPlaying = "Now playing: " + var1;
		this.recordPlayingUpFor = 60;
	}
}
