package net.minecraft.src;

import java.util.HashSet;
import java.util.Set;

/**
 * One recipe ingredient. "#some:tag" matches any item with that tag; anything else
 * is an item name, or a block name if no item is called that.
 */
public class Ingredient {
	private final String tag; // null for name ingredients
	private final Set<Integer> ids = new HashSet<Integer>(); // empty for tag ingredients

	public Ingredient(String text) {
		if(text.startsWith("#")) {
			this.tag = text.substring(1);
			if(ItemTags.getItems(this.tag).isEmpty()) {
				System.out.println("Recipe uses a tag with no items: " + text);
			}

			return;
		}

		this.tag = null;
		for(int id = 256; id < Item.itemsList.length; ++id) {
			if(Item.itemsList[id] != null && text.equals(Item.itemsList[id].getItemName())) {
				this.ids.add(Integer.valueOf(id));
			}
		}

		if(this.ids.isEmpty()) {
			for(int id = 0; id < Block.blocksList.length; ++id) {
				if(Block.blocksList[id] != null && text.equals(Block.blocksList[id].getBlockName())) {
					this.ids.add(Integer.valueOf(id));
				}
			}
		}

		// fail at startup rather than leaving a recipe silently uncraftable
		if(this.ids.isEmpty()) throw new IllegalArgumentException("Unknown recipe ingredient: " + text);
	}

	public boolean matches(int id) {
		if(id < 0) return false;
		if(this.tag == null) return this.ids.contains(Integer.valueOf(id));
		return Item.itemsList[id] != null && Item.itemsList[id].hasTag(this.tag);
	}

	public boolean isTag() {
		return this.tag != null;
	}
}
