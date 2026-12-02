package net.minecraft.src;

public class ItemIronChisel extends ItemChisel {
	private static Block[] blocksEffectiveAgainst = new Block[]{Block.stone, Block.weakStone1, Block.weakStone2, Block.weakStone3, Block.weakStone4, Block.weakStone5, Block.weakStone6, Block.weakStone7, Block.weakStone8, Block.oreCoal, Block.oreIron, Block.looseBrick, Block.looseBrickStep, Block.wood, Block.strippedLog1, Block.strippedLog2, Block.strippedLog3, Block.strippedLog4, Block.strippedLog5, Block.stump, Block.stump2, Block.workbench};

	public ItemIronChisel(int var1) {
		super(var1, -1, 3.0F, blocksEffectiveAgainst);
		this.maxDamage = 49;
	}

	public boolean canHarvestBlock(Block var1) {
		int var2 = var1.blockID;
		return !(var1 instanceof BlockStone) && !(var1 instanceof BlockWeakStone) ? (var2 != Block.oreCoal.blockID && var2 != Block.oreIron.blockID ? (!(var1 instanceof BlockLooseBrick) && !(var1 instanceof BlockLooseBrickStep) ? (!(var1 instanceof BlockLog) && !(var1 instanceof BlockStrippedLog) ? var1 instanceof BlockStump : true) : true) : true) : true;
	}
}
