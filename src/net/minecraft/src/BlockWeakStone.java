package net.minecraft.src;

import java.util.Random;

public class BlockWeakStone extends Block {
	public static final int MAX_LEVEL = 7;
	// Metadata of the weak stone left behind when an ore is mined
	public static final int ORE_LEFTOVER_METADATA = 3;
	public final int strength;

	public BlockWeakStone(int blockID, int textureIndex, int strength) {
		super(blockID, textureIndex - strength * 16, Material.rock);
		this.strength = strength;
	}

	public BlockWeakStone(int blockID, int textureIndex) {
		this(blockID, textureIndex, 0);
	}

	public BlockWeakStone(int blockID) {
		this(blockID, 118);
	}

	// The weak variant block for a stone layer: 0 stone, 1 deepslate, 2 blackstone
	public static int idForStrength(int strength) {
		if(strength == 1) {
			return Block.weakDeepslate.blockID;
		}
		if(strength == 2) {
			return Block.weakBlackstone.blockID;
		}
		return Block.weakStone.blockID;
	}

	@Override
	public int quantityDropped(int var1, ItemStack var2, Random var3) {
		return var1 < MAX_LEVEL ? 1 : 2;
	}

	@Override
	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return (metadata & 1) == 0 && metadata < MAX_LEVEL ? Item.looseStone.shiftedIndex : Item.gravelChunk.shiftedIndex;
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

	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		return this.blockIndexInTexture + metadata;
	}

	public int getBlockTextureFromSide(int side) {
		return this.getBlockTextureFromSideAndMetadata(side, 0);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		if(metadata < MAX_LEVEL) {
			world.setBlockAndMetadata(x, y, z, this.blockID, metadata + 1);
		}

	}
}
