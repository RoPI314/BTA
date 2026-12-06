package net.minecraft.src;

import java.util.Random;

public class BlockClay extends Block {
	public BlockClay(int var1, int var2) {
		super(var1, var2, Material.clay);
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return Item.clay.shiftedIndex;
	}

	public int quantityDropped(Random random) {
		return 1;
	}
}
