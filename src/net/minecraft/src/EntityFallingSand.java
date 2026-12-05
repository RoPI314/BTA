package net.minecraft.src;

public class EntityFallingSand extends Entity {
	public int blockID;
	public int stepID = -1;
	public int fallTime = 0;

	public EntityFallingSand(World var1) {
		super(var1);
	}

	public EntityFallingSand(World var1, float var2, float var3, float var4, int var5, int var6) {
		super(var1);
		this.blockID = var5;
		this.stepID = var6;
		this.preventEntitySpawning = true;
		this.setSize(0.98F, 0.98F);
		this.yOffset = this.height / 2.0F;
		this.setPosition((double)var2, (double)var3, (double)var4);
		this.motionX = 0.0D;
		this.motionY = 0.0D;
		this.motionZ = 0.0D;
		this.canTriggerWalking = false;
		this.prevPosX = (double)var2;
		this.prevPosY = (double)var3;
		this.prevPosZ = (double)var4;
	}

	public boolean canBeCollidedWith() {
		return !this.isDead;
	}

	protected boolean isCellReplaceable(int x, int y, int z) {
		int id = this.worldObj.getBlockId(x, y, z);
		Block block = Block.blocksList[id];

		if (block != null) {
			boolean replaceable = id == 0
					|| id == Block.fire.blockID
					|| id == Block.snow.blockID
					|| block instanceof BlockTorch;
			if(replaceable) {
				return true;
			}

			Material m = block.material;
			return m == Material.water || m == Material.lava;
		}
		return true;
	}

	protected boolean placeInCell(int x, int y, int z, int id) {
		if(!this.isCellReplaceable(x, y, z)) {
			return false;
		}

		int existing = this.worldObj.getBlockId(x, y, z);
		int meta = this.worldObj.getBlockMetadata(x, y, z);
		if(!this.worldObj.setBlockWithNotify(x, y, z, id)) {
			return false;
		}

		// give the torch back instead of deleting it
		if(existing > 0 && Block.blocksList[existing] instanceof BlockTorch) {
			Block.blocksList[existing].dropBlockAsItem(this.worldObj, (ItemStack)null, x, y, z, meta);
		}

		return true;
	}

	protected void dropBroken(Block block) {
		if(block instanceof BlockSand) {
			BlockSand s = (BlockSand)block;
			this.dropItem(s.idDroppedWhenFallingBroken(this.worldObj.rand), s.quantityDroppedWhenFallingBroken(this.worldObj.rand));
		} else {
			this.dropItem(block.idDropped(0, (ItemStack)null, this.worldObj.rand), block.quantityDropped(this.worldObj.rand));
		}
	}

	public void onUpdate() {
		if(this.blockID == 0) {
			this.setEntityDead();
		} else {
			this.prevPosX = this.posX;
			this.prevPosY = this.posY;
			this.prevPosZ = this.posZ;
			++this.fallTime;
			this.motionY -= (double)0.04F;
			this.moveEntity(this.motionX, this.motionY, this.motionZ);
			this.motionX *= (double)0.98F;
			this.motionY *= (double)0.98F;
			this.motionZ *= (double)0.98F;
			int bx = MathHelper.floor_double(this.posX);
			int by = MathHelper.floor_double(this.posY);
			int bz = MathHelper.floor_double(this.posZ);
			if(this.worldObj.getBlockId(bx, by, bz) == this.blockID) {
				this.worldObj.setBlockWithNotify(bx, by, bz, 0);
			}

			boolean step = false;
			if(this.worldObj.getBlockId(bx, by, bz) == this.stepID) {
				this.worldObj.setBlockWithNotify(bx, by, bz, 0);
				step = true;
			}

			Block block = Block.blocksList[this.blockID];
			if(this.onGround) {
				this.motionX *= (double)0.7F;
				this.motionZ *= (double)0.7F;
				this.motionY *= -0.5D;
				this.worldObj.playSoundAtEntity(this, block.stepSound.getBreakSound(), (block.stepSound.getVolume() + 1.0F) / 2.0F, block.stepSound.getPitch() * 0.8F);
				this.setEntityDead();

				boolean drop = false;
				if(step) {
					if(this.stepID < 0 || !this.worldObj.setBlockWithNotify(bx, by, bz, this.blockID) || !this.worldObj.setBlockWithNotify(bx, by + 1, bz, this.stepID)) {
						drop = true;
					}
				}  else {
					if(!this.placeInCell(bx, by, bz, this.blockID)) {
						drop = true;
					}
				}

				if (drop) this.dropBroken(block);
			} else if(this.fallTime > 100) {
				this.dropBroken(block);
				this.setEntityDead();
			}
		}

	}

	protected void writeEntityToNBT(NBTTagCompound var1) {
		var1.setByte("Tile", (byte)this.blockID);
	}

	protected void readEntityFromNBT(NBTTagCompound var1) {
		this.blockID = var1.getByte("Tile") & 255;
	}

	public float getShadowSize() {
		return 0.0F;
	}

	public World getWorld() {
		return this.worldObj;
	}
}
