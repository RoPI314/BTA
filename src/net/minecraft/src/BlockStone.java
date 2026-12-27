package net.minecraft.src;

import java.util.Random;

public class BlockStone extends Block {
	public final int strength;

	public BlockStone(int blockID, int textureIndex, int strength) {
		super(blockID, textureIndex, Material.rock);
		this.strength = strength;
	}

	public BlockStone(int blockID, int textureIndex) {
		this(blockID, textureIndex, 0);
	}

	protected int getWeakVariantID() {
		if(this.strength == 1) {
			return Block.weakDeepslate.blockID;
		}
		if(this.strength == 2) {
			return Block.weakBlackstone.blockID;
		}
		return Block.weakStone.blockID;
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		world.setBlockAndMetadata(x, y, z, this.getWeakVariantID(), 0);
	}

	@Override
	public void dropBlockFromExplosion(World world, int x, int y, int z, int metadata) {
	}

	@Override
	public int idDroppedByExplosion(int metadata, Random random) {
		return Item.looseStone.shiftedIndex;
	}

	@Override
	public int quantityDroppedByExplosion(int metadata, Random random) {
		boolean drop = random.nextInt(2) == 0;
		if (!drop) return 0;
		return 2 + random.nextInt(3);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Item.gravelChunk.shiftedIndex;
	}

	public int quantityDropped(Random random) {
		return 1;
	}
}
