package net.minecraft.src;

import java.util.Random;

public class BlockFallingStep extends BlockSand {
	public int fullBlockID;

	public BlockFallingStep(int var1, int var2, int var3) {
		super(var1, var2, var1);
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
		this.fullBlockID = var3;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public int quantityDropped(Random var1) {
		return 3;
	}

	public void compact(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockId(var2, var3 - 1, var4);
		if(var5 == this.blockID) {
			var1.setBlockWithNotify(var2, var3, var4, 0);
			var1.setBlockWithNotify(var2, var3 - 1, var4, this.fullBlockID);
		} else {
			var1.scheduleBlockUpdate(var2, var3, var4, this.blockID);
		}

	}

	public void onBlockAdded(World var1, int var2, int var3, int var4) {
		this.compact(var1, var2, var3, var4);
		this.tryToFall(var1, var2, var3, var4);
	}

	public void onNeighborBlockChange(World var1, int var2, int var3, int var4, int var5) {
		this.tryToFall(var1, var2, var3, var4);
	}

	private void tryToFall(World var1, int var2, int var3, int var4) {
		if(canFallBelow(var1, var2, var3 - 1, var4) && var3 >= 0) {
			EntityFallingStep var5 = new EntityFallingStep(var1, (float)var2 + 0.5F, (float)var3 + 0.5F, (float)var4 + 0.5F, this.blockID, this.fullBlockID);
			if(fallInstantly) {
				while(!var5.isDead) {
					var5.onUpdate();
				}
			} else {
				var1.spawnEntityInWorld(var5);
			}
		} else {
			this.compact(var1, var2, var3, var4);
		}

	}
}
