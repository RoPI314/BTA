package net.minecraft.src;

import java.util.Random;

public class BlockLooseCobblestone extends BlockSand {
	public final int strength;

	public BlockLooseCobblestone(int blockID, int strength, int stepID) {
		super(blockID, 228 - strength * 16, stepID, Material.rock);
		this.strength = strength;
	}

	@Override
	public float blockStrength(EntityPlayer player) {
		return BlockWeakStone.miningSpeed(player, this.hardness, 0, true);
	}

	// Always drops itself
	@Override
	public int idDropped(int metadata, ItemStack itemStack, Random random) {
		return this.blockID;
	}

	@Override
	public int quantityDropped(int metadata, ItemStack itemStack, Random random) {
		return 1;
	}

	@Override
	public int idDroppedWhenFallingBroken(Random random) {
		return this.blockID;
	}

	@Override
	public int quantityDroppedWhenFallingBroken(Random random) {
		return 1;
	}

	@Override
	public int idDroppedByExplosion(int metadata, Random random) {
		return BlockWeakStone.rockForStrength(this.strength);
	}

	@Override
	public int quantityDroppedByExplosion(int metadata, Random random) {
		return random.nextInt(2) == 0 ? 0 : 2 + random.nextInt(3);
	}
}
