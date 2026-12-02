package net.minecraft.src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class CraftingManager {
	private static final CraftingManager instance = new CraftingManager();
	private List recipes = new ArrayList();

	public static final CraftingManager getInstance() {
		return instance;
	}

	private CraftingManager() {
		(new RecipesTools()).addRecipes(this);
		(new RecipesWeapons()).addRecipes(this);
		(new RecipesIngots()).addRecipes(this);
		(new RecipesFood()).addRecipes(this);
		(new RecipesCrafting()).addRecipes(this);
		(new RecipesArmor()).addRecipes(this);
		this.addRecipe(new ItemStack(Item.paper, 3), new Object[]{"###", Character.valueOf('#'), Item.reed});
		this.addRecipe(new ItemStack(Item.book, 1), new Object[]{"#", "#", "#", Character.valueOf('#'), Item.paper});
		this.addRecipe(new ItemStack(Block.fence, 2), new Object[]{"###", "###", Character.valueOf('#'), Item.stick});
		this.addRecipe(new ItemStack(Block.jukebox, 1), new Object[]{"###", "#X#", "###", Character.valueOf('#'), Block.planks, Character.valueOf('X'), Item.diamond});
		this.addRecipe(new ItemStack(Block.bookshelf, 1), new Object[]{"###", "XXX", "###", Character.valueOf('#'), Block.planks, Character.valueOf('X'), Item.book});
		this.addRecipe(new ItemStack(Block.cloth, 1), new Object[]{"###", "###", "###", Character.valueOf('#'), Item.silk});
		this.addRecipe(new ItemStack(Block.tnt, 1), new Object[]{"X#X", "#X#", "X#X", Character.valueOf('X'), Item.gunpowder, Character.valueOf('#'), Block.sand});
		this.addRecipe(new ItemStack(Block.stairSingle, 3), new Object[]{"###", Character.valueOf('#'), Block.cobblestone});
		this.addRecipe(new ItemStack(Block.ladder, 1), new Object[]{"# #", "###", "# #", Character.valueOf('#'), Item.stick});
		this.addRecipe(new ItemStack(Item.doorWood, 1), new Object[]{"##", "##", "##", Character.valueOf('#'), Block.planks});
		this.addRecipe(new ItemStack(Item.doorSteel, 1), new Object[]{"##", "##", "##", Character.valueOf('#'), Item.ingotIron});
		this.addRecipe(new ItemStack(Item.sign, 1), new Object[]{"###", "###", " X ", Character.valueOf('#'), Block.planks, Character.valueOf('X'), Item.stick});
		this.addRecipe(new ItemStack(Item.stick, 2), new Object[]{"#", Character.valueOf('#'), Block.wood});
		this.addRecipe(new ItemStack(Item.stick, 4), new Object[]{"#", "#", Character.valueOf('#'), Block.planks});
		this.addRecipe(new ItemStack(Item.bowlEmpty, 4), new Object[]{"# #", " # ", Character.valueOf('#'), Block.planks});
		this.addRecipe(new ItemStack(Block.minecartTrack, 16), new Object[]{"X X", "X#X", "X X", Character.valueOf('X'), Item.ingotIron, Character.valueOf('#'), Item.stick});
		this.addRecipe(new ItemStack(Item.minecartEmpty, 1), new Object[]{"# #", "###", Character.valueOf('#'), Item.ingotIron});
		this.addRecipe(new ItemStack(Item.minecartBox, 1), new Object[]{"A", "B", Character.valueOf('A'), Block.chest, Character.valueOf('B'), Item.minecartEmpty});
		this.addRecipe(new ItemStack(Item.minecartEngine, 1), new Object[]{"A", "B", Character.valueOf('A'), Block.stoneOvenIdle, Character.valueOf('B'), Item.minecartEmpty});
		this.addRecipe(new ItemStack(Item.boat, 1), new Object[]{"# #", "###", Character.valueOf('#'), Block.planks});
		this.addRecipe(new ItemStack(Item.bucketEmpty, 1), new Object[]{"# #", " # ", Character.valueOf('#'), Item.ingotIron});
		this.addRecipe(new ItemStack(Item.striker, 1), new Object[]{"A ", " B", Character.valueOf('A'), Item.ingotIron, Character.valueOf('B'), Item.flint});
		this.addRecipe(new ItemStack(Item.bread, 1), new Object[]{"###", Character.valueOf('#'), Item.wheat});
		this.addRecipe(new ItemStack(Block.stairCompactWood, 4), new Object[]{"#  ", "## ", "###", Character.valueOf('#'), Block.planks});
		this.addRecipe(new ItemStack(Item.fishingRod, 1), new Object[]{"  #", " #X", "# X", Character.valueOf('#'), Item.stick, Character.valueOf('X'), Item.silk});
		this.addRecipe(new ItemStack(Block.stairCompactStone, 4), new Object[]{"#  ", "## ", "###", Character.valueOf('#'), Block.cobblestone});
		this.addRecipe(new ItemStack(Item.painting, 1), new Object[]{"###", "#X#", "###", Character.valueOf('#'), Item.stick, Character.valueOf('X'), Block.cloth});
		this.addRecipe(new ItemStack(Item.appleGold, 1), new Object[]{"###", "#X#", "###", Character.valueOf('#'), Block.blockGold, Character.valueOf('X'), Item.appleRed});
		this.addRecipe(new ItemStack(Block.lever, 1), new Object[]{"X", "#", Character.valueOf('#'), Block.cobblestone, Character.valueOf('X'), Item.stick});
		this.addRecipe(new ItemStack(Block.torchRedstoneActive, 1), new Object[]{"X", "#", Character.valueOf('#'), Item.stick, Character.valueOf('X'), Item.redstone});
		this.addRecipe(new ItemStack(Item.compass, 1), new Object[]{" # ", "#X#", " # ", Character.valueOf('#'), Item.ingotIron, Character.valueOf('X'), Item.redstone});
		this.addRecipe(new ItemStack(Block.button, 1), new Object[]{"#", "#", Character.valueOf('#'), Block.stone});
		this.addRecipe(new ItemStack(Block.pressurePlateStone, 1), new Object[]{"###", Character.valueOf('#'), Block.stone});
		this.addRecipe(new ItemStack(Block.pressurePlateWood, 1), new Object[]{"###", Character.valueOf('#'), Block.planks});
		this.addRecipe(new ItemStack(Item.pointyStick, 1), new Object[]{"#", Character.valueOf('#'), Item.stick});
		this.addRecipe(new ItemStack(Item.sharpStone, 1), new Object[]{"#", Character.valueOf('#'), Item.looseStone});
		this.addRecipe(new ItemStack(Item.ironChisel, 1), new Object[]{"#", "#", Character.valueOf('#'), Item.ironNugget});
		this.addRecipe(new ItemStack(Item.axeStone, 1), new Object[]{"AB", "AC", Character.valueOf('A'), Item.looseStone, Character.valueOf('B'), Item.silk, Character.valueOf('C'), Item.stick});
		this.addRecipe(new ItemStack(Item.shovelStone, 1), new Object[]{" A", "BC", Character.valueOf('A'), Item.looseStone, Character.valueOf('B'), Item.silk, Character.valueOf('C'), Item.stick});
		this.addRecipe(new ItemStack(Item.pickaxeStone, 1), new Object[]{"AAA", "BC ", " C ", Character.valueOf('A'), Item.looseStone, Character.valueOf('B'), Item.silk, Character.valueOf('C'), Item.stick});
		this.addRecipe(new ItemStack(Item.firePlough, 1), new Object[]{"##", Character.valueOf('#'), Item.stick});
		this.addRecipe(new ItemStack(Item.unlitTorch, 1), new Object[]{"X", "#", Character.valueOf('X'), Item.coal, Character.valueOf('#'), Item.stick});
		this.addRecipe(new ItemStack(Item.club, 1), new Object[]{"A", "A", Character.valueOf('A'), Item.stick});
		this.addRecipe(new ItemStack(Item.boneClub, 1), new Object[]{"A", "A", Character.valueOf('A'), Item.bone});
		this.addRecipe(new ItemStack(Block.looseDirtStep, 1), new Object[]{"##", "##", Character.valueOf('#'), Item.dirtChunk});
		this.addRecipe(new ItemStack(Block.looseDirtStep, 4), new Object[]{"##", Character.valueOf('#'), Block.looseDirt});
		this.addRecipe(new ItemStack(Block.looseDirt, 1), new Object[]{"#", "#", Character.valueOf('#'), Block.looseDirtStep});
		this.addRecipe(new ItemStack(Block.sandStep, 1), new Object[]{"##", "##", Character.valueOf('#'), Item.sandChunk});
		this.addRecipe(new ItemStack(Block.sandStep, 4), new Object[]{"##", Character.valueOf('#'), Block.sand});
		this.addRecipe(new ItemStack(Block.sand, 1), new Object[]{"#", "#", Character.valueOf('#'), Block.sandStep});
		this.addRecipe(new ItemStack(Block.gravelStep, 1), new Object[]{"##", "##", Character.valueOf('#'), Item.gravelChunk});
		this.addRecipe(new ItemStack(Block.gravelStep, 4), new Object[]{"##", Character.valueOf('#'), Block.gravel});
		this.addRecipe(new ItemStack(Block.gravel, 1), new Object[]{"#", "#", Character.valueOf('#'), Block.gravelStep});
		this.addRecipe(new ItemStack(Block.looseBrickStep, 1), new Object[]{"##", "##", Character.valueOf('#'), Item.brick});
		this.addRecipe(new ItemStack(Block.looseBrickStep, 4), new Object[]{"##", Character.valueOf('#'), Block.looseBrick});
		this.addRecipe(new ItemStack(Block.looseBrick, 1), new Object[]{"#", "#", Character.valueOf('#'), Block.looseBrickStep});
		this.addRecipe(new ItemStack(Item.dirtChunk, 4), new Object[]{"#", Character.valueOf('#'), Block.looseDirtStep});
		this.addRecipe(new ItemStack(Item.dirtChunk, 8), new Object[]{"#", Character.valueOf('#'), Block.looseDirt});
		this.addRecipe(new ItemStack(Item.sandChunk, 4), new Object[]{"#", Character.valueOf('#'), Block.sandStep});
		this.addRecipe(new ItemStack(Item.sandChunk, 8), new Object[]{"#", Character.valueOf('#'), Block.sand});
		this.addRecipe(new ItemStack(Item.gravelChunk, 4), new Object[]{"#", Character.valueOf('#'), Block.gravelStep});
		this.addRecipe(new ItemStack(Item.gravelChunk, 8), new Object[]{"#", Character.valueOf('#'), Block.gravel});
		this.addRecipe(new ItemStack(Item.brick, 4), new Object[]{"#", Character.valueOf('#'), Block.looseBrickStep});
		this.addRecipe(new ItemStack(Item.brick, 8), new Object[]{"#", Character.valueOf('#'), Block.looseBrick});
		this.addRecipe(new ItemStack(Item.coal, 1), new Object[]{"##", Character.valueOf('#'), Item.coalDust});
		this.addRecipe(new ItemStack(Item.coal, 1), new Object[]{"#", "#", Character.valueOf('#'), Item.coalDust});
		this.addRecipe(new ItemStack(Item.ironChunk, 1), new Object[]{"##", Character.valueOf('#'), Item.ironDust});
		this.addRecipe(new ItemStack(Item.ironChunk, 1), new Object[]{"#", "#", Character.valueOf('#'), Item.ironDust});
		this.addRecipe(new ItemStack(Block.brickOvenIdle, 1), new Object[]{"##", "##", Character.valueOf('#'), Block.looseBrickStep});
		Collections.sort(this.recipes, new RecipeSorter(this));
		System.out.println(this.recipes.size() + " recipes");
	}

	void addRecipe(ItemStack var1, Object... var2) {
		String var3 = "";
		int var4 = 0;
		int var5 = 0;
		int var6 = 0;
		int var8;
		if(var2[var4] instanceof String[]) {
			String[] var11 = (String[])((String[])((String[])var2[var4++]));

			for(var8 = 0; var8 < var11.length; ++var8) {
				String var9 = var11[var8];
				++var6;
				var5 = var9.length();
				var3 = var3 + var9;
			}
		} else {
			while(var2[var4] instanceof String) {
				String var7 = (String)var2[var4++];
				++var6;
				var5 = var7.length();
				var3 = var3 + var7;
			}
		}

		HashMap var12;
		for(var12 = new HashMap(); var4 < var2.length; var4 += 2) {
			Character var13 = (Character)var2[var4];
			var8 = 0;
			if(var2[var4 + 1] instanceof Item) {
				var8 = ((Item)var2[var4 + 1]).shiftedIndex;
			} else if(var2[var4 + 1] instanceof Block) {
				var8 = ((Block)var2[var4 + 1]).blockID;
			}

			var12.put(var13, Integer.valueOf(var8));
		}

		int[] var14 = new int[var5 * var6];

		for(var8 = 0; var8 < var5 * var6; ++var8) {
			char var10 = var3.charAt(var8);
			if(var12.containsKey(Character.valueOf(var10))) {
				var14[var8] = ((Integer)var12.get(Character.valueOf(var10))).intValue();
			} else {
				var14[var8] = -1;
			}
		}

		this.recipes.add(new CraftingRecipe(var5, var6, var14, var1));
	}

	public ItemStack findMatchingRecipe(int[] var1) {
		for(int var2 = 0; var2 < this.recipes.size(); ++var2) {
			CraftingRecipe var3 = (CraftingRecipe)this.recipes.get(var2);
			if(var3.matches(var1)) {
				return var3.getCraftingResult(var1);
			}
		}

		return null;
	}
}
