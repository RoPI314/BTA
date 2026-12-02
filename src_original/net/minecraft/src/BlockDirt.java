package net.minecraft.src;

import java.util.Random;

public class BlockDirt extends Block {
	protected BlockDirt(int var1, int var2) {
		super(var1, var2, Material.grass);
	}

	public void onNeighborBlockChange(World var1, int var2, int var3, int var4, int var5) {
		if(var1.getBlockId(var2, var3 - 1, var4) == 0) {
			var1.setBlock(var2, var3, var4, Block.looseDirt.blockID);
		}

	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return Item.dirtChunk.shiftedIndex;
	}

	public int quantityDropped(Random var1) {
		return 6;
	}
}
