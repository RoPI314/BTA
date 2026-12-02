package net.minecraft.src;

import java.util.Random;

public class BlockStrippedLog extends Block {
	public static final int MAX_LEVEL = 4;

	protected BlockStrippedLog(int var1) {
		super(var1, 104, Material.wood);
		this.setLevelBounds(0);
	}

	private void setLevelBounds(int var1) {
		float var2 = 1.0F / 16.0F * (float)(var1 + 1);
		this.setBlockBounds(0.0F + var2, 0.0F, 0.0F + var2, 1.0F - var2, 1.0F, 1.0F - var2);
	}

	public void setBlockBoundsBasedOnState(IBlockAccess var1, int var2, int var3, int var4) {
		this.setLevelBounds(var1.getBlockMetadata(var2, var3, var4));
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World var1, int var2, int var3, int var4) {
		this.setBlockBoundsBasedOnState(var1, var2, var3, var4);
		return super.getCollisionBoundingBoxFromPool(var1, var2, var3, var4);
	}

	public AxisAlignedBB getSelectedBoundingBoxFromPool(World var1, int var2, int var3, int var4) {
		this.setBlockBoundsBasedOnState(var1, var2, var3, var4);
		return super.getSelectedBoundingBoxFromPool(var1, var2, var3, var4);
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		this.dropItems(var1, var2, var3, var4, Item.sawdust.shiftedIndex, 2);
	}

	public int quantityDropped(int metadata, ItemStack itemStack, Random var3) {
		int quantity = metadata < 4 ? 1 : 2;

		if(itemStack != null) {
			boolean isAxe = itemStack.getItem() instanceof ItemAxe;
			quantity = isAxe ? 2 : quantity;
		}

		return quantity;
	}

	public int idDropped(int metadata, ItemStack itemStack, Random var3) {
		int itemID = (metadata & 1) == 0 && metadata < 4 ? Item.stick.shiftedIndex : Item.sawdust.shiftedIndex;

		if(itemStack != null) {
			boolean isAxe = itemStack.getItem() instanceof ItemAxe;
			System.out.println(isAxe);
			itemID = isAxe ? Item.sawdust.shiftedIndex : itemID;
		}

		return itemID;
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		ItemStack itemStack = player.getCurrentEquippedItem();
		boolean isAxe = itemStack != null && (itemStack.getItem() instanceof ItemAxe);

		if(!isAxe) {
			if(metadata < MAX_LEVEL) {
				world.setBlockAndMetadata(x, y, z, this.blockID, metadata + 1);
			}
		}
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public int getBlockTextureFromSide(int var1) {
		return var1 <= 1 ? 105 : 104;
	}
}
