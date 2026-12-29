package net.minecraft.src;

import java.util.ArrayList;
import java.util.Random;

public class Block {
	public static final StepSound soundPowderFootstep = new StepSound("stone", 1.0F, 1.0F);
	public static final StepSound soundWoodFootstep = new StepSound("wood", 1.0F, 1.0F);
	public static final StepSound soundGravelFootstep = new StepSound("gravel", 1.0F, 1.0F);
	public static final StepSound soundGrassFootstep = new StepSound("grass", 1.0F, 1.0F);
	public static final StepSound soundStoneFootstep = new StepSound("stone", 1.0F, 1.0F);
	public static final StepSound soundMetalFootstep = new StepSound("stone", 1.0F, 1.5F);
	public static final StepSound soundGlassFootstep = new StepSoundGlass("stone", 1.0F, 1.0F);
	public static final StepSound soundClothFootstep = new StepSound("cloth", 1.0F, 1.0F);
	public static final StepSound soundSandFootstep = new StepSoundSand("sand", 1.0F, 1.0F);

	public static final Block[] blocksList = new Block[256];
	public static final boolean[] tickOnLoad = new boolean[256];
	public static final boolean[] opaqueCubeLookup = new boolean[256];
	public static final boolean[] isBlockContainer = new boolean[256];
	public static final int[] lightOpacity = new int[256];
	public static final boolean[] canBlockGrass = new boolean[256];
	public static final int[] lightValue = new int[256];

	public static final Block stone = (new BlockStone(1, 224, 0)).setHardness(2.25F).setResistance(10.0F).setStepSound(soundStoneFootstep).setBlockName("stone");
	public static final BlockGrass grass = (BlockGrass)(new BlockGrass(2)).setHardness(1.2F).setStepSound(soundGrassFootstep).setBlockName("grass");
	public static final Block dirt = (new BlockDirt(3, 2)).setHardness(1.0F).setStepSound(soundGravelFootstep).setBlockName("dirt");
	public static final Block cobblestone = (new Block(4, 16, Material.rock)).setHardness(7.0F).setResistance(10.0F).setStepSound(soundStoneFootstep).setBlockName("cobblestone");
	public static final Block planks = (new Block(5, 4, Material.wood)).setHardness(3.2F).setResistance(5.0F).setStepSound(soundWoodFootstep).setBlockName("planks");
	public static final Block sapling = (new BlockSapling(6, 119)).setHardness(0.0F).setStepSound(soundGrassFootstep).setBlockName("sapling");
	public static final Block bedrock = (new Block(7, 17, Material.rock)).setHardness(-1.0F).setResistance(6000000.0F).setStepSound(soundStoneFootstep).setBlockName("bedrock");

	public static final Block waterMoving = (new BlockFlowing(8, Material.water)).setHardness(100.0F).setLightOpacity(3).setBlockName("water_moving");
	public static final Block waterStill = (new BlockStationary(9, Material.water)).setHardness(100.0F).setLightOpacity(3).setBlockName("water_still");
	public static final Block lavaMoving = (new BlockFlowing(10, Material.lava)).setHardness(0.0F).setLightValue(1.0F).setLightOpacity(255).setBlockName("lava_moving");
	public static final Block lavaStill = (new BlockStationary(11, Material.lava)).setHardness(100.0F).setLightValue(1.0F).setLightOpacity(255).setBlockName("lava_still");

	public static final Block sand = (new BlockSand(12, 18, 106)).setHardness(1.0F).setStepSound(soundSandFootstep).setBlockName("sand");
	public static final Block gravel = (new BlockGravel(13, 19, 107)).setHardness(1.2F).setStepSound(soundGravelFootstep).setBlockName("gravel");

