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
		(new RecipesChisels()).addRecipes(this);
		(new RecipesWeapons()).addRecipes(this);
		(new RecipesIngots()).addRecipes(this);
		(new RecipesFood()).addRecipes(this);
		(new RecipesCrafting()).addRecipes(this);
		(new RecipesArmor()).addRecipes(this);
		(new RecipesMaterials()).addRecipes(this);

		// Loose Cobblestone Recipes
		this.addRecipe(new ItemStack(Block.looseCobblestoneStep, 1), "##", "##", Character.valueOf('#'), "loose_stone");
		this.addRecipe(new ItemStack(Block.looseCobblestoneDeepslateStep, 1), "##", "##", Character.valueOf('#'), "loose_deepslate");
		this.addRecipe(new ItemStack(Block.looseCobblestoneBlackstoneStep, 1), "##", "##", Character.valueOf('#'), "loose_blackstone");
		this.addRecipe(new ItemStack(Block.looseCobblestoneStep, 4), "##", Character.valueOf('#'), "loose_cobblestone");
		this.addRecipe(new ItemStack(Block.looseCobblestoneDeepslateStep, 4), "##", Character.valueOf('#'), "loose_cobblestone_deepslate");
		this.addRecipe(new ItemStack(Block.looseCobblestoneBlackstoneStep, 4), "##", Character.valueOf('#'), "loose_cobblestone_blackstone");
		this.addShapelessRecipe(new ItemStack(Block.looseCobblestone, 1), "loose_cobblestone_step", "loose_cobblestone_step");
		this.addShapelessRecipe(new ItemStack(Block.looseCobblestoneDeepslate, 1), "loose_cobblestone_deepslate_step", "loose_cobblestone_deepslate_step");
		this.addShapelessRecipe(new ItemStack(Block.looseCobblestoneBlackstone, 1), "loose_cobblestone_blackstone_step", "loose_cobblestone_blackstone_step");
		this.addRecipe(new ItemStack(Item.looseStone, 8), "#", Character.valueOf('#'), "loose_cobblestone");
		this.addRecipe(new ItemStack(Item.looseDeepslate, 8), "#", Character.valueOf('#'), "loose_cobblestone_deepslate");
		this.addRecipe(new ItemStack(Item.looseBlackstone, 8), "#", Character.valueOf('#'), "loose_cobblestone_blackstone");

		this.addRecipe(new ItemStack(Item.paper, 3), new Object[]{"###", Character.valueOf('#'), "reed"});
		this.addRecipe(new ItemStack(Item.book, 1), new Object[]{"#", "#", "#", Character.valueOf('#'), "paper"});
		this.addRecipe(new ItemStack(Block.fence, 2), new Object[]{"###", "###", Character.valueOf('#'), "stick"});
		this.addRecipe(new ItemStack(Block.jukebox, 1), new Object[]{"###", "#X#", "###", Character.valueOf('#'), "planks", Character.valueOf('X'), "diamond"});
		this.addRecipe(new ItemStack(Block.bookshelf, 1), new Object[]{"###", "XXX", "###", Character.valueOf('#'), "planks", Character.valueOf('X'), "book"});
		this.addRecipe(new ItemStack(Block.cloth, 1), new Object[]{"###", "###", "###", Character.valueOf('#'), "#minecraft:string"});
		this.addRecipe(new ItemStack(Block.tnt, 1), new Object[]{"X#X", "#X#", "X#X", Character.valueOf('X'), "gunpowder", Character.valueOf('#'), "sand"});
		this.addRecipe(new ItemStack(Block.stairSingle, 3), new Object[]{"###", Character.valueOf('#'), "cobblestone"});
		this.addRecipe(new ItemStack(Block.ladder, 2), new Object[]{"#S#", "###", "#S#", Character.valueOf('#'), "stick", Character.valueOf('S'), "#minecraft:string"});
		this.addRecipe(new ItemStack(Item.doorWood, 1), new Object[]{"##", "##", "##", Character.valueOf('#'), "planks"});
		this.addRecipe(new ItemStack(Item.doorSteel, 1), new Object[]{"##", "##", "##", Character.valueOf('#'), "ingot_iron"});
		this.addRecipe(new ItemStack(Item.sign, 1), new Object[]{"###", "###", " X ", Character.valueOf('#'), "planks", Character.valueOf('X'), "stick"});
		this.addRecipe(new ItemStack(Item.stick, 4), new Object[]{"#", "#", Character.valueOf('#'), "planks"});
		this.addRecipe(new ItemStack(Item.bowlEmpty, 4), new Object[]{"# #", " # ", Character.valueOf('#'), "planks"});
		this.addRecipe(new ItemStack(Block.minecartTrack, 16), new Object[]{"X X", "X#X", "X X", Character.valueOf('X'), "ingot_iron", Character.valueOf('#'), "stick"});
		this.addRecipe(new ItemStack(Item.minecartEmpty, 1), new Object[]{"# #", "###", Character.valueOf('#'), "ingot_iron"});
		this.addRecipe(new ItemStack(Item.minecartBox, 1), new Object[]{"A", "B", Character.valueOf('A'), "chest", Character.valueOf('B'), "minecart_empty"});
		this.addRecipe(new ItemStack(Item.minecartEngine, 1), new Object[]{"A", "B", Character.valueOf('A'), "stone_oven_idle", Character.valueOf('B'), "minecart_empty"});
		this.addRecipe(new ItemStack(Item.boat, 1), new Object[]{"# #", "###", Character.valueOf('#'), "planks"});
		this.addRecipe(new ItemStack(Item.bucketEmpty, 1), new Object[]{"# #", " # ", Character.valueOf('#'), "ingot_iron"});
		this.addRecipe(new ItemStack(Item.bread, 1), new Object[]{"###", Character.valueOf('#'), "wheat"});
		this.addRecipe(new ItemStack(Block.stairCompactWood, 4), new Object[]{"#  ", "## ", "###", Character.valueOf('#'), "planks"});
		this.addRecipe(new ItemStack(Block.stairCompactStone, 4), new Object[]{"#  ", "## ", "###", Character.valueOf('#'), "cobblestone"});
		this.addRecipe(new ItemStack(Item.painting, 1), new Object[]{"###", "#X#", "###", Character.valueOf('#'), "stick", Character.valueOf('X'), "cloth"});
		this.addRecipe(new ItemStack(Item.appleGold, 1), new Object[]{"###", "#X#", "###", Character.valueOf('#'), "block_gold", Character.valueOf('X'), "apple_red"});
		this.addRecipe(new ItemStack(Block.lever, 1), new Object[]{"X", "#", Character.valueOf('#'), "cobblestone", Character.valueOf('X'), "stick"});
		this.addRecipe(new ItemStack(Block.torchRedstoneActive, 1), new Object[]{"X", "#", Character.valueOf('#'), "stick", Character.valueOf('X'), "redstone"});
		this.addRecipe(new ItemStack(Item.compass, 1), new Object[]{" # ", "#X#", " # ", Character.valueOf('#'), "ingot_iron", Character.valueOf('X'), "redstone"});
		this.addRecipe(new ItemStack(Block.button, 1), new Object[]{"#", "#", Character.valueOf('#'), "stone"});
		this.addRecipe(new ItemStack(Block.pressurePlateStone, 1), new Object[]{"###", Character.valueOf('#'), "stone"});
		this.addRecipe(new ItemStack(Block.pressurePlateWood, 1), new Object[]{"###", Character.valueOf('#'), "planks"});

		this.addRecipe(new ItemStack(Block.looseDirtStep, 1), "##", "##", Character.valueOf('#'), "dirt_chunk");
		this.addRecipe(new ItemStack(Block.looseDirtStep, 4), "##", Character.valueOf('#'), "loose_dirt");
		this.addShapelessRecipe(new ItemStack(Block.looseDirt, 1), "loose_dirt_step", "loose_dirt_step");
		this.addRecipe(new ItemStack(Block.sandStep, 1), "##", "##", Character.valueOf('#'), "sand_chunk");
		this.addRecipe(new ItemStack(Block.sandStep, 4), "##", Character.valueOf('#'), "sand");
		this.addShapelessRecipe(new ItemStack(Block.sand, 1), "sand_step", "sand_step");
		this.addRecipe(new ItemStack(Block.gravelStep, 1), "##", "##", Character.valueOf('#'), "gravel_chunk");
		this.addRecipe(new ItemStack(Block.gravelStep, 4), "##", Character.valueOf('#'), "gravel");
		this.addShapelessRecipe(new ItemStack(Block.gravel, 1), "gravel_step", "gravel_step");

		this.addRecipe(new ItemStack(Item.dirtChunk, 4), new Object[]{"#", Character.valueOf('#'), "loose_dirt_step"});
		this.addRecipe(new ItemStack(Item.dirtChunk, 8), new Object[]{"#", Character.valueOf('#'), "loose_dirt"});
		this.addRecipe(new ItemStack(Item.sandChunk, 4), new Object[]{"#", Character.valueOf('#'), "sand_step"});
		this.addRecipe(new ItemStack(Item.sandChunk, 8), new Object[]{"#", Character.valueOf('#'), "sand"});
		this.addRecipe(new ItemStack(Item.gravelChunk, 4), new Object[]{"#", Character.valueOf('#'), "gravel_step"});
		this.addRecipe(new ItemStack(Item.gravelChunk, 8), new Object[]{"#", Character.valueOf('#'), "gravel"});

		this.addRecipe(new ItemStack(Item.brick, 4), new Object[]{"#", Character.valueOf('#'), "loose_brick_step"});
		this.addRecipe(new ItemStack(Item.brick, 8), new Object[]{"#", Character.valueOf('#'), "loose_brick"});
		this.addRecipe(new ItemStack(Block.looseBrickStep, 1), new Object[]{"##", "##", Character.valueOf('#'), "brick"});
		this.addRecipe(new ItemStack(Block.looseBrickStep, 4), new Object[]{"##", Character.valueOf('#'), "loose_brick"});
		this.addRecipe(new ItemStack(Block.looseBrick, 1), new Object[]{"#", "#", Character.valueOf('#'), "loose_brick_step"});
		this.addRecipe(new ItemStack(Block.brickOvenIdle, 1), new Object[]{"##", "##", Character.valueOf('#'), "loose_brick_step"});

		this.addRecipe(new ItemStack(Item.ingotIron, 1), new Object[]{"###", "###", "###", Character.valueOf('#'), "iron_nugget"});
		this.addRecipe(new ItemStack(Item.ironNugget, 9), new Object[]{"#", Character.valueOf('#'), "ingot_iron"});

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

		HashMap<Character, Ingredient> var12 = new HashMap<Character, Ingredient>();
		for(; var4 < var2.length; var4 += 2) {
			var12.put((Character)var2[var4], new Ingredient((String)var2[var4 + 1]));
		}

		// keys missing from the map, such as spaces, are empty slots (null)
		Ingredient[] var14 = new Ingredient[var5 * var6];

		for(var8 = 0; var8 < var5 * var6; ++var8) {
			var14[var8] = var12.get(Character.valueOf(var3.charAt(var8)));
		}

		this.recipes.add(new CraftingRecipe(var5, var6, var14, var1));
	}

	ShapelessRecipe addShapelessRecipe(ItemStack result, Object... ingredients) {
		if(ingredients.length > 9) {
			throw new IllegalArgumentException("Shapeless recipe has more than 9 ingredients");
		}

		Ingredient[] parsed = new Ingredient[ingredients.length];
		for(int i = 0; i < ingredients.length; ++i) {
			parsed[i] = new Ingredient((String)ingredients[i]);
		}

		ShapelessRecipe recipe = new ShapelessRecipe(parsed, result);
		this.recipes.add(recipe);
		return recipe;
	}

	public IRecipe findRecipe(int[] var1) {
		for(int var2 = 0; var2 < this.recipes.size(); ++var2) {
			IRecipe var3 = (IRecipe)this.recipes.get(var2);
			if(var3.matchesGrid(var1)) {
				return var3;
			}
		}
		return null;
	}

	public ItemStack findMatchingRecipe(int[] var1) {
		IRecipe var2 = this.findRecipe(var1);
		return var2 == null ? null : var2.craftResult(var1);
	}
}
