package net.minecraft.src;

public class ItemUnlitTorch extends ItemBlock {
	protected int blockID;

	public ItemUnlitTorch(int var1) {
		super(var1);
		this.blockID = Block.unlitTorch.blockID;
		this.maxStackSize = 1;
	}

	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side) {
		int blockID = world.getBlockId(x, y, z);
		if (blockID == Block.snow.blockID) {
			side = 0;
		} else if (blockID == Block.torch.blockID) {
			itemStack.itemID = Block.torch.blockID;
			return false;
		} else {
			if(side == 0) {
				--y;
			}

			if(side == 1) {
				++y;
			}

			if(side == 2) {
				--z;
			}

			if(side == 3) {
				++z;
			}

			if(side == 4) {
				--x;
			}

			if(side == 5) {
				++x;
			}
		}

		if(itemStack.stackSize == 0) {
			return false;
		} else {
			this.attemptedPlace(itemStack, world, x, y, z);
			if(world.canBlockBePlacedAt(this.blockID, x, y, z, false)) {
				Block var8 = Block.blocksList[this.blockID];
				if(world.setBlockAndMetadataWithNotify(x, y, z, this.blockID, this.getMetadata(itemStack))) {
					Block.blocksList[this.blockID].onBlockPlaced(world, x, y, z, side);
					world.playSoundEffect((double)((float)x + 0.5F), (double)((float)y + 0.5F), (double)((float)z + 0.5F), var8.stepSound.getStepSound(), (var8.stepSound.getVolume() + 1.0F) / 2.0F, var8.stepSound.getPitch() * 0.8F);
					--itemStack.stackSize;
				}
			}

			return true;
		}
	}

	protected void attemptedPlace(ItemStack var1, World var2, int var3, int var4, int var5) {
		int var6 = var2.getBlockId(var3, var4, var5);
		Block var7 = Block.blocksList[var6];
		if(var6 == Block.lavaStill.blockID || var6 == Block.lavaMoving.blockID || var7 instanceof BlockFire) {
			var1.itemID = Block.torch.blockID;
		}
	}
}
