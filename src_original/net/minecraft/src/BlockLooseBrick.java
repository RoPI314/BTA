package net.minecraft.src;

import java.util.Random;

public class BlockLooseBrick extends BlockSand {
	public BlockLooseBrick(int var1, int var2, int var3) {
		super(var1, var2, var3);
	}

	public void onBlockDestroyedByPlayer(World var1, EntityPlayer var2, int var3, int var4, int var5, int var6) {
		this.dropItems(var1, var3, var4, var5, Item.brick.shiftedIndex, 8);
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		this.dropItems(var1, var2, var3, var4, Item.brick.shiftedIndex, 8);
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return Item.brick.shiftedIndex;
	}

	public int quantityDropped(Random var1) {
		return 0;
	}
}
