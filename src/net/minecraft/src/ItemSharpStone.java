package net.minecraft.src;

public class ItemSharpStone extends ItemChisel {
	private static Block[] blocksEffectiveAgainst = new Block[]{Block.oreCoal, Block.oreIron};

	public ItemSharpStone(int var1) {
		this(var1, 0, 2.0F, new Block[0]);
	}

	protected ItemSharpStone(int var1, int var2, float var3, Block[] effectiveAgainst) {
		super(var1, var2, var3, combine(blocksEffectiveAgainst, effectiveAgainst));
		this.maxDamage = 7;
	}

	private static Block[] combine(Block[] var0, Block[] var1) {
		Block[] var2 = new Block[var0.length + var1.length];
		System.arraycopy(var0, 0, var2, 0, var0.length);
		System.arraycopy(var1, 0, var2, var0.length, var1.length);
		return var2;
	}

	public boolean canHarvestBlock(Block block) {
		int blockID = block.blockID;
		return block instanceof BlockStone
				|| block instanceof BlockWeakStone
				|| blockID == Block.oreCoal.blockID
				|| blockID == Block.oreIron.blockID
				|| block instanceof BlockLooseBrick
				|| block instanceof BlockLooseBrickStep
				|| block instanceof BlockLog
				|| block instanceof BlockStrippedLog;
	}
}
