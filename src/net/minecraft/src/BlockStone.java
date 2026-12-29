package net.minecraft.src;

import java.util.Random;

public class BlockStone extends Block {
	// Metadata of stone that has taken its first chip
	public static final int CRACKED = 1;

	public final int strength;

	public BlockStone(int blockID, int textureIndex, int strength) {
		super(blockID, textureIndex, Material.rock);
		this.strength = strength;
	}

	public BlockStone(int blockID, int textureIndex) {
		this(blockID, textureIndex, 0);
	}

	protected int getWeakVariantID() {
		return BlockWeakStone.idForStrength(this.strength);
	}

	@Override
	public float blockStrength(EntityPlayer player) {
		return BlockWeakStone.miningSpeed(player, this.hardness, BlockWeakStone.pickLevelForLayer(this.strength), true);
	}

	@Override
	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		ItemStack held = player.getCurrentEquippedItem();
		boolean cracked = metadata == CRACKED;
		int stone = BlockWeakStone.rockForStrength(this.strength);
		int gravel = Item.gravelChunk.shiftedIndex;

		// Good enough pickaxe: the whole block breaks at once
		if (BlockWeakStone.canBreakOutright(held, this.strength)) {
			this.drop(world, x, y, z, stone, 1, side);
			this.drop(world, x, y, z, BlockWeakStone.cobblestoneForStrength(this.strength), 1, side);
			if (!cracked) this.drop(world, x, y, z, gravel, 1, side);
			return;
		}

		// Stone pickaxe on the top layer skips ahead
		if (this.strength == 0 && BlockWeakStone.isStonePick(held)) {
			world.setBlockAndMetadata(x, y, z, this.getWeakVariantID(), cracked ? 0 : 4);
			this.drop(world, x, y, z, stone, cracked ? 1 : 3, side);
			if (!cracked) this.drop(world, x, y, z, gravel, 1, side);
			return;
		}

		if (!cracked) {
			world.setBlockAndMetadata(x, y, z, this.blockID, CRACKED);
			this.drop(world, x, y, z, gravel, 1, side);
		} else {
			world.setBlockAndMetadata(x, y, z, this.getWeakVariantID(), 0);
			if (BlockWeakStone.isEffectiveChisel(held, this.strength)) {
				this.drop(world, x, y, z, stone, 1, side);
			}
		}
	}

	private void drop(World world, int x, int y, int z, int itemID, int quantity, int side) {
		if (!world.multiplayerWorld) this.dropItems(world, x, y, z, itemID, quantity, side);
	}

	// All drops are handled in onBlockDestroyedByPlayer
	@Override
	public void harvestBlock(World world, ItemStack itemStack, int x, int y, int z, int metadata, int side) {
	}

	@Override
	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		// One tile to the right is the chipped stone
		return metadata == CRACKED ? this.blockIndexInTexture + 1 : this.blockIndexInTexture;
	}

	@Override
	public void dropBlockFromExplosion(World world, int x, int y, int z, int metadata) {
	}

	@Override
	public int idDroppedByExplosion(int metadata, Random random) {
		return BlockWeakStone.rockForStrength(this.strength);
	}

	@Override
	public int quantityDroppedByExplosion(int metadata, Random random) {
		boolean drop = random.nextInt(2) == 0;
		if (!drop) return 0;
		return 2 + random.nextInt(3);
	}
}
