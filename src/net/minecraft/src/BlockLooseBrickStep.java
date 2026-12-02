package net.minecraft.src;

import java.util.Random;

public class BlockLooseBrickStep extends BlockFallingStep {
	public BlockLooseBrickStep(int var1, int var2, int var3) {
		super(var1, var2, var3);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		this.dropItems(world, x, y, z, Item.brick.shiftedIndex, 4);
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		this.dropItems(var1, var2, var3, var4, Item.brick.shiftedIndex, 4);
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return Item.brick.shiftedIndex;
	}

	public int quantityDropped(Random var1) {
		return 0;
	}
}
