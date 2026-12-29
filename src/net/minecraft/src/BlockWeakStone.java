package net.minecraft.src;

import java.util.Random;

public class BlockWeakStone extends Block {
	public static final int MAX_LEVEL = 15;
	// First of the crack overlay tiles (uses 7 of the breaking stages)
	public static final int FIRST_CRACK_TEXTURE = 240;
	// Metadata of the weak stone left behind when an ore is mined (2 loose stones remain)
	public static final int ORE_LEFTOVER_METADATA = 4;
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
		if (strength == 1) return Block.weakDeepslate.blockID;
		if (strength == 2) return Block.weakBlackstone.blockID;
		return Block.weakStone.blockID;
	}

	// The loose rock dropped by each stone layer
	public static int rockForStrength(int strength) {
		if (strength == 1) return Item.looseDeepslate.shiftedIndex;
		if (strength == 2) return Item.looseBlackstone.shiftedIndex;
		return Item.looseStone.shiftedIndex;
	}

	public static int cobblestoneForStrength(int strength) {
		if (strength == 1) return Block.looseCobblestoneDeepslate.blockID;
		if (strength == 2) return Block.looseCobblestoneBlackstone.blockID;
		return Block.looseCobblestone.blockID;
	}

	// ---- Tool rules, shared with BlockStone ----

	public static boolean isStonePick(ItemStack held) {
		return held != null && held.getItem() == Item.pickaxeStone;
	}

	public static boolean canBreakOutright(ItemStack held, int strength) {
		if (held == null) return false;
		if (held.getItem() == Item.pickaxeDiamond) return true;
		return held.getItem() == Item.pickaxeSteel && strength < 2;
	}

	public static boolean isEffectiveChisel(ItemStack held, int strength) {
		if (held == null) return false;
		if (held.getItem() == Item.sharpStone) return strength == 0;
		return held.getItem() == Item.ironChisel && strength < 2;
	}

	// ---- BTW mining speed ----

	// Pickaxe level a stone layer needs to be mined efficiently
	public static int pickLevelForLayer(int strength) {
		return strength == 0 ? 0 : strength + 1;
	}

	// Fraction of the block removed per tick. BTW divides by 30 with a suitable tool, 200 otherwise
	public static float miningSpeed(EntityPlayer player, float hardness, int needed, boolean chiselsWork) {
		ItemStack held = player.getCurrentEquippedItem();
		Item item = held == null ? null : held.getItem();
		float speed = 1.0F;
		int level = -1; // not a suitable tool
		if (item == Item.pickaxeWood) { speed = 1.01F; level = 0; }
		else if (item == Item.pickaxeStone) { speed = 1.01F; level = 1; }
		else if (item == Item.pickaxeSteel) { speed = 6.0F; level = 2; }
		else if (item == Item.pickaxeDiamond) { speed = 8.0F; level = 3; }
		else if (item == Item.pickaxeGold) { speed = 12.0F; level = 0; }
		else if (item == Item.sharpStone && chiselsWork) { speed = 0.505F; level = 1; }
		else if (item == Item.ironChisel && chiselsWork) { speed = 1.0F; level = 2; }

		boolean suitable = level >= needed;
		if (!suitable) speed = 1.0F;
		if (player.isInsideOfMaterial(Material.water)) speed /= 5.0F;
		if (!player.onGround) speed /= 5.0F;

		return speed / hardness / (suitable ? 30.0F : 200.0F);
	}

	@Override
	public float blockStrength(EntityPlayer player) {
		return this.blockStrength(player, 0);
	}

	@Override
	public float blockStrength(EntityPlayer player, int metadata) {
		// Chisels stop being effective once only gravel is left
		return miningSpeed(player, this.hardness, pickLevelForLayer(this.strength), metadata < 8);
	}

	@Override
	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		ItemStack held = player.getCurrentEquippedItem();
		int stone = rockForStrength(this.strength);
		int gravel = Item.gravelChunk.shiftedIndex;

		if (canBreakOutright(held, this.strength)) {
			if (metadata < 8) this.drop(world, x, y, z, stone, 8 - metadata / 2, side);
			else this.drop(world, x, y, z, gravel, metadata < 12 ? 2 : 1, side);
			return;
		}

		// Stone pickaxe on the top layer: break and pay out what is left
		if (this.strength == 0 && isStonePick(held)) {
			if (metadata < 8) this.drop(world, x, y, z, stone, 4 - metadata / 2, side);
			this.drop(world, x, y, z, gravel, metadata < 12 ? 2 : 1, side);
			return;
		}

		boolean chisel = isEffectiveChisel(held, this.strength);

		if (metadata < MAX_LEVEL) {
			int next = metadata + 1;
			world.setBlockAndMetadata(x, y, z, this.blockID, next);
			if (chisel) {
				if (next <= 8 && next % 2 == 0) this.drop(world, x, y, z, stone, 1, side);
				else if (next == 12) this.drop(world, x, y, z, gravel, 1, side);
			}
		} else if (chisel || isStonePick(held) || (held != null && held.getItem() == Item.pickaxeSteel)) {
			this.drop(world, x, y, z, gravel, 1, side);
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
	public void dropBlockFromExplosion(World world, int x, int y, int z, int metadata) {
	}

	@Override
	public int idDroppedByExplosion(int metadata, Random random) {
		return rockForStrength(this.strength);
	}

	@Override
	public int quantityDroppedByExplosion(int metadata, Random random) {
		boolean drop = random.nextInt(2) == 0;
		if (!drop) return 0;
		return 2 + random.nextInt(3);
	}

	@Override
	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		// blockIndexInTexture is this layer's smooth stone: +2 damaged, +3 harder damaged
		return this.blockIndexInTexture + (metadata < 8 ? 2 : 3);
	}

	@Override
	public int getBlockTextureFromSide(int side) {
		return this.getBlockTextureFromSideAndMetadata(side, 0);
	}

	// Crack overlay, restarting when the harder stage begins at metadata 8
	@Override
	public int getOverlayTexture(IBlockAccess blockAccess, int x, int y, int z) {
		int step = blockAccess.getBlockMetadata(x, y, z) % 8;
		if (step == 0) return -1; // metadata 0 and 8 have no cracks yet
		return FIRST_CRACK_TEXTURE + step - 1;
	}
}
