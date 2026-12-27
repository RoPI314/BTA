package net.minecraft.src;

import java.util.Random;

public class BlockGrass extends Block {
	protected BlockGrass(int var1) {
		super(var1, Material.grass);
		this.blockIndexInTexture = 3;
		this.setTickOnLoad(true);
	}

	protected boolean isItemEfficient(ItemStack held) {
		return (held != null) && (held.itemID == Item.shovel.shiftedIndex
				|| held.itemID == Item.shovelDiamond.shiftedIndex);
	}

	public int getBlockTexture(IBlockAccess blockAccess, int x, int y, int z, int side) {
		if(side == 1) {
			return 0;
		} else if(side == 0) {
			return 2;
		} else {
			Material var6 = blockAccess.getBlockMaterial(x, y + 1, z);
			return var6 != Material.snow && var6 != Material.craftedSnow ? 3 : 68;
		}
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
		if(world.getBlockLightValue(x, y + 1, z) < 4 && world.getBlockMaterial(x, y + 1, z).getCanBlockGrass()) {
			if(random.nextInt(4) != 0) {
				return;
			}

			world.setBlockWithNotify(x, y, z, Block.dirt.blockID);
		} else if(world.getBlockLightValue(x, y + 1, z) >= 9) {
			int var6 = x + random.nextInt(3) - 1;
			int var7 = y + random.nextInt(5) - 3;
			int var8 = z + random.nextInt(3) - 1;
			if(world.getBlockId(var6, var7, var8) == Block.dirt.blockID && world.getBlockLightValue(var6, var7 + 1, var8) >= 4 && !world.getBlockMaterial(var6, var7 + 1, var8).getCanBlockGrass()) {
				world.setBlockWithNotify(var6, var7, var8, Block.grass.blockID);
			}
		}

	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return isItemEfficient(itemStack) ? Block.looseDirt.blockID : Item.dirtChunk.shiftedIndex;
	}

	@Override
	public int quantityDropped(ItemStack itemStack, Random random) {
		return isItemEfficient(itemStack) ? 1 : 6;
	}
}
