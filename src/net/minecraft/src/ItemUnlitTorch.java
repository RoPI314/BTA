package net.minecraft.src;

public class ItemUnlitTorch extends ItemBlock {
	protected int blockID;

	public ItemUnlitTorch(int var1) {
		super(var1);
		this.blockID = Block.unlitTorch.blockID;
		this.maxStackSize = 1;
	}

	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side) {
		int clickedID = world.getBlockId(x, y, z);
		if(clickedID == Block.snow.blockID) {
			side = 0;
		} else if(clickedID == Block.torch.blockID) {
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
			if(this.tryLightFromFire(itemStack, world, x, y, z)) {
				// lit from fire or lava, so don't place anything
				return true;
			}

			if(world.canBlockBePlacedAt(this.blockID, x, y, z, false)) {
				Block block = Block.blocksList[this.blockID];
				if(world.setBlockAndMetadataWithNotify(x, y, z, this.blockID, this.getMetadata(itemStack))) {
					block.onBlockPlaced(world, x, y, z, side);
					world.playSoundEffect((double)((float)x + 0.5F), (double)((float)y + 0.5F), (double)((float)z + 0.5F), block.stepSound.getStepSound(), (block.stepSound.getVolume() + 1.0F) / 2.0F, block.stepSound.getPitch() * 0.8F);
					--itemStack.stackSize;
				}
			}

			return true;
		}
	}

	protected boolean tryLightFromFire(ItemStack stack, World world, int x, int y, int z) {
		int id = world.getBlockId(x, y, z);
		Block block = Block.blocksList[id];
		if(id == Block.lavaStill.blockID || id == Block.lavaMoving.blockID || block instanceof BlockFire) {
			stack.itemID = Block.torch.blockID;
			return true;
		}

		return false;
	}
}