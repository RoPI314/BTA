package net.minecraft.src;

public class ItemFirePlough extends ItemKnitting {

	public ItemFirePlough(int var1, int var2) {
		super(var1, var2);
	}

	public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, int var4, int var5, int var6, int var7) {
		if(var1.itemDmg <= 1) {
			this.ignite(var3, var4, var5, var6, var7);
			--var1.stackSize;
			if(var1.stackSize < 0) {
				var1.stackSize = 0;
			}

			var1.itemDmg = 0;
		} else {
			--var1.itemDmg;
		}

		return true;
	}

	public ItemStack onItemRightClick(ItemStack itemStack, World var2, EntityPlayer var3) {
		return itemStack;
	}

	protected void ignite(World world, int x, int y, int z, int side) {
		if(side == 0) {
			--y;
		} else if(side == 1) {
			++y;
		} else if(side == 2) {
			--z;
		} else if(side == 3) {
			++z;
		} else if(side == 4) {
			--x;
		} else if(side == 5) {
			++x;
		}

		int blockID = world.getBlockId(x, y, z);
		if(blockID == 0) {
			world.playSoundEffect((double)x + 0.5D, (double)y + 0.5D, (double)z + 0.5D, "fire.ignite", 1.0F, rand.nextFloat() * 0.4F + 0.8F);
			world.setBlockWithNotify(x, y, z, Block.permanentFire.blockID);
		}

	}
}