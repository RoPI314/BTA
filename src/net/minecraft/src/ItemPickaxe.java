package net.minecraft.src;

public class ItemPickaxe extends ItemTool {
	private static Block[] blocksEffectiveAgainst = new Block[]{
			Block.cobblestone, Block.cobblestoneMossy,
			Block.stairDouble, Block.stairSingle,
			Block.stone, Block.deepslate, Block.blackstone,
			Block.weakStone, Block.weakDeepslate, Block.weakBlackstone,
			Block.brick, Block.brickOvenIdle, Block.brickOvenActive, Block.looseBrick, Block.looseBrickStep,
			Block.blockSteel,
			Block.oreCoal, Block.oreIron, Block.oreGold, Block.oreDiamond, Block.oreRedstone, Block.oreRedstoneGlowing,
			Block.oreCoalDeepslate, Block.oreIronDeepslate, Block.oreGoldDeepslate, Block.oreDiamondDeepslate, Block.oreRedstoneDeepslate, Block.oreRedstoneDeepslateGlowing,
			Block.oreCoalBlackstone, Block.oreIronBlackstone, Block.oreGoldBlackstone, Block.oreDiamondBlackstone, Block.oreRedstoneBlackstone, Block.oreRedstoneBlackstoneGlowing,
			Block.blockGold,
			Block.blockDiamond,
			Block.ice,
			Block.looseCobblestone, Block.looseCobblestoneDeepslate, Block.looseCobblestoneBlackstone,
			Block.looseCobblestoneStep, Block.looseCobblestoneDeepslateStep, Block.looseCobblestoneBlackstoneStep
	};

	private int harvestLevel;

	public ItemPickaxe(int itemID, int material) {
		super(itemID, 2, (float)material, blocksEffectiveAgainst);
		this.addTag("minecraft:pickaxe");
		this.harvestLevel = material;
	}

	// Minimum pickaxe level needed for each stone layer: stone, deepslate, blackstone
	// (levels: 0 wood/gold, 1 stone, 2 iron, 3 diamond)
	private static final int[] LAYER_REQUIREMENT = new int[]{0, 2, 3};

	private static int layerOf(Block block) {
		int strength = 0;
		if(block instanceof BlockStone) {
			strength = ((BlockStone)block).strength;
		} else if(block instanceof BlockWeakStone) {
			strength = ((BlockWeakStone)block).strength;
		} else if(block instanceof BlockRedstoneOre) {
			strength = ((BlockRedstoneOre)block).strength;
		} else if(block instanceof BlockOre) {
			strength = ((BlockOre)block).strength;
		}

		return strength < LAYER_REQUIREMENT.length ? strength : LAYER_REQUIREMENT.length - 1;
	}

	// Level needed by the block itself, regardless of which layer it is in
	private static int blockRequirement(Block block) {
		if(block == Block.obsidian) {
			return 3;
		}
		if(block == Block.blockDiamond || block == Block.blockGold) {
			return 2;
		}
		if(block == Block.blockSteel) {
			return 1;
		}
		if(block instanceof BlockRedstoneOre) {
			return 2;
		}
		if(block instanceof BlockOre) {
			int base = ((BlockOre)block).getBaseOreID();
			if(base == Block.oreDiamond.blockID || base == Block.oreGold.blockID) {
				return 2;
			}
			if(base == Block.oreIron.blockID) {
				return 1;
			}
		}

		return 0;
	}

	public boolean canHarvestBlock(Block block) {
		int required = Math.max(blockRequirement(block), LAYER_REQUIREMENT[layerOf(block)]);
		return this.harvestLevel >= required && (block.material == Material.rock || block.material == Material.iron);
	}
}
