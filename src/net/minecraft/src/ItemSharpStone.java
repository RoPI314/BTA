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

	public boolean canHarvestBlock(Block var1) {
		int var2 = var1.blockID;
		return var1 instanceof BlockStone || var1 instanceof BlockWeakStone || var2 == Block.oreCoal.blockID || var2 == Block.oreIron.blockID || var1 instanceof BlockLooseBrick || var1 instanceof BlockLooseBrickStep || var1 instanceof BlockLog || var1 instanceof BlockStrippedLog;
	}
}
