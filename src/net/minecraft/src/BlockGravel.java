package net.minecraft.src;

import java.util.Random;

public class BlockGravel extends BlockSand {
	public BlockGravel(int var1, int var2, int var3) {
		super(var1, var2, var3);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		// flint only with a shovel; bare hands always give the full block
		if(isItemEfficient(itemStack)) {
			return randomg.nextInt(10) == 0 ? Item.flint.shiftedIndex : Block.gravel.blockID;
		}
		return Item.gravelChunk.shiftedIndex;
	}

	@Override
	public int idDroppedWhenFallingBroken(Random random) {
		return Item.gravelChunk.shiftedIndex;
	}
}