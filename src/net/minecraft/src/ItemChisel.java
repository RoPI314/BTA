package net.minecraft.src;

import java.util.ArrayList;

public class ItemChisel extends ItemTool {
	private Block[] effectiveBlocks;

	public ItemChisel(int var1, int var2, float var3, Block[] var4) {
		super(var1, var2, var3, mergeBlocks(var4));
		this.addTag("bta:chisel");
		this.effectiveBlocks = mergeBlocks(var4);
		this.damageVsEntity = var2 + (int)var3;
		this.efficiencyOnProperMaterial = var3 + 1.0F;
	}

	private static Block[] mergeBlocks(Block[] var0) {
		Block[] var1 = new Block[]{Block.stone, Block.deepslate, Block.blackstone, Block.weakStone, Block.weakDeepslate, Block.weakBlackstone, Block.looseBrick, Block.looseBrickStep, Block.wood, Block.strippedLog};
		if(var0 == null) {
			return var1;
		}

		ArrayList var2 = new ArrayList();
		for(int var3 = 0; var3 < var1.length; ++var3) {
			var2.add(var1[var3]);
		}

		for(int var4 = 0; var4 < var0.length; ++var4) {
			if(!var2.contains(var0[var4])) {
				var2.add(var0[var4]);
			}
		}

		return (Block[])var2.toArray(new Block[0]);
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
