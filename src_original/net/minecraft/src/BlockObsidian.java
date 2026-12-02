package net.minecraft.src;

import java.util.Random;

public class BlockObsidian extends BlockStone {
	public BlockObsidian(int var1, int var2) {
		super(var1, var2);
	}

	public void onBlockDestroyedByPlayer(World var1, EntityPlayer var2, int var3, int var4, int var5, int var6) {
	}

	public int quantityDropped(Random var1) {
		return 1;
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return Block.obsidian.blockID;
	}
}
