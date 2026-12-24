package net.minecraft.src;

public class ItemSword extends Item {
	private int weaponDamage;

	public ItemSword(int var1, int material) {
		super(var1);
		this.addTag("minecraft:sword");
		this.maxStackSize = 1;

		if (material == 0) { // Gold
			this.maxDamage = 31;
		} else if (material == 1) { // Stone
			this.maxDamage = 49;
		} else if (material == 2) { // Iron
			this.maxDamage = 499;
		} else if (material == 3) { // Diamond
			this.maxDamage = 1560;
		}

		this.weaponDamage = 2 + material * 2;
	}

	public float getStrVsBlock(ItemStack var1, Block var2) {
		return 1.5F;
	}

	public void hitEntity(ItemStack var1, EntityLiving var2) {
		var1.damageItem(1);
	}

	public void onBlockDestroyed(ItemStack var1, int var2, int var3, int var4, int var5) {
		var1.damageItem(2);
	}

	public int getDamageVsEntity(Entity var1) {
		return this.weaponDamage;
	}

	public boolean isFull3D() {
		return true;
	}
}
