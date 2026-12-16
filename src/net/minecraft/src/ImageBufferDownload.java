package net.minecraft.src;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.awt.image.ImageObserver;

public class ImageBufferDownload implements ImageBuffer {
	private int[] imageData;
	private int imageWidth;
	private int imageHeight;

	public BufferedImage parseUserSkin(BufferedImage var1) {
		if(var1 == null) {
			return null;
		} else {
			// Skins are kept in the modern 64x64 layout, which has the body overlay layers
			this.imageWidth = 64;
			this.imageHeight = 64;
			BufferedImage var2 = new BufferedImage(this.imageWidth, this.imageHeight, 2);
			Graphics var3 = var2.getGraphics();
			var3.drawImage(var1, 0, 0, (ImageObserver)null);
			var3.dispose();
			this.imageData = ((DataBufferInt)var2.getRaster().getDataBuffer()).getData();
			if(var1.getHeight() <= 32) {
				// Old 64x32 skin: fill in the left arm and leg areas, then clean up the hat area
				this.convertLegacyLayout();
				this.setAreaOpaque(0, 0, 32, 16);
				this.setAreaTransparent(32, 0, 64, 32);
				this.setAreaOpaque(0, 16, 64, 32);
				this.setAreaOpaque(16, 48, 48, 64);
			} else {
				// Modern skin: only the base layers are forced opaque, the overlays keep their transparency
				this.setAreaOpaque(0, 0, 32, 16);
				this.setAreaOpaque(0, 16, 64, 32);
				this.setAreaOpaque(16, 48, 48, 64);
			}

			return var2;
		}
	}

	// Copies the right limbs of an old skin onto the separate left limb areas, mirrored
	private void convertLegacyLayout() {
		this.copyRectMirrored(4, 16, 16, 32, 4, 4);
		this.copyRectMirrored(8, 16, 16, 32, 4, 4);
		this.copyRectMirrored(0, 20, 24, 32, 4, 12);
		this.copyRectMirrored(4, 20, 16, 32, 4, 12);
		this.copyRectMirrored(8, 20, 8, 32, 4, 12);
		this.copyRectMirrored(12, 20, 16, 32, 4, 12);
		this.copyRectMirrored(44, 16, -8, 32, 4, 4);
		this.copyRectMirrored(48, 16, -8, 32, 4, 4);
		this.copyRectMirrored(40, 20, 0, 32, 4, 12);
		this.copyRectMirrored(44, 20, -8, 32, 4, 12);
		this.copyRectMirrored(48, 20, -16, 32, 4, 12);
		this.copyRectMirrored(52, 20, -8, 32, 4, 12);
	}

	private void copyRectMirrored(int var1, int var2, int var3, int var4, int var5, int var6) {
		for(int var7 = 0; var7 < var6; ++var7) {
			for(int var8 = 0; var8 < var5; ++var8) {
				int var9 = this.imageData[var1 + var8 + (var2 + var7) * this.imageWidth];
				this.imageData[var1 + var3 + (var5 - 1 - var8) + (var2 + var4 + var7) * this.imageWidth] = var9;
			}
		}

	}

	private void setAreaTransparent(int var1, int var2, int var3, int var4) {
		if(!this.hasTransparency(var1, var2, var3, var4)) {
			for(int var5 = var1; var5 < var3; ++var5) {
				for(int var6 = var2; var6 < var4; ++var6) {
					this.imageData[var5 + var6 * this.imageWidth] &= 16777215;
				}
			}

		}
	}

	private void setAreaOpaque(int var1, int var2, int var3, int var4) {
		for(int var5 = var1; var5 < var3; ++var5) {
			for(int var6 = var2; var6 < var4; ++var6) {
				this.imageData[var5 + var6 * this.imageWidth] |= -16777216;
			}
		}

	}

	private boolean hasTransparency(int var1, int var2, int var3, int var4) {
		for(int var5 = var1; var5 < var3; ++var5) {
			for(int var6 = var2; var6 < var4; ++var6) {
				int var7 = this.imageData[var5 + var6 * this.imageWidth];
				if((var7 >> 24 & 255) < 128) {
					return true;
				}
			}
		}

		return false;
	}
}
