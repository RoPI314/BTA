package net.minecraft.src;

import java.util.Random;

public class BlockLooseBrick extends BlockSand {
	public BlockLooseBrick(int var1, int var2, int var3) {
		super(var1, var2, var3);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Item.brick.shiftedIndex;
	}

	public int quantityDropped(Random random) {
		return 8;
	}
}
