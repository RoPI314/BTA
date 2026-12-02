package net.minecraft.src;

import java.util.Random;

public class BlockWeakStone extends Block {
	public static final int MAX_LEVEL = 7;

	public BlockWeakStone(int var1) {
		super(var1, 118, Material.rock);
	}

	public int quantityDropped(int var1, ItemStack var2, Random var3) {
		return var1 < MAX_LEVEL ? 1 : 2;
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return (var1 & 1) == 0 && var1 < MAX_LEVEL ? Item.looseStone.shiftedIndex : Item.gravelChunk.shiftedIndex;
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.looseStone.shiftedIndex, var6);
	}

	public int getBlockTextureFromSideAndMetadata(int var1, int var2) {
		return 118 + var2;
	}

	public int getBlockTextureFromSide(int var1) {
		return this.getBlockTextureFromSideAndMetadata(var1, 0);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		if(metadata < MAX_LEVEL) {
			world.setBlockAndMetadata(x, y, z, this.blockID, metadata + 1);
		}

	}
}
