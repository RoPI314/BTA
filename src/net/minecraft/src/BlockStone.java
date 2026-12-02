package net.minecraft.src;

import java.util.Random;

public class BlockStone extends Block {
	public BlockStone(int var1, int var2) {
		super(var1, var2, Material.rock);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		world.setBlockAndMetadata(x, y, z, Block.weakStone.blockID, 0);
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.looseStone.shiftedIndex, var6);
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return Item.gravelChunk.shiftedIndex;
	}

	public int quantityDropped(Random var1) {
		return 1;
	}
}
