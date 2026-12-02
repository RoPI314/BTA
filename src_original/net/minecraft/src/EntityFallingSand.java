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
			int var1 = MathHelper.floor_double(this.posX);
			int var2 = MathHelper.floor_double(this.posY);
			int var3 = MathHelper.floor_double(this.posZ);
			if(this.worldObj.getBlockId(var1, var2, var3) == this.blockID) {
				this.worldObj.setBlock(var1, var2, var3, 0);
			}

			boolean var4 = false;
			if(this.worldObj.getBlockId(var1, var2, var3) == this.stepID) {
				this.worldObj.setBlockWithNotify(var1, var2, var3, 0);
				var4 = true;
			}

			Block var5 = Block.blocksList[this.blockID];
			if(this.onGround) {
				this.motionX *= (double)0.7F;
				this.motionZ *= (double)0.7F;
				this.motionY *= -0.5D;
				this.worldObj.playSoundAtEntity(this, var5.stepSound.getBreakSound(), (var5.stepSound.getVolume() + 1.0F) / 2.0F, var5.stepSound.getPitch() * 0.8F);
				this.setEntityDead();
				if(var4) {
					if(this.stepID < 0 || !this.worldObj.setBlockWithNotify(var1, var2, var3, this.blockID) || !this.worldObj.setBlockWithNotify(var1, var2 + 1, var3, this.stepID)) {
						this.dropItem(var5.idDropped(0, (ItemStack)null, this.worldObj.rand), var5.quantityDropped(this.worldObj.rand));
					}
				} else if(!this.worldObj.canBlockBePlacedAt(this.blockID, var1, var2, var3, true) || !this.worldObj.setBlockWithNotify(var1, var2, var3, this.blockID)) {
					this.dropItem(var5.idDropped(0, (ItemStack)null, this.worldObj.rand), var5.quantityDropped(this.worldObj.rand));
				}
			} else if(this.fallTime > 100) {
				this.dropItem(var5.idDropped(0, (ItemStack)null, this.worldObj.rand), var5.quantityDropped(this.worldObj.rand));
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
