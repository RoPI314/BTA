package net.minecraft.src;

import java.util.Random;

public class BlockLooseBrickStep extends BlockFallingStep {
	public BlockLooseBrickStep(int var1, int var2, int var3) {
		super(var1, var2, var3);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		this.dropItems(world, x, y, z, Item.brick.shiftedIndex, 4, side);
	}

	public void onBlockDestroyedByExplosion(World world, int x, int y, int z, int metadata) {
		this.dropItems(world, x, y, z, Item.brick.shiftedIndex, 4);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Item.brick.shiftedIndex;
	}

	public int quantityDropped(Random random) {
		return 0;
	}
}
