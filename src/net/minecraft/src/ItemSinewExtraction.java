package net.minecraft.src;

public class ItemSinewExtraction extends ItemKnitting {
	public ItemSinewExtraction(int var1, int var2) {
		super(var1, var2);
	}

	protected ItemStack onItemKnitted() {
		return new ItemStack(Item.sinew);
	}
}