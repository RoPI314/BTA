package net.minecraft.src;

import java.util.Random;

public class BlockGravelStep extends BlockFallingStep {
	public BlockGravelStep(int var1, int var2, int var3) {
		super(var1, var2, var3);
	}

	public int idDropped(int var1, ItemStack held, Random random) {
		return isItemEfficient(held) ? Block.gravelStep.blockID : Item.gravelChunk.shiftedIndex;
	}

	@Override
	public int idDroppedWhenFallingBroken(Random random) {
		return Item.gravelChunk.shiftedIndex;
	}
}
