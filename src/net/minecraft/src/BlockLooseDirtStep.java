package net.minecraft.src;

import java.util.Random;

public class BlockLooseDirtStep extends BlockFallingStep {
	public BlockLooseDirtStep(int var1, int var2, int var3) {
		super(var1, var2, var3);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return isItemEfficient(itemStack) ? Block.looseDirtStep.blockID : Item.dirtChunk.shiftedIndex;
	}

	@Override
	public int idDroppedWhenFallingBroken(Random random) {
		return Item.dirtChunk.shiftedIndex;
	}
}
