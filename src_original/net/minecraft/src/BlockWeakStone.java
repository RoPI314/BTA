package net.minecraft.src;

import java.util.Random;

public class BlockWeakStone extends Block {
	private int level;

	public BlockWeakStone(int var1, int var2) {
		super(var1, 118 + var2, Material.rock);
		this.level = var2;
	}

	public int quantityDropped(Random var1) {
		return this.level < 7 ? 1 : 2;
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return (this.level & 1) == 0 && this.level < 7 ? Item.looseStone.shiftedIndex : Item.gravelChunk.shiftedIndex;
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.looseStone.shiftedIndex, var6);
	}

	public int getBlockTextureFromSide(int var1) {
		return 118 + this.level;
	}

	public void onBlockDestroyedByPlayer(World var1, EntityPlayer var2, int var3, int var4, int var5, int var6) {
		if(this.level == 0) {
			var1.setBlock(var3, var4, var5, Block.weakStone2.blockID);
		} else if(this.level == 1) {
			var1.setBlock(var3, var4, var5, Block.weakStone3.blockID);
		} else if(this.level == 2) {
			var1.setBlock(var3, var4, var5, Block.weakStone4.blockID);
		} else if(this.level == 3) {
			var1.setBlock(var3, var4, var5, Block.weakStone5.blockID);
		} else if(this.level == 4) {
			var1.setBlock(var3, var4, var5, Block.weakStone6.blockID);
		} else if(this.level == 5) {
			var1.setBlock(var3, var4, var5, Block.weakStone7.blockID);
		} else if(this.level == 6) {
			var1.setBlock(var3, var4, var5, Block.weakStone8.blockID);
		}

	}
}
