package net.minecraft.src;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Item {
	protected static Random rand = new Random();
	public static Item[] itemsList = new Item[32000];
	public static Item shovel = (new ItemSpade(0, 2)).setIconIndex(82).setItemName("shovel");
	public static Item pickaxeSteel = (new ItemPickaxe(1, 2)).setIconIndex(98).setItemName("pickaxe_steel");
	public static Item axeSteel = (new ItemAxe(2, 2)).setIconIndex(114).setItemName("axe_steel");
	public static Item striker = (new ItemFlintAndSteel(3)).setIconIndex(5).setItemName("striker").addTag("bta:firestarter");
	public static Item appleRed = (new ItemFood(4, 4)).setIconIndex(10).setItemName("apple_red");
	public static Item bow = (new ItemBow(5)).setIconIndex(21).setItemName("bow");
	public static Item arrow = (new Item(6)).setIconIndex(37).setItemName("arrow");
	public static Item coal = (new Item(7)).setIconIndex(7).setItemName("coal");
	public static Item diamond = (new Item(8)).setIconIndex(55).setItemName("diamond");
	public static Item ingotIron = (new Item(9)).setIconIndex(23).setItemName("ingot_iron").addTag("minecraft:ingot");
	public static Item ingotGold = (new Item(10)).setIconIndex(39).setItemName("ingot_gold").addTag("minecraft:ingot");
	public static Item swordSteel = (new ItemSword(11, 2)).setIconIndex(66).setItemName("sword_steel");
	public static Item swordWood = (new ItemSword(12, 0)).setIconIndex(64).setItemName("sword_wood");
	public static Item shovelWood = (new ItemSpade(13, 0)).setIconIndex(80).setItemName("shovel_wood");
	public static Item pickaxeWood = (new ItemPickaxe(14, 0)).setIconIndex(96).setItemName("pickaxe_wood");
	public static Item axeWood = (new ItemAxe(15, 0)).setIconIndex(112).setItemName("axe_wood");
	public static Item swordStone = (new ItemSword(16, 1)).setIconIndex(65).setItemName("sword_stone");
	public static Item shovelStone = (new ItemSpade(17, 1)).setIconIndex(81).setItemName("shovel_stone");
	public static Item pickaxeStone = (new ItemPickaxe(18, 1)).setIconIndex(97).setItemName("pickaxe_stone");
	public static Item axeStone = (new ItemAxe(19, 1)).setIconIndex(113).setItemName("axe_stone");
	public static Item swordDiamond = (new ItemSword(20, 3)).setIconIndex(67).setItemName("sword_diamond");
	public static Item shovelDiamond = (new ItemSpade(21, 3)).setIconIndex(83).setItemName("shovel_diamond");
	public static Item pickaxeDiamond = (new ItemPickaxe(22, 3)).setIconIndex(99).setItemName("pickaxe_diamond");
	public static Item axeDiamond = (new ItemAxe(23, 3)).setIconIndex(115).setItemName("axe_diamond");
	public static Item stick = (new Item(24)).setIconIndex(53).setFull3D().setItemName("stick");
	public static Item bowlEmpty = (new Item(25)).setIconIndex(71).setItemName("bowl_empty");
	public static Item bowlSoup = (new ItemSoup(26, 10)).setIconIndex(72).setItemName("bowl_soup");
	public static Item swordGold = (new ItemSword(27, 0)).setIconIndex(68).setItemName("sword_gold");
	public static Item shovelGold = (new ItemSpade(28, 0)).setIconIndex(84).setItemName("shovel_gold");
	public static Item pickaxeGold = (new ItemPickaxe(29, 0)).setIconIndex(100).setItemName("pickaxe_gold");
	public static Item axeGold = (new ItemAxe(30, 0)).setIconIndex(116).setItemName("axe_gold");
	public static Item silk = (new Item(31)).setIconIndex(8).setItemName("silk").addTag("minecraft:string");
	public static Item feather = (new Item(32)).setIconIndex(24).setItemName("feather");
	public static Item gunpowder = (new Item(33)).setIconIndex(40).setItemName("gunpowder");

	public static Item hoeWood = (new ItemHoe(34, 0)).setIconIndex(128).setItemName("hoe_wood");
	public static Item hoeStone = (new ItemHoe(35, 1)).setIconIndex(129).setItemName("hoe_stone");
	public static Item hoeSteel = (new ItemHoe(36, 2)).setIconIndex(130).setItemName("hoe_steel");
	public static Item hoeDiamond = (new ItemHoe(37, 3)).setIconIndex(131).setItemName("hoe_diamond");
	public static Item hoeGold = (new ItemHoe(38, 1)).setIconIndex(132).setItemName("hoe_gold");

	public static Item seeds = (new ItemSeeds(39, Block.crops.blockID)).setIconIndex(9).setItemName("seeds");
	public static Item wheat = (new Item(40)).setIconIndex(25).setItemName("wheat");
	public static Item bread = (new ItemFood(41, 5)).setIconIndex(41).setItemName("bread");

	public static Item helmetLeather = (new ItemArmor(42, 0, 0, 0)).setIconIndex(0).setItemName("helmet_leather");
	public static Item plateLeather = (new ItemArmor(43, 0, 0, 1)).setIconIndex(16).setItemName("plate_leather");
	public static Item legsLeather = (new ItemArmor(44, 0, 0, 2)).setIconIndex(32).setItemName("legs_leather");
	public static Item bootsLeather = (new ItemArmor(45, 0, 0, 3)).setIconIndex(48).setItemName("boots_leather");
	public static Item helmetChain = (new ItemArmor(46, 2, 1, 0)).setIconIndex(1).setItemName("helmet_chain");
	public static Item plateChain = (new ItemArmor(47, 2, 1, 1)).setIconIndex(17).setItemName("plate_chain");
	public static Item legsChain = (new ItemArmor(48, 2, 1, 2)).setIconIndex(33).setItemName("legs_chain");
	public static Item bootsChain = (new ItemArmor(49, 2, 1, 3)).setIconIndex(49).setItemName("boots_chain");
	public static Item helmetSteel = (new ItemArmor(50, 3, 2, 0)).setIconIndex(2).setItemName("helmet_steel");
	public static Item plateSteel = (new ItemArmor(51, 3, 2, 1)).setIconIndex(18).setItemName("plate_steel");
	public static Item legsSteel = (new ItemArmor(52, 3, 2, 2)).setIconIndex(34).setItemName("legs_steel");
	public static Item bootsSteel = (new ItemArmor(53, 3, 2, 3)).setIconIndex(50).setItemName("boots_steel");
	public static Item helmetDiamond = (new ItemArmor(54, 4, 3, 0)).setIconIndex(3).setItemName("helmet_diamond");
	public static Item plateDiamond = (new ItemArmor(55, 4, 3, 1)).setIconIndex(19).setItemName("plate_diamond");
	public static Item legsDiamond = (new ItemArmor(56, 4, 3, 2)).setIconIndex(35).setItemName("legs_diamond");
	public static Item bootsDiamond = (new ItemArmor(57, 4, 3, 3)).setIconIndex(51).setItemName("boots_diamond");
	public static Item helmetGold = (new ItemArmor(58, 1, 4, 0)).setIconIndex(4).setItemName("helmet_gold");
	public static Item plateGold = (new ItemArmor(59, 1, 4, 1)).setIconIndex(20).setItemName("plate_gold");
	public static Item legsGold = (new ItemArmor(60, 1, 4, 2)).setIconIndex(36).setItemName("legs_gold");
	public static Item bootsGold = (new ItemArmor(61, 1, 4, 3)).setIconIndex(52).setItemName("boots_gold");

	public static Item flint = (new Item(62)).setIconIndex(6).setItemName("flint");
	public static Item porkRaw = (new ItemFood(63, 2)).setIconIndex(87).setItemName("pork_raw").addTag("minecraft:porkchop");
	public static Item porkCooked = (new ItemFood(64, 7)).setIconIndex(88).setItemName("pork_cooked").addTag("minecraft:porkchop");
	public static Item painting = (new ItemPainting(65)).setIconIndex(26).setItemName("painting");
	public static Item appleGold = (new ItemFood(66, 42)).setIconIndex(11).setItemName("apple_gold");
	public static Item sign = (new ItemSign(67)).setIconIndex(42).setItemName("sign");
	public static Item doorWood = (new ItemDoor(68, Material.wood)).setIconIndex(43).setItemName("door_wood");
	public static Item bucketEmpty = (new ItemBucket(69, 0)).setIconIndex(74).setItemName("bucket_empty");
	public static Item bucketWater = (new ItemBucket(70, Block.waterMoving.blockID)).setIconIndex(75).setItemName("bucket_water");
	public static Item bucketLava = (new ItemBucket(71, Block.lavaMoving.blockID)).setIconIndex(76).setItemName("bucket_lava");
	public static Item minecartEmpty = (new ItemMinecart(72, 0)).setIconIndex(135).setItemName("minecart_empty");
	public static Item saddle = (new ItemSaddle(73)).setIconIndex(104).setItemName("saddle");
	public static Item doorSteel = (new ItemDoor(74, Material.iron)).setIconIndex(44).setItemName("door_steel");
	public static Item redstone = (new ItemRedstone(75)).setIconIndex(56).setItemName("redstone");
	public static Item snowball = (new ItemSnowball(76)).setIconIndex(14).setItemName("snowball");
	public static Item boat = (new ItemBoat(77)).setIconIndex(136).setItemName("boat");
	public static Item leather = (new Item(78)).setIconIndex(103).setItemName("leather");
	public static Item bucketMilk = (new ItemBucket(79, -1)).setIconIndex(77).setItemName("bucket_milk");
	public static Item brick = (new ItemBlockPlacer(80, Block.driedBrick)).setIconIndex(22).setItemName("brick");
	public static Item clay = (new ItemBlockPlacer(81, Block.clayBrick)).setIconIndex(57).setItemName("clay");
	public static Item reed = (new ItemReed(82, Block.reed)).setIconIndex(27).setItemName("reed");
	public static Item paper = (new Item(83)).setIconIndex(58).setItemName("paper");
	public static Item book = (new Item(84)).setIconIndex(59).setItemName("book");
	public static Item slimeBall = (new Item(85)).setIconIndex(30).setItemName("slime_ball");
	public static Item minecartBox = (new ItemMinecart(86, 1)).setIconIndex(151).setItemName("minecart_box");
	public static Item minecartEngine = (new ItemMinecart(87, 2)).setIconIndex(167).setItemName("minecart_engine");
	public static Item egg = (new Item(88)).setIconIndex(12).setItemName("egg");
	public static Item compass = (new Item(89)).setIconIndex(54).setItemName("compass");
	public static Item fishingRod = (new Item(90)).setIconIndex(69).setItemName("fishing_rod");

	public static Item dirtChunk = (new Item(91)).setIconIndex(13).setItemName("dirt_chunk").addTag("bta:chunk");
	public static Item sandChunk = (new Item(92)).setIconIndex(29).setItemName("sand_chunk").addTag("bta:chunk");
	public static Item gravelChunk = (new Item(93)).setIconIndex(45).setItemName("gravel_chunk").addTag("bta:chunk");

	// TODO: Update these textures!
	public static Item looseStone = (new Item(94)).setIconIndex(73).setItemName("loose_stone").addTag("bta:rock");
	public static Item looseDeepslate = (new Item(111)).setIconIndex(73).setItemName("loose_deepslate").addTag("bta:rock");
	public static Item looseBlackstone = (new Item(112)).setIconIndex(73).setItemName("loose_blackstone").addTag("bta:rock");

	public static Item pointyStick = (new ItemPointyStick(95)).setIconIndex(70).setItemName("pointy_stick");
	public static Item sharpStone = (new ItemSharpStone(96)).setIconIndex(86).setItemName("sharp_stone");
	public static Item ironChisel = (new ItemIronChisel(97)).setIconIndex(102).setItemName("iron_chisel");
	public static Item bone = (new Item(98)).setIconIndex(60).setItemName("bone");
	public static Item club = (new ItemSword(99, 0)).setIconIndex(85).setItemName("club").addTag("bta:club");
	public static Item boneClub = (new ItemSword(100, 1)).setIconIndex(101).setItemName("bone_club").addTag("bta:club");
	public static Item sawdust = (new Item(101)).setIconIndex(28).setItemName("sawdust").addTag("bta:fuel");
	public static Item bark = (new Item(102)).setIconIndex(61).setItemName("bark").addTag("bta:fuel");

	public static Item coalDust = (new Item(103)).setIconIndex(46).setItemName("coal_dust").addTag("bta:ore_dust");
	public static Item ironDust = (new Item(104)).setIconIndex(62).setItemName("iron_dust").addTag("bta:ore_dust");
	public static Item goldDust = (new Item(105)).setIconIndex(78).setItemName("gold_dust").addTag("bta:ore_dust");

	public static Item firePlough = (new ItemFirePlough(107, 250)).setIconIndex(90).setItemName("fire_plough").addTag("bta:firestarter");
	public static Item sinewExtraction = (new ItemSinewExtraction(108, 250)).setIconIndex(89).setItemName("sinew_extraction");
	public static Item sinew = (new Item(109)).setIconIndex(105).setItemName("sinew").addTag("minecraft:string");

	public static Item nitre = (new Item(110)).setIconIndex(79).setItemName("nitre").addTag("bta:ore_dust");

	public static Item ironChunk = (new Item(120)).setIconIndex(92).setItemName("iron_chunk").addTag("bta:ore_chunk");
	public static Item ironNugget = (new Item(121)).setIconIndex(91).setItemName("iron_nugget").addTag("bta:ore_nugget");
	public static Item goldChunk = (new Item(130)).setIconIndex(108).setItemName("gold_chunk").addTag("bta:ore_chunk");
	public static Item goldNugget = (new Item(131)).setIconIndex(107).setItemName("gold_nugget").addTag("bta:ore_nugget");

	public static Item burntMeat = (new ItemFood(140, 3)).setIconIndex(120).setItemName("burnt_meat").addTag("minecraft:food");
	public static Item curedMeat = (new ItemFood(141, 3)).setIconIndex(120).setItemName("cured_meat").addTag("minecraft:food");

	public static Item unlitTorch = new ItemUnlitTorch(Block.unlitTorch.blockID).setItemName("unlit_torch");
	public static Item torch = new ItemTorch(Block.torch.blockID).setItemName("torch");

	public static Item ingotDiamond = (new Item(1000)).setIconIndex(38).setItemName("ingot_diamond").addTag("minecraft:ingot");

	public static Item record13 = (new ItemRecord(2000, "13")).setIconIndex(240).setItemName("record_13");
	public static Item recordCat = (new ItemRecord(2001, "cat")).setIconIndex(241).setItemName("record_cat");

	public final int shiftedIndex;
	protected int maxStackSize = 64;
	protected int maxDamage = 32;
	protected int iconIndex;
	protected Set<String> tags;
	private String itemName;
	protected boolean bFull3D = false;

	protected Item(int itemID) {
		this.shiftedIndex = 256 + itemID;
		if(itemsList[256 + itemID] != null) {
			System.out.println("CONFLICT @ " + itemID);
		}

		itemsList[256 + itemID] = this;
	}

	public Item setIconIndex(int var1) {
		this.iconIndex = var1;
		return this;
	}

	public int getIconIndex(ItemStack var1) {
		return this.iconIndex;
	}

	public Item addTag(String tag) {
		if (this.tags == null) this.tags = new HashSet<String>();
		this.tags.add(tag);
		ItemTags.register(tag, this); // keep the reverse index in sync
		return this;
	}

	public boolean hasTag(String tag) {
		return this.tags != null && this.tags.contains(tag);
	}

	public Item setItemName(String name) {
		this.itemName = name;
		return this;
	}

	public String getItemName() {
		return this.itemName;
	}

	public String getDisplayName() {
		return Localization.get("item." + this.getItemName() + ".name");
	}

	public String getDescription() {
		String key = "item." + this.getItemName() + ".desc";
		return Localization.has(key) ? Localization.get(key) : null;
	}

	public void printInfo() {
		System.out.println("Item Name: " + this.getDisplayName());

		for (String tag : this.tags) {
			System.out.println(tag);
		}
	}

	public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, int var4, int var5, int var6, int var7) {
		return false;
	}

	public float getStrVsBlock(ItemStack var1, Block var2) {
		return 1.0F;
	}

	public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
		return var1;
	}

	public void onItemStackInit(ItemStack var1) {
	}

	public int getItemStackLimit() {
		return this.maxStackSize;
	}

	public int getMaxDamage() {
		return this.maxDamage;
	}

	public void hitEntity(ItemStack var1, EntityLiving var2) {
	}

	public void onBlockDestroyed(ItemStack var1, int var2, int var3, int var4, int var5) {
	}

	public int getDamageVsEntity(Entity var1) {
		return 1;
	}

	public boolean canHarvestBlock(Block var1) {
		return false;
	}

	public void saddleEntity(ItemStack var1, EntityLiving var2) {
	}

	public Item setFull3D() {
		this.bFull3D = true;
		return this;
	}

	public boolean isFull3D() {
		return this.bFull3D;
	}
}
