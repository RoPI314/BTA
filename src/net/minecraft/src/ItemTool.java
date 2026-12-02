package net.minecraft.src;

public class ItemTool extends Item {
	protected Block[] blocksEffectiveAgainst;
	protected float efficiencyOnProperMaterial;
	protected int damageVsEntity;
	protected double toolMaterial;

	public ItemTool(int var1, int var2, float var3) {
		this(var1, var2, var3, new Block[0]);
	}

	public ItemTool(int var1, int var2, float var3, Block[] var4) {
		super(var1);
		this.efficiencyOnProperMaterial = 4.0F;
		this.toolMaterial = (double)var3;
		this.blocksEffectiveAgainst = var4;
		this.maxStackSize = 1;
		this.maxDamage = 32 << (int)var3;
		if(var3 == 3.0F) {
			this.maxDamage *= 4;
		}

		this.efficiencyOnProperMaterial = (var3 + 1.0F) * 4.0F;
		this.damageVsEntity = var2 + (int)var3;
	}

	public float getStrVsBlock(ItemStack var1, Block var2) {
		Block[] var3 = this.blocksEffectiveAgainst;
		int var4 = var3.length;

		for(int var5 = 0; var5 < var4; ++var5) {
			Block var6 = var3[var5];
			if(var6 == var2) {
				return this.efficiencyOnProperMaterial;
			}
		}

		return 1.0F;
	}

	public void hitEntity(ItemStack var1, EntityLiving var2) {
		var1.damageItem(2);
	}

	public void onBlockDestroyed(ItemStack var1, int var2, int var3, int var4, int var5) {
		var1.damageItem(1);
	}

	public int getDamageVsEntity(Entity var1) {
		return this.damageVsEntity;
	}

	public boolean isFull3D() {
		return true;
	}
}
