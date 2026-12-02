package net.minecraft.src;

public class ItemAxe extends ItemTool {
	private static Block[] blocksEffectiveAgainst = new Block[]{Block.planks, Block.bookshelf, Block.chest, Block.wood, Block.strippedLog};

	public ItemAxe(int var1, int var2) {
		super(var1, 3, (float)var2, blocksEffectiveAgainst);
		this.maxDamage = 49;
	}
}
