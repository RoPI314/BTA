package net.minecraft.src;

public class ItemPointyStick extends ItemChisel {
	private static Block[] blocksEffectiveAgainst = new Block[]{Block.stone, Block.weakStone, Block.oreCoal, Block.oreIron, Block.looseBrick, Block.looseBrickStep};

	public ItemPointyStick(int var1) {
		super(var1, 0, 1.0F, blocksEffectiveAgainst);
		this.maxDamage = 1;
	}

	public boolean canHarvestBlock(Block var1) {
		int var2 = var1.blockID;
		return !(var1 instanceof BlockStone) && !(var1 instanceof BlockWeakStone) ? (var2 == Block.oreCoal.blockID ? true : (!(var1 instanceof BlockLooseBrick) && !(var1 instanceof BlockLooseBrickStep) ? var1 instanceof BlockLog || var1 instanceof BlockStrippedLog : true)) : true;
	}
}
