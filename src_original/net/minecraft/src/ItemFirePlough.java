package net.minecraft.src;

public class ItemFirePlough extends ItemKnitting {
	int knitting;
	int maxKnitting;

	public ItemFirePlough(int var1, int var2) {
		super(var1, var2);
		this.maxStackSize = 1;
		this.maxDamage = var2;
		this.maxKnitting = var2;
		this.knitting = 0;
	}

	public void onItemStackInit(ItemStack var1) {
		var1.itemDmg = this.maxKnitting;
	}

	public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, int var4, int var5, int var6, int var7) {
		var1.itemDmg = this.maxDamage - this.knitting;
		++this.knitting;
		if(this.knitting > this.maxKnitting) {
			this.ignite(var3, var4, var5, var6, var7);
			--var1.stackSize;
			if(var1.stackSize < 0) {
				var1.stackSize = 0;
			}

			var1.itemDmg = 0;
		}

		return true;
	}

	public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
		return var1;
	}

	protected void ignite(World var1, int var2, int var3, int var4, int var5) {
		if(var5 == 0) {
			--var3;
		} else if(var5 == 1) {
			++var3;
		} else if(var5 == 2) {
			--var4;
		} else if(var5 == 3) {
			++var4;
		} else if(var5 == 4) {
			--var2;
		} else if(var5 == 5) {
			++var2;
		}

		int var6 = var1.getBlockId(var2, var3, var4);
		if(var6 == 0) {
			var1.playSoundEffect((double)var2 + 0.5D, (double)var3 + 0.5D, (double)var4 + 0.5D, "fire.ignite", 1.0F, rand.nextFloat() * 0.4F + 0.8F);
			var1.setBlockWithNotify(var2, var3, var4, Block.permanentFire.blockID);
		}

	}
}
