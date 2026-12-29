package net.minecraft.src;

import java.util.Random;

public class BlockSand extends Block {
	public static boolean fallInstantly = false;
	public int stepID;

	public BlockSand(int blockID, int textureID, int stepID) {
		super(blockID, textureID, Material.sand);
		this.stepID = stepID;
	}

	protected BlockSand(int blockID, int textureID, int stepID, Material material) {
		super(blockID, textureID, material);
		this.stepID = stepID;
	}

	protected boolean isItemEfficient(ItemStack held) {
		return (held != null) && (held.itemID == Item.shovel.shiftedIndex
				|| held.itemID == Item.shovelDiamond.shiftedIndex);
	}

	public void compact(World world, int x, int y, int z) {
		int below = world.getBlockId(x, y - 1, z);
		if(below == this.stepID) {
			world.setBlockWithNotify(x, y - 1, z, this.blockID);
			world.setBlockWithNotify(x, y, z, this.stepID);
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
			EntityFallingSand var5 = new EntityFallingSand(var1, (float)var2 + 0.5F, (float)var3 + 0.5F, (float)var4 + 0.5F, this.blockID, this.stepID);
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

	public int tickRate() {
		return 3;
	}

	public static boolean canFallBelow(World var0, int var1, int var2, int var3) {
		int below = var0.getBlockId(var1, var2, var3);
		Block block = Block.blocksList[below];
		boolean var6 = below == 0
				|| below == Block.fire.blockID
				|| below == Block.snow.blockID
				|| block instanceof BlockClayBrick
				|| block instanceof BlockFallingStep
				|| block instanceof BlockStep
				|| block instanceof BlockTorch;
		if(var6) {
			return true;
		} else {
			Material var7 = Block.blocksList[below].material;
			return var7 == Material.water || var7 == Material.lava;
		}
	}

	public int idDroppedWhenFallingBroken(Random random) {
		return Item.sandChunk.shiftedIndex;
	}

	public int quantityDroppedWhenFallingBroken(Random random) {
		return 6;
	}

	@Override
	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return isItemEfficient(itemStack) ? Block.sand.blockID : Item.sandChunk.shiftedIndex;
	}

	@Override
	public int quantityDropped(ItemStack itemStack, Random random) {
		return isItemEfficient(itemStack) ? 1 : 6;
	}

	@Override
	public void dropBlockFromExplosion(World world, int x, int y, int z, int metadata) {
	}

	@Override
	public int quantityDroppedByExplosion(int metadata, Random random) {
		boolean drop = random.nextInt(2) == 0;
		if (!drop) return 0;
		return this.quantityDropped((ItemStack)null, random);
	}
}
