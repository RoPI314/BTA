package net.minecraft.src;

import java.util.Random;

public class BlockOre extends Block {
	// Tiles to the right of the base ore texture for each stone strength
	public static final int TEXTURE_STRIDE = 1;

	public final int strength;
	private final int baseOreID;

	public BlockOre(int blockID, int textureIndex, int strength, int baseOreID) {
		super(blockID, textureIndex + strength * TEXTURE_STRIDE, Material.rock);
		this.strength = strength;
		this.baseOreID = baseOreID;
	}

	public BlockOre(int blockID, int textureIndex) {
		this(blockID, textureIndex, 0, blockID);
	}

	// The strength-0 ore this block is a variant of (itself for the normal ore)
	public int getBaseOreID() {
		return this.baseOreID;
	}

	// The block ID for the base stone this ore belongs to
	public int getBaseStoneID() {
		if (this.strength == 1) return Block.deepslate.blockID;
		if (this.strength == 2) return Block.blackstone.blockID;
		return Block.stone.blockID;
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		int dropID = this.idDropped(metadata, player.getCurrentEquippedItem(), world.rand);
		if(dropID > 0) {
			this.dropItems(world, x, y, z, dropID, 1);
		}
		world.setBlockAndMetadata(x, y, z, BlockWeakStone.idForStrength(this.strength), BlockWeakStone.ORE_LEFTOVER_METADATA);	}

	public void onBlockDestroyedByExplosion(World world, int x, int y, int z, int metadata) {
		int baseStoneID = this.getBaseStoneID();
		Block baseStone = Block.blocksList[baseStoneID];
		if (baseStone == null) return;

		baseStone.onBlockDestroyedByExplosion(world, x, y, z, 0);
		// this.dropItems(world, x, y, z, this.idDropped(metadata, (ItemStack)null, world.rand), 1);
	}

	public int idDropped(int var1, ItemStack itemStack, Random random) {
		int base = this.baseOreID;
		boolean isCoal = base == Block.oreCoal.blockID;
		boolean isIron = base == Block.oreIron.blockID;
		boolean isDiamond = base == Block.oreDiamond.blockID;

		boolean pickaxe = (itemStack != null) && (itemStack.getItem() instanceof ItemPickaxe);

		int droppedID = 0;
		if (isCoal) {
			droppedID = Item.coalDust.shiftedIndex;
			if (pickaxe) {
				droppedID = Item.coal.shiftedIndex;
			}
		} else if (isIron) {
			droppedID = Item.ironDust.shiftedIndex;
			if (pickaxe) {
				droppedID = Item.ironChunk.shiftedIndex;
			}
		} else if (isDiamond) {
			droppedID = Item.diamond.shiftedIndex;
		}

		System.out.println("ore " + this.blockID + " base=" + this.baseOreID + " -> " + droppedID);
		return droppedID;
	}

	public int quantityDropped(Random random) {
		return 0;
	}
}
