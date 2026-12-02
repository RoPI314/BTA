package net.minecraft.src;

public class ItemIronChisel extends ItemSharpStone {
	// Only what the iron chisel adds on top of the sharp stone's blocks
	private static Block[] blocksEffectiveAgainst = new Block[]{Block.stump, Block.workbench};

	public ItemIronChisel(int var1) {
		super(var1, -1, 3.0F, blocksEffectiveAgainst);
		this.maxDamage = 49;
	}

	public boolean canHarvestBlock(Block block) {
		return super.canHarvestBlock(block) || block instanceof BlockStump;
	}
}
