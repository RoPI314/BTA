package net.minecraft.src;

import java.util.Random;

public class BlockStump extends Block {
	protected int level;

	protected BlockStump(int var1, int var2) {
		super(var1, Material.wood);
		this.level = var2;
		this.blockIndexInTexture = 78;
	}

	protected void chisel(World var1, int var2, int var3, int var4) {
		if(this.level == 0) {
			var1.setBlockWithNotify(var2, var3, var4, Block.stump2.blockID);
		} else if(this.level == 1) {
			var1.setBlockWithNotify(var2, var3, var4, Block.workbench.blockID);
		}

	}

	public void onBlockDestroyedByPlayer(World var1, EntityPlayer var2, int var3, int var4, int var5, int var6) {
		ItemStack var7 = var2 != null ? var2.getCurrentEquippedItem() : null;
		if(var7 != null && var7.canHarvestBlock(this)) {
			this.chisel(var1, var3, var4, var5);
		}

	}

	public int quantityDropped(Random var1) {
		return 0;
	}

	public int getBlockTextureFromSide(int var1) {
		return var1 == 0 ? 21 : (var1 == 1 ? (this.level == 0 ? 21 : 77) : (this.level == 0 ? 106 : (var1 != 2 && var1 != 4 ? this.blockIndexInTexture : this.blockIndexInTexture + 1)));
	}
}
