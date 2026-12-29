package net.minecraft.src;

import java.util.Random;

public class BlockFallingStep extends BlockSand {
	public int fullBlockID;

	public BlockFallingStep(int var1, int var2, int var3) {
		super(var1, var2, var1);
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
		this.fullBlockID = var3;
	}

	protected BlockFallingStep(int blockID, int textureID, int fullBlockID, Material material) {
		super(blockID, textureID, blockID, material);
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
		this.fullBlockID = fullBlockID;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public void compact(World world, int x, int y, int z) {
		int var5 = world.getBlockId(x, y - 1, z);
		if(var5 == this.blockID) {
			world.setBlockWithNotify(x, y, z, 0);
			world.setBlockWithNotify(x, y - 1, z, this.fullBlockID);
		} else {
			world.scheduleBlockUpdate(x, y, z, this.blockID);
		}

	}

	public void onBlockAdded(World world, int x, int y, int z) {
		this.compact(world, x, y, z);
		this.tryToFall(world, x, y, z);
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		this.tryToFall(world, x, y, z);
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

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return isItemEfficient(itemStack) ? Block.sandStep.blockID : Item.sandChunk.shiftedIndex;
	}

	@Override
	public int quantityDropped(ItemStack itemStack, Random random) {
		return isItemEfficient(itemStack) ? 1 : 3;
	}

	@Override
	public int quantityDroppedByExplosion(int metadata, Random random) {
		boolean drop = random.nextInt(2) == 0;
		if (!drop) return 0;
		return this.quantityDropped((ItemStack)null, random);
	}

	@Override
	public int quantityDroppedWhenFallingBroken(Random random) {
		return 3;
	}
}
