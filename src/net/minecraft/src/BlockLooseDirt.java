package net.minecraft.src;

import java.util.Random;

public class BlockLooseDirt extends BlockSand {
	public BlockLooseDirt(int var1, int var2, int var3) {
		super(var1, var2, var3);
	}

	@Override
	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return isItemEfficient(itemStack) ? Block.looseDirt.blockID : Item.dirtChunk.shiftedIndex;
	}

	@Override
	public int idDroppedWhenFallingBroken(Random random) {
		return Item.dirtChunk.shiftedIndex;
	}
}
