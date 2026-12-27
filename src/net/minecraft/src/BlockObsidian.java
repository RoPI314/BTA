package net.minecraft.src;

import java.util.Random;

public class BlockObsidian extends BlockStone {
	public BlockObsidian(int var1, int var2) {
		super(var1, var2);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
	}

	public int quantityDropped(Random random) {
		return 1;
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Block.obsidian.blockID;
	}
}
