package net.minecraft.src;

public class ItemArmor extends Item {
	// Armor levels. Plate uses DIAMOND, tanned leather uses LEATHER.
	public static final int LEATHER = 0, GOLD = 1, CHAIN = 2, IRON = 3, DIAMOND = 4, WOOL = 5, PADDING = 6;

	// Half armor points (4% damage reduction each): helmet, chestplate, leggings, boots
	private static final int[][] damageReduceAmountArray = new int[][]{
		{1, 3, 2, 1}, // leather
		{2, 5, 3, 1}, // gold
		{2, 5, 4, 1}, // chain
		{2, 6, 5, 2}, // iron
		{3, 8, 6, 3}, // diamond
		{1, 1, 1, 0}, // wool (no boots)
		{1, 3, 2, 0}  // padding (no boots)
	};
	// wool and padding durability are placeholders
	private static final int[] maxDamageArray = new int[]{80, 112, 240, 240, 528, 40, 60};
	public final int armorLevel;
	public final int armorType;
	public final int damageReduceAmount;
	public final int renderIndex;

	public ItemArmor(int var1, int armorLevel, int renderIndex, int armorType) {
		super(var1);
		this.addTag("minecraft:armor");

		switch (armorType) {
			case 0:
				this.addTag("minecraft:helmet"); break;
			case 1:
				this.addTag("minecraft:chestplate"); break;
			case 2:
				this.addTag("minecraft:leggings"); break;
			case 3:
				this.addTag("minecraft:boots"); break;
		}

		this.armorLevel = armorLevel;
		this.armorType = armorType;
		this.renderIndex = renderIndex;
		this.damageReduceAmount = damageReduceAmountArray[armorLevel][armorType];
		this.maxDamage = maxDamageArray[armorLevel];
		this.maxStackSize = 1;
	}
}
