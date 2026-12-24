package net.minecraft.src;

public class ItemAxe extends ItemTool {
	private static Block[] blocksEffectiveAgainst = new Block[]{Block.planks, Block.bookshelf, Block.chest, Block.wood, Block.strippedLog};

	public ItemAxe(int var1, int material) {
		super(var1, 3, (float)material, blocksEffectiveAgainst);
		this.addTag("minecraft:axe");

		if (material == 0) { // Gold
			this.maxDamage = 31;
		} else if (material == 1) { // Stone
			this.maxDamage = 49;
		} else if (material == 2) { // Iron
			this.maxDamage = 499;
		} else if (material == 3) { // Diamond
			this.maxDamage = 1560;
		}
	}

	public int getMaxDamage() {
		return this.maxDamage;
	}
}
