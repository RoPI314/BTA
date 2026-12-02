package net.minecraft.src;

public class ItemChisel extends ItemTool {
	private Block[] effectiveBlocks;

	public ItemChisel(int var1, int var2, float var3, Block[] var4) {
		super(var1, var2, var3, var4);
		this.effectiveBlocks = var4;
		this.damageVsEntity = var2 + (int)var3;
		this.efficiencyOnProperMaterial = var3 + 1.0F;
	}

	public float getStrVsBlock(ItemStack var1, Block var2) {
		Block[] var3 = this.effectiveBlocks;
		int var4 = var3.length;

		for(int var5 = 0; var5 < var4; ++var5) {
			Block var6 = var3[var5];
			if(var6 == var2) {
				if(this.toolMaterial == 3.0D && var2 instanceof BlockStump) {
					return 1000000.0F;
				}

				return this.efficiencyOnProperMaterial;
			}
		}

		return 1.0F;
	}

	public void hitEntity(ItemStack var1, EntityLiving var2) {
		var1.damageItem(1);
	}
}
