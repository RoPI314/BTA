package net.minecraft.src;

import java.util.Random;

public class BlockWorkbench extends Block {
	protected BlockWorkbench(int var1) {
		super(var1, Material.wood);
		this.blockIndexInTexture = 59;
	}

	public int getBlockTextureFromSide(int var1) {
		return var1 == 1 ? this.blockIndexInTexture - 16 : (var1 == 0 ? Block.wood.getBlockTextureFromSide(0) : (var1 != 2 && var1 != 4 ? this.blockIndexInTexture : this.blockIndexInTexture + 1));
	}

	public boolean blockActivated(World var1, int var2, int var3, int var4, EntityPlayer var5) {
		var5.displayWorkbenchGUI();
		return true;
	}

	public int quantityDropped(Random var1) {
		return 0;
	}
}