	public static final Block oreGold = (new BlockOre(14, 231)).setHardness(3.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("ore_gold");
	public static final Block oreIron = (new BlockOre(15, 230)).setHardness(3.0F).setResistance(6.0F).setStepSound(soundStoneFootstep).setBlockName("ore_iron");
	public static final Block oreCoal = (new BlockOre(16, 229)).setHardness(3.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("ore_coal");

	public static final Block wood = (new BlockLog(17, 20)).setHardness(3.2F).setStepSound(soundWoodFootstep).setBlockName("wood");
	public static final BlockLeaves leaves = (BlockLeaves)(new BlockLeaves(18, 52)).setHardness(0.2F).setLightOpacity(1).setStepSound(soundGrassFootstep).setBlockName("leaves");
	public static final Block sponge = (new BlockSponge(19)).setHardness(0.6F).setStepSound(soundGrassFootstep).setBlockName("sponge");
	public static final Block glass = (new BlockGlass(20, 49, Material.glass, false)).setHardness(0.3F).setStepSound(soundGlassFootstep).setBlockName("glass");

	public static final Block clothRed = null;
	public static final Block clothOrange = null;
	public static final Block clothYellow = null;
	public static final Block clothChartreuse = null;
	public static final Block clothGreen = null;
	public static final Block clothSpringGreen = null;
	public static final Block clothCyan = null;
	public static final Block clothCapri = null;
	public static final Block clothUltramarine = null;
	public static final Block clothViolet = null;
	public static final Block clothPurple = null;
	public static final Block clothMagenta = null;
	public static final Block clothRose = null;
	public static final Block clothDarkGray = null;
	public static final Block cloth = (new Block(35, 64, Material.cloth)).setHardness(0.8F).setStepSound(soundClothFootstep).setBlockName("cloth");
	public static final Block clothWhite = null;

	public static final BlockFlower plantYellow = (BlockFlower)(new BlockFlower(37, 13)).setHardness(0.0F).setStepSound(soundGrassFootstep).setBlockName("plant_yellow");
	public static final BlockFlower plantRed = (BlockFlower)(new BlockFlower(38, 12)).setHardness(0.0F).setStepSound(soundGrassFootstep).setBlockName("plant_red");
	public static final BlockFlower mushroomBrown = (BlockFlower)(new BlockMushroom(39, 29)).setHardness(0.0F).setStepSound(soundGrassFootstep).setLightValue(2.0F / 16.0F).setBlockName("mushroom_brown");
	public static final BlockFlower mushroomRed = (BlockFlower)(new BlockMushroom(40, 28)).setHardness(0.0F).setStepSound(soundGrassFootstep).setBlockName("mushroom_red");
	public static final Block blockGold = (new BlockOreBlock(41, 39)).setHardness(3.0F).setResistance(10.0F).setStepSound(soundMetalFootstep).setBlockName("block_gold");
	public static final Block blockSteel = (new BlockOreBlock(42, 38)).setHardness(5.0F).setResistance(10.0F).setStepSound(soundMetalFootstep).setBlockName("block_steel");
	public static final Block stairDouble = (new BlockStep(43, true)).setHardness(2.0F).setResistance(10.0F).setStepSound(soundStoneFootstep).setBlockName("stair_double");
	public static final Block stairSingle = (new BlockStep(44, false)).setHardness(2.0F).setResistance(10.0F).setStepSound(soundStoneFootstep).setBlockName("stair_single");
	public static final Block brick = (new Block(45, 7, Material.rock)).setHardness(2.0F).setResistance(10.0F).setStepSound(soundStoneFootstep).setBlockName("brick");
	public static final Block tnt = (new BlockTNT(46, 8)).setHardness(0.0F).setStepSound(soundGrassFootstep).setBlockName("tnt");
	public static final Block bookshelf = (new BlockBookshelf(47, 35)).setHardness(1.5F).setStepSound(soundWoodFootstep).setBlockName("bookshelf");
	public static final Block cobblestoneMossy = (new Block(48, 36, Material.rock)).setHardness(2.0F).setResistance(10.0F).setStepSound(soundStoneFootstep).setBlockName("cobblestone_mossy");
	public static final Block obsidian = (new BlockObsidian(49, 37)).setHardness(10.0F).setResistance(2000.0F).setStepSound(soundStoneFootstep).setBlockName("obsidian");
	public static final Block torch = (new BlockTorch(50, 80, true)).setHardness(0.0F).setLightValue(15.0F / 16.0F).setStepSound(soundWoodFootstep).setBlockName("torch");
	public static final BlockFire fire = (BlockFire)(new BlockFire(51, 31, true)).setHardness(0.0F).setLightValue(1.0F).setStepSound(soundWoodFootstep).setBlockName("fire");
	public static final Block mobSpawner = (new BlockMobSpawner(52, 65)).setHardness(5.0F).setStepSound(soundMetalFootstep).setBlockName("mob_spawner");
	public static final Block stairCompactWood = new BlockStairs(53, planks).setBlockName("stair_compact_wood");
	public static final Block chest = (new BlockChest(54)).setHardness(2.5F).setStepSound(soundWoodFootstep).setBlockName("chest");
	public static final Block redstoneWire = (new BlockRedstoneWire(55, 84)).setHardness(0.0F).setStepSound(soundPowderFootstep).setBlockName("redstone_wire");
	public static final Block oreDiamond = (new BlockOre(56, 232)).setHardness(3.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("ore_diamond");
	public static final Block blockDiamond = (new BlockOreBlock(57, 40)).setHardness(5.0F).setResistance(10.0F).setStepSound(soundMetalFootstep).setBlockName("block_diamond");
	public static final Block workbench = (new BlockWorkbench(58)).setHardness(3200000.0F).setStepSound(soundWoodFootstep).setBlockName("workbench");
	public static final Block crops = (new BlockCrops(59, 88)).setHardness(0.0F).setStepSound(soundGrassFootstep).setBlockName("crops");
	public static final Block tilledField = (new BlockFarmland(60)).setHardness(0.6F).setStepSound(soundGravelFootstep).setBlockName("tilled_field");
	public static final Block stoneOvenIdle = (new BlockFurnace(61, false)).setHardness(3.5F).setStepSound(soundStoneFootstep).setBlockName("stone_oven_idle");
	public static final Block stoneOvenActive = (new BlockFurnace(62, true)).setHardness(3.5F).setStepSound(soundStoneFootstep).setLightValue(14.0F / 16.0F).setBlockName("stone_oven_active");
	public static final Block signStanding = (new BlockSign(63, TileEntitySign.class, true)).setHardness(1.0F).setStepSound(soundWoodFootstep).setBlockName("sign_standing");
	public static final Block doorWood = (new BlockDoor(64, Material.wood)).setHardness(3.2F).setStepSound(soundWoodFootstep).setBlockName("door_wood");
	public static final Block ladder = (new BlockLadder(65, 83)).setHardness(1.5F).setStepSound(soundWoodFootstep).setBlockName("ladder");
	public static final Block minecartTrack = (new BlockMinecartTrack(66, 128)).setHardness(0.7F).setStepSound(soundMetalFootstep).setBlockName("minecart_track");
	public static final Block stairCompactStone = new BlockStairs(67, cobblestone).setBlockName("stair_compact_stone");
	public static final Block signWall = (new BlockSign(68, TileEntitySign.class, false)).setHardness(1.0F).setStepSound(soundWoodFootstep).setBlockName("sign_wall");
	public static final Block lever = (new BlockLever(69, 113)).setHardness(0.5F).setStepSound(soundWoodFootstep).setBlockName("lever");
	public static final Block pressurePlateStone = (new BlockPressurePlate(70, stone.blockIndexInTexture, EnumMobType.mobs)).setHardness(0.5F).setStepSound(soundStoneFootstep).setBlockName("pressure_plate_stone");
	public static final Block doorSteel = (new BlockDoor(71, Material.iron)).setHardness(5.0F).setStepSound(soundMetalFootstep).setBlockName("door_steel");
	public static final Block pressurePlateWood = (new BlockPressurePlate(72, planks.blockIndexInTexture, EnumMobType.everything)).setHardness(3.2F).setStepSound(soundWoodFootstep).setBlockName("pressure_plate_wood");
	public static final Block oreRedstone = (new BlockRedstoneOre(73, 233, false)).setHardness(3.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("ore_redstone");
	public static final Block oreRedstoneGlowing = (new BlockRedstoneOre(74, 233, true)).setLightValue(10.0F / 16.0F).setHardness(3.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("ore_redstone_glowing");
	public static final Block torchRedstoneIdle = (new BlockRedstoneTorch(75, 115, false)).setHardness(0.0F).setStepSound(soundWoodFootstep).setBlockName("torch_redstone_idle");
	public static final Block torchRedstoneActive = (new BlockRedstoneTorch(76, 99, true)).setHardness(0.0F).setLightValue(0.5F).setStepSound(soundWoodFootstep).setBlockName("torch_redstone_active");
	public static final Block button = (new BlockButton(77, stone.blockIndexInTexture)).setHardness(1.0F).setStepSound(soundStoneFootstep).setBlockName("button");
	public static final Block snow = (new BlockSnow(78, 66)).setHardness(0.1F).setStepSound(soundClothFootstep).setBlockName("snow");
	public static final Block ice = (new BlockIce(79, 67)).setHardness(0.5F).setLightOpacity(3).setStepSound(soundGlassFootstep).setBlockName("ice");
	public static final Block blockSnow = (new BlockSnowBlock(80, 66)).setHardness(0.2F).setStepSound(soundClothFootstep).setBlockName("block_snow");
	public static final Block cactus = (new BlockCactus(81, 70)).setHardness(0.4F).setStepSound(soundClothFootstep).setBlockName("cactus");
	public static final Block blockClay = (new BlockClay(82, 72)).setHardness(0.6F).setStepSound(soundGravelFootstep).setBlockName("block_clay");
	public static final Block reed = (new BlockReed(83, 73)).setHardness(0.0F).setStepSound(soundGrassFootstep).setBlockName("reed");
	public static final Block jukebox = (new BlockJukeBox(84, 74)).setHardness(2.0F).setResistance(10.0F).setStepSound(soundStoneFootstep).setBlockName("jukebox");
	public static final Block fence = (new BlockFence(85, 4)).setHardness(3.2F).setResistance(5.0F).setStepSound(soundWoodFootstep).setBlockName("fence");
	public static final Block strippedLog = (new BlockStrippedLog(88)).setHardness(3.2F).setStepSound(soundWoodFootstep).setBlockName("stripped_log");
	public static final Block stump = (new BlockStump(101, 76)).setHardness(3200000.0F).setStepSound(soundWoodFootstep).setBlockName("stump");

	public static final Block clayOre = (new BlockClayOre(90, 123)).setHardness(0.6F).setStepSound(soundGravelFootstep).setBlockName("clay_ore");

	public static final Block looseDirt = (new BlockLooseDirt(104, 102, 105)).setHardness(1.0F).setStepSound(soundGravelFootstep).setBlockName("loose_dirt");
	public static final Block looseDirtStep = (new BlockLooseDirtStep(105, 102, looseDirt.blockID)).setHardness(1.0F).setStepSound(soundGravelFootstep).setBlockName("loose_dirt_step");
	public static final Block sandStep = (new BlockSandStep(106, 18, sand.blockID)).setHardness(1.0F).setStepSound(soundGravelFootstep).setBlockName("sand_step");
	public static final Block gravelStep = (new BlockGravelStep(107, 19, gravel.blockID)).setHardness(1.0F).setStepSound(soundGravelFootstep).setBlockName("gravel_step");

	public static final Block clayBrick = (new BlockClayBrick(108, 72, false)).setHardness(0.0F).setStepSound(soundGravelFootstep).setBlockName("clay_brick");
	public static final Block driedBrick = (new BlockClayBrick(109, 107, true)).setHardness(0.0F).setStepSound(soundStoneFootstep).setBlockName("dried_brick");
	public static final Block looseBrick = (new BlockLooseBrick(110, 108, 111)).setHardness(3.0F).setStepSound(soundStoneFootstep).setBlockName("loose_brick");
	public static final Block looseBrickStep = (new BlockLooseBrickStep(111, 108, looseBrick.blockID)).setHardness(3.0F).setStepSound(soundStoneFootstep).setBlockName("loose_brick_step");
	public static final Block brickOvenIdle = (new BlockBrickOven(112, false)).setHardness(5.0F).setStepSound(soundStoneFootstep).setBlockName("brick_oven_idle");
	public static final Block brickOvenActive = (new BlockBrickOven(113, true)).setHardness(5.0F).setStepSound(soundStoneFootstep).setLightValue(14.0F / 16.0F).setBlockName("brick_oven_active");
	public static final Block unlitTorch = (new BlockTorch(114, 80, false)).setHardness(0.0F).setStepSound(soundWoodFootstep).setBlockName("unlit_torch");
	public static final BlockFire permanentFire = (BlockFire)(new BlockFire(115, 31, false)).setHardness(0.0F).setLightValue(1.0F).setStepSound(soundWoodFootstep).setBlockName("permanent_fire");
	public static final Block reedRoots = (new BlockReed(120, 111)).setHardness(0.2F).setStepSound(soundGrassFootstep).setBlockName("reed_roots");

	public static final Block deepslate = (new BlockStone(201, 208, 1)).setHardness(3.0F).setResistance(20.0F).setStepSound(soundStoneFootstep).setBlockName("deepslate");
	public static final Block blackstone = (new BlockStone(202, 192, 2)).setHardness(4.5F).setResistance(40.0F).setStepSound(soundStoneFootstep).setBlockName("blackstone");

	public static final Block weakStone = (new BlockWeakStone(203, 224, 0)).setHardness(2.25F).setResistance(10.0F).setStepSound(soundStoneFootstep).setBlockName("weak_stone");
	public static final Block weakDeepslate = (new BlockWeakStone(204, 224, 1)).setHardness(3.0F).setResistance(20.0F).setStepSound(soundStoneFootstep).setBlockName("weak_deepslate");
	public static final Block weakBlackstone = (new BlockWeakStone(205, 224, 2)).setHardness(4.5F).setResistance(40.0F).setStepSound(soundStoneFootstep).setBlockName("weak_blackstone");

	public static final Block oreCoalDeepslate = (new BlockOre(206, 229, 1, oreCoal.blockID)).setHardness(4.0F).setResistance(20.0F).setStepSound(soundStoneFootstep).setBlockName("ore_coal_deepslate");
	public static final Block oreCoalBlackstone = (new BlockOre(207, 229, 2, oreCoal.blockID)).setHardness(6.0F).setResistance(40.0F).setStepSound(soundStoneFootstep).setBlockName("ore_coal_blackstone");
	public static final Block oreIronDeepslate = (new BlockOre(208, 230, 1, oreIron.blockID)).setHardness(4.0F).setResistance(20.0F).setStepSound(soundStoneFootstep).setBlockName("ore_iron_deepslate");
	public static final Block oreIronBlackstone = (new BlockOre(209, 230, 2, oreIron.blockID)).setHardness(6.0F).setResistance(40.0F).setStepSound(soundStoneFootstep).setBlockName("ore_iron_blackstone");
	public static final Block oreGoldDeepslate = (new BlockOre(210, 231, 1, oreGold.blockID)).setHardness(4.0F).setResistance(20.0F).setStepSound(soundStoneFootstep).setBlockName("ore_gold_deepslate");
	public static final Block oreGoldBlackstone = (new BlockOre(211, 231, 2, oreGold.blockID)).setHardness(6.0F).setResistance(40.0F).setStepSound(soundStoneFootstep).setBlockName("ore_gold_blackstone");
	public static final Block oreDiamondDeepslate = (new BlockOre(212, 232, 1, oreDiamond.blockID)).setHardness(4.0F).setResistance(20.0F).setStepSound(soundStoneFootstep).setBlockName("ore_diamond_deepslate");
	public static final Block oreDiamondBlackstone = (new BlockOre(213, 232, 2, oreDiamond.blockID)).setHardness(6.0F).setResistance(40.0F).setStepSound(soundStoneFootstep).setBlockName("ore_diamond_blackstone");

	public static final Block oreRedstoneDeepslate = (new BlockRedstoneOre(214, 233, false, 1)).setHardness(4.0F).setResistance(20.0F).setStepSound(soundStoneFootstep).setBlockName("ore_redstone_deepslate");
	public static final Block oreRedstoneDeepslateGlowing = (new BlockRedstoneOre(215, 233, true, 1)).setLightValue(10.0F / 16.0F).setHardness(4.0F).setResistance(20.0F).setStepSound(soundStoneFootstep).setBlockName("ore_redstone_deepslate_glowing");
	public static final Block oreRedstoneBlackstone = (new BlockRedstoneOre(216, 233, false, 2)).setHardness(6.0F).setResistance(40.0F).setStepSound(soundStoneFootstep).setBlockName("ore_redstone_blackstone");
	public static final Block oreRedstoneBlackstoneGlowing = (new BlockRedstoneOre(217, 233, true, 2)).setLightValue(10.0F / 16.0F).setHardness(6.0F).setResistance(40.0F).setStepSound(soundStoneFootstep).setBlockName("ore_redstone_blackstone_glowing");

	public static final Block looseCobblestone = (new BlockLooseCobblestone(218, 0, 221)).setHardness(1.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("loose_cobblestone");
	public static final Block looseCobblestoneStep = (new BlockLooseCobblestoneStep(221, 0, looseCobblestone.blockID)).setHardness(1.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("loose_cobblestone_step");
	public static final Block looseCobblestoneDeepslate = (new BlockLooseCobblestone(219, 1, 222)).setHardness(1.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("loose_cobblestone_deepslate");
	public static final Block looseCobblestoneDeepslateStep = (new BlockLooseCobblestoneStep(222, 1, looseCobblestoneDeepslate.blockID)).setHardness(1.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("loose_cobblestone_deepslate_step");
	public static final Block looseCobblestoneBlackstone = (new BlockLooseCobblestone(220, 2, 223)).setHardness(1.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("loose_cobblestone_blackstone");
	public static final Block looseCobblestoneBlackstoneStep = (new BlockLooseCobblestoneStep(223, 2, looseCobblestoneBlackstone.blockID)).setHardness(1.0F).setResistance(5.0F).setStepSound(soundStoneFootstep).setBlockName("loose_cobblestone_blackstone_step");

	public int blockIndexInTexture;
	public final int blockID;
	protected float hardness;
	protected float resistance;
	public double minX;
	public double minY;
	public double minZ;
	public double maxX;
	public double maxY;
	public double maxZ;
	public StepSound stepSound;
	public float blockParticleGravity;
	public final Material material;
	private String blockName;
	public float slipperiness;

	protected Block(int blockID, Material material) {
		this.stepSound = soundPowderFootstep;
		this.blockParticleGravity = 1.0F;
		this.slipperiness = 0.6F;
		if(blocksList[blockID] != null) {
			throw new IllegalArgumentException("Slot " + blockID + " is already occupied by " + blocksList[blockID] + " when adding " + this);
		} else {
			this.material = material;
			blocksList[blockID] = this;
			this.blockID = blockID;
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
			opaqueCubeLookup[blockID] = this.isOpaqueCube();
			lightOpacity[blockID] = this.isOpaqueCube() ? 255 : 0;
			canBlockGrass[blockID] = this.getCanBlockGrass();
			isBlockContainer[blockID] = false;
		}
	}

	protected Block(int blockID, int textureIndex, Material material) {
		this(blockID, material);
		this.blockIndexInTexture = textureIndex;
	}

	protected Block setStepSound(StepSound stepSound) {
		this.stepSound = stepSound;
		return this;
	}

	protected Block setLightOpacity(int opacity) {
		lightOpacity[this.blockID] = opacity;
		return this;
	}

	protected Block setLightValue(float value) {
		lightValue[this.blockID] = (int)(15.0F * value);
		return this;
	}

	protected Block setResistance(float resistance) {
		this.resistance = resistance * 3.0F;
		return this;
	}

	public Block setBlockName(String name) {
		this.blockName = name;
		return this;
	}

	public String getBlockName() {
		return this.blockName;
	}

	public String getDisplayName() {
		if (this.blockName == null) return "Unnamed block #" + this.blockID;
		return Localization.get("tile." + this.blockName + ".name");
	}

	public String getDescription() {
		String key = "tile." + this.blockName + ".desc";
		return Localization.has(key) ? Localization.get(key) : null;
	}

	private boolean getCanBlockGrass() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return true;
	}

	public int getRenderType() {
		return 0;
	}

	protected Block setHardness(float var1) {
		this.hardness = var1;
		if(this.resistance < var1 * 5.0F) {
			this.resistance = var1 * 5.0F;
		}

		return this;
	}

	protected void setTickOnLoad(boolean var1) {
		tickOnLoad[this.blockID] = var1;
	}

	public void setBlockBounds(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
		this.minX = (double)minX;
		this.minY = (double)minY;
		this.minZ = (double)minZ;
		this.maxX = (double)maxX;
		this.maxY = (double)maxY;
		this.maxZ = (double)maxZ;
	}

	public float getBlockBrightness(IBlockAccess blockAccess, int x, int y, int z) {
		return blockAccess.getBrightness(x, y, z);
	}

	public boolean shouldSideBeRendered(IBlockAccess blockAccess, int x, int y, int z, int side) {
		return side == 0 && this.minY > 0.0D
				|| side == 1 && this.maxY < 1.0D
				|| side == 2 && this.minZ > 0.0D
				|| side == 3 && this.maxZ < 1.0D
				|| side == 4 && this.minX > 0.0D
				|| side == 5 && this.maxX < 1.0D
				|| !blockAccess.isBlockNormalCube(x, y, z);
	}

	public int getBlockTexture(IBlockAccess blockAccess, int x, int y, int z, int side) {
		return this.getBlockTextureFromSideAndMetadata(side, blockAccess.getBlockMetadata(x, y, z));
	}

	// Terrain texture index to multiply over this block, or -1 for none.
	// 240 to 249 are the breaking stages.
	public int getOverlayTexture(IBlockAccess blockAccess, int x, int y, int z) {
		return -1;
	}

	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		return this.getBlockTextureFromSide(side);
	}

	public int getBlockTextureFromSide(int side) {
		return this.blockIndexInTexture;
	}

	public AxisAlignedBB getSelectedBoundingBoxFromPool(World world, int x, int y, int z) {
		return AxisAlignedBB.getBoundingBoxFromPool((double)x + this.minX, (double)y + this.minY, (double)z + this.minZ, (double)x + this.maxX, (double)y + this.maxY, (double)z + this.maxZ);
	}

	public void getCollidingBoundingBoxes(World world, int x, int y, int z, AxisAlignedBB AABB, ArrayList list) {
		AxisAlignedBB blockBoundingBox = this.getCollisionBoundingBoxFromPool(world, x, y, z);
		if(blockBoundingBox != null && AABB.intersectsWith(blockBoundingBox)) {
			list.add(blockBoundingBox);
		}

	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z) {
		return AxisAlignedBB.getBoundingBoxFromPool((double)x + this.minX, (double)y + this.minY, (double)z + this.minZ, (double)x + this.maxX, (double)y + this.maxY, (double)z + this.maxZ);
	}

	public boolean isOpaqueCube() {
		return true;
	}

	public boolean canCollideCheck(int var1, boolean var2) {
		return this.isCollidable();
	}

	public boolean isCollidable() {
		return true;
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
	}

	public void randomDisplayTick(World world, int x, int y, int z, Random random) {
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
	}

	public int tickRate() {
		return 10;
	}

	public void onBlockAdded(World world, int x, int y, int z) {
	}

	public void onBlockRemoval(World world, int x, int y, int z) {
	}

	public int quantityDropped(Random random) {
		return this.quantityDropped((ItemStack)null, random);
	}

	public int quantityDropped(ItemStack itemStack, Random random) {
		return this.quantityDropped(0, itemStack, random);
	}

	public int quantityDropped(int metadata, ItemStack stack, Random random) {
		return -1;
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return this.blockID;
	}

	public float blockStrength(EntityPlayer player) {
		return this.hardness < 0.0F ? 0.0F : player.getCurrentPlayerStrVsBlock(this) / this.hardness / 100.0F;
	}

	// Override this if mining speed depends on the block's metadata
	public float blockStrength(EntityPlayer player, int metadata) {
		return this.blockStrength(player);
	}

	public void dropItems(World world, int x, int y, int z, int itemID, int quantity) {
		this.dropItems(world, x, y, z, itemID, quantity, -1);
	}

	public void dropItems(World world, int x, int y, int z, int itemID, int quantity, int side) {
		for(int var7 = 0; var7 < quantity; ++var7) {
			this.dropItem(world, x, y, z, itemID, side);
		}

	}

	public void dropItem(World world, int x, int y, int z, int itemID) {
		this.dropItem(world, x, y, z, itemID, -1);
	}

	public void dropItem(World world, int x, int y, int z, int itemID, int side) {
		if(itemID > 0) {
			this.dropItemStackFromSide(world, x, y, z, side, new ItemStack(itemID));
		}
	}

	public void dropItemStackFromSide(World world, int x, int y, int z, int side, ItemStack itemStack) {
		// original position
		float scatterSize = 0.7F;
		double dx = (double)(world.rand.nextFloat() * scatterSize) + (double)(1.0F - scatterSize) * 0.5D;
		double dy = (double)(world.rand.nextFloat() * scatterSize) + (double)(1.0F - scatterSize) * 0.5D;
		double dz = (double)(world.rand.nextFloat() * scatterSize) + (double)(1.0F - scatterSize) * 0.5D;

		// Place the item just outside the broken face of the block's bounds.
		// -1 keeps the random position.
		double gap = 0.125D; // half the width of an item entity
		switch (side) {
			case 0: dy = this.minY - gap; break;
			case 1: dy = this.maxY + gap; break;
			case 2: dz = this.minZ - gap; break;
			case 3: dz = this.maxZ + gap; break;
			case 4: dx = this.minX - gap; break;
			case 5: dx = this.maxX + gap; break;
		}

		// drop the side
		EntityItem entity = new EntityItem(world, (double)x + dx, (double)y + dy, (double)z + dz, itemStack);
		entity.delayBeforeCanPickup = 10;
		world.spawnEntityInWorld(entity);
	}

	public void dropItemStack(World world, int x, int y, int z, ItemStack itemStack) {
		this.dropItemStackFromSide(world, x, y, z, -1, itemStack);
	}

	public final void dropBlockAsItem(World world, ItemStack itemStack, int x, int y, int z, int metadata) {
		this.dropBlockAsItem(world, itemStack, x, y, z, metadata, -1);
	}

	public void dropBlockAsItem(World world, ItemStack itemStack, int x, int y, int z, int metadata, int side) {
		this.dropBlockAsItemWithChance(world, itemStack, x, y, z, metadata, 1.0F, side);
	}

	public final void dropBlockAsItemWithChance(World world, ItemStack itemStack, int x, int y, int z, int metadata, float chance) {
		this.dropBlockAsItemWithChance(world, itemStack, x, y, z, metadata, chance, -1);
	}

	public void dropBlockAsItemWithChance(World world, ItemStack itemStack, int x, int y, int z, int metadata, float chance, int side) {
		if(!world.multiplayerWorld) {
			int quantity = this.quantityDropped(world.rand);
			int quantity1 = this.quantityDropped(itemStack, world.rand);
			int quantity2 = this.quantityDropped(metadata, itemStack, world.rand);
			quantity = quantity2 > -1 ? quantity2 : (quantity1 > -1 ? quantity1 : (quantity > -1 ? quantity : 1));

			for(int i = 0; i < quantity; ++i) {
				if(world.rand.nextFloat() <= chance) {
					int itemID = this.idDropped(metadata, itemStack, world.rand);
					this.dropItem(world, x, y, z, itemID, side);
				}
			}
		}

	}

	public float getExplosionResistance(Entity var1) {
		return this.resistance / 5.0F;
	}

	public MovingObjectPosition collisionRayTrace(World var1, int var2, int var3, int var4, Vec3D var5, Vec3D var6) {
		this.setBlockBoundsBasedOnState(var1, var2, var3, var4);
		var5 = var5.addVector((double)(-var2), (double)(-var3), (double)(-var4));
		var6 = var6.addVector((double)(-var2), (double)(-var3), (double)(-var4));
		Vec3D var7 = var5.getIntermediateWithXValue(var6, this.minX);
		Vec3D var8 = var5.getIntermediateWithXValue(var6, this.maxX);
		Vec3D var9 = var5.getIntermediateWithYValue(var6, this.minY);
		Vec3D var10 = var5.getIntermediateWithYValue(var6, this.maxY);
		Vec3D var11 = var5.getIntermediateWithZValue(var6, this.minZ);
		Vec3D var12 = var5.getIntermediateWithZValue(var6, this.maxZ);
		if(!this.isVecInsideYZBounds(var7)) {
			var7 = null;
		}

		if(!this.isVecInsideYZBounds(var8)) {
			var8 = null;
		}

		if(!this.isVecInsideXZBounds(var9)) {
			var9 = null;
		}

		if(!this.isVecInsideXZBounds(var10)) {
			var10 = null;
		}

		if(!this.isVecInsideXYBounds(var11)) {
			var11 = null;
		}

		if(!this.isVecInsideXYBounds(var12)) {
			var12 = null;
		}

		Vec3D var13 = null;
		if(var7 != null && (var13 == null || var5.distanceTo(var7) < var5.distanceTo(var13))) {
			var13 = var7;
		}

		if(var8 != null && (var13 == null || var5.distanceTo(var8) < var5.distanceTo(var13))) {
			var13 = var8;
		}

		if(var9 != null && (var13 == null || var5.distanceTo(var9) < var5.distanceTo(var13))) {
			var13 = var9;
		}

		if(var10 != null && (var13 == null || var5.distanceTo(var10) < var5.distanceTo(var13))) {
			var13 = var10;
		}

		if(var11 != null && (var13 == null || var5.distanceTo(var11) < var5.distanceTo(var13))) {
			var13 = var11;
		}

		if(var12 != null && (var13 == null || var5.distanceTo(var12) < var5.distanceTo(var13))) {
			var13 = var12;
		}

		if(var13 == null) {
			return null;
		} else {
			byte var14 = -1;
			if(var13 == var7) {
				var14 = 4;
			}

			if(var13 == var8) {
				var14 = 5;
			}

			if(var13 == var9) {
				var14 = 0;
			}

			if(var13 == var10) {
				var14 = 1;
			}

			if(var13 == var11) {
				var14 = 2;
			}

			if(var13 == var12) {
				var14 = 3;
			}

			return new MovingObjectPosition(var2, var3, var4, var14, var13.addVector((double)var2, (double)var3, (double)var4));
		}
	}

	private boolean isVecInsideYZBounds(Vec3D var1) {
		return var1 == null ? false : var1.yCoord >= this.minY && var1.yCoord <= this.maxY && var1.zCoord >= this.minZ && var1.zCoord <= this.maxZ;
	}

	private boolean isVecInsideXZBounds(Vec3D var1) {
		return var1 == null ? false : var1.xCoord >= this.minX && var1.xCoord <= this.maxX && var1.zCoord >= this.minZ && var1.zCoord <= this.maxZ;
	}

	private boolean isVecInsideXYBounds(Vec3D var1) {
		return var1 == null ? false : var1.xCoord >= this.minX && var1.xCoord <= this.maxX && var1.yCoord >= this.minY && var1.yCoord <= this.maxY;
	}

	public void onBlockDestroyedByExplosion(World world, int x, int y, int z, int metadata) {
		int var6 = this.idDroppedByExplosion(metadata, world.rand);
		int var7 = this.quantityDroppedByExplosion(metadata, world.rand);
		this.dropItems(world, x, y, z, var6, var7);
	}

	// The chance-based drop Explosion makes for every destroyed block.
	// Blocks that drop something specific in explosions (via onBlockDestroyedByExplosion) can override this to do nothing.
	public void dropBlockFromExplosion(World world, int x, int y, int z, int metadata) {
		this.dropBlockAsItemWithChance(world, (ItemStack)null, x, y, z, metadata, 0.3F);
	}

	public int idDroppedByExplosion(int metadata, Random random) {
		return this.idDropped(metadata, (ItemStack)null, random);
	}

	public int quantityDroppedByExplosion(int metadata, Random random) {
		return this.quantityDropped((ItemStack)null, random);
	}

	public int getRenderBlockPass() {
		return 0;
	}

	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockId(var2, var3, var4);
		return var5 == 0 || blocksList[var5].material.getIsLiquid();
	}

	public boolean blockActivated(World var1, int var2, int var3, int var4, EntityPlayer var5) {
		return false;
	}

	public void onEntityWalking(World var1, int var2, int var3, int var4, Entity var5) {
	}

	public void onBlockPlaced(World var1, int var2, int var3, int var4, int var5) {
	}

	public void onBlockClicked(World var1, int var2, int var3, int var4, EntityPlayer var5) {
	}

	public void velocityToAddToEntity(World var1, int var2, int var3, int var4, Entity var5, Vec3D var6) {
	}

	public void setBlockBoundsBasedOnState(IBlockAccess var1, int var2, int var3, int var4) {
	}

	public int colorMultiplier(IBlockAccess var1, int var2, int var3, int var4) {
		return 16777215;
	}

	public boolean isPoweringTo(IBlockAccess var1, int var2, int var3, int var4, int var5) {
		return false;
	}

	public boolean canProvidePower() {
		return false;
	}

	public void onEntityCollidedWithBlock(World var1, int var2, int var3, int var4, Entity var5) {
	}

	public boolean isIndirectlyPoweringTo(World var1, int var2, int var3, int var4, int var5) {
		return false;
	}

	public void setBlockBoundsForItemRender() {
	}

	public void harvestBlock(World world, ItemStack itemStack, int x, int y, int z, int var6, int side) {
		this.dropBlockAsItem(world, itemStack, x, y, z, var6, side);
	}

	public boolean canBlockStay(World var1, int var2, int var3, int var4) {
		return true;
	}

	static {
		for(int var0 = 0; var0 < 256; ++var0) {
			if(blocksList[var0] != null && Item.itemsList[var0] == null) {
				Item.itemsList[var0] = new ItemBlock(var0);
			}
		}

	}
}
