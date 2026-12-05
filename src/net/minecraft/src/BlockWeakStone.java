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
	public int idDropped(int var1, ItemStack var2, Random var3) {
		return (var1 & 1) == 0 && var1 < MAX_LEVEL ? Item.looseStone.shiftedIndex : Item.gravelChunk.shiftedIndex;
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.looseStone.shiftedIndex, var6);
	}

	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		return this.blockIndexInTexture + metadata;
	}

	public int getBlockTextureFromSide(int var1) {
		return this.getBlockTextureFromSideAndMetadata(var1, 0);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		if(metadata < MAX_LEVEL) {
			world.setBlockAndMetadata(x, y, z, this.blockID, metadata + 1);
		}

	}
}
