package net.minecraft.src;

import java.util.Random;

public class BlockSnowBlock extends Block {
	protected BlockSnowBlock(int var1, int var2) {
		super(var1, var2, Material.craftedSnow);
		this.setTickOnLoad(true);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Item.snowball.shiftedIndex;
	}

	public int quantityDropped(Random random) {
		return 4;
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
		if(world.getSavedLightValue(EnumSkyBlock.Block, x, y, z) > 11) {
			this.dropBlockAsItem(world, (ItemStack)null, x, y, z, world.getBlockMetadata(x, y, z));
			world.setBlockWithNotify(x, y, z, 0);
		}

	}
}
