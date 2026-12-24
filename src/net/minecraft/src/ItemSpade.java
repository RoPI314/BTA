package net.minecraft.src;

public class ItemSpade extends ItemTool {
	private static Block[] blocksEffectiveAgainst = new Block[]{
			Block.grass,
			Block.snow,
			Block.blockSnow,
			Block.blockClay, Block.clayOre,
			Block.dirt, Block.looseDirt, Block.looseDirtStep,
			Block.sand, Block.sandStep,
			Block.gravel, Block.gravelStep
	};

	public ItemSpade(int var1, int var2) {
		super(var1, 1, (float)var2, blocksEffectiveAgainst);
		this.addTag("minecraft:shovel");
		if(var2 == 1) {
			this.maxDamage = 49;
		}
	}

	public boolean canHarvestBlock(Block var1) {
		return var1 == Block.snow ? true : var1 == Block.blockSnow;
	}
}
