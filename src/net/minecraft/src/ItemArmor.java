package net.minecraft.src;

public class ItemArmor extends Item {
	private static final int[] damageReduceAmountArray = new int[]{3, 8, 6, 3};
	private static final int[] maxDamageArray = new int[]{80, 112, 240, 240, 528};
	public final int armorLevel;
	public final int armorType;
	public final int damageReduceAmount;
	public final int renderIndex;

	public ItemArmor(int var1, int armorLevel, int renderIndex, int armorType) {
		super(var1);
		this.armorLevel = armorLevel;
		this.armorType = armorType;
		this.renderIndex = renderIndex;
		this.damageReduceAmount = damageReduceAmountArray[armorType];
		this.maxDamage = maxDamageArray[armorLevel];
		this.maxStackSize = 1;
	}
}
