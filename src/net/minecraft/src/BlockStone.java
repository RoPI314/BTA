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

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		world.setBlockAndMetadata(x, y, z, this.getWeakVariantID(), 0);
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.looseStone.shiftedIndex, var6);
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return Item.gravelChunk.shiftedIndex;
	}

	public int quantityDropped(Random var1) {
		return 1;
	}
}
