package net.minecraft.src;

import java.util.Random;

public class BlockClayOre extends BlockSand {
	public BlockClayOre(int blockID, int textureID) {
		super(blockID, textureID, -1);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		world.setBlockWithNotify(x, y, z, Block.sand.blockID);
	}

	@Override
	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Item.clay.shiftedIndex;
	}

	@Override
	public int quantityDropped(int var1, ItemStack var2, Random var3) {
		return 1;
	}

	@Override
	public int idDroppedByExplosion(int metadata, Random random) {
		return Block.sand.idDroppedByExplosion(metadata, random);
	}

	@Override
	public int quantityDroppedByExplosion(int metadata, Random random) {
		return Block.sand.quantityDroppedByExplosion(metadata, random);
	}
}
