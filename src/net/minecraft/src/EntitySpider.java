package net.minecraft.src;

public class EntitySpider extends EntityMob {
	public EntitySpider(World var1) {
		super(var1);
		this.texture = "/mob/spider.png";
		this.setSize(1.4F, 0.9F);
		this.moveSpeed = 0.8F;
	}

	public double getMountedYOffset() {
		return (double)this.height * 0.75D - 0.5D;
	}

	protected Entity findPlayerToAttack() {
		float brightness = this.getBrightness(1.0F);
		if(brightness < 0.5F || this.shouldGetBloodmoonBuffs()) {
			return this.worldObj.getClosestPlayerToEntity(this, this.viewRange, true);
		} else {
			return null;
		}
	}

	protected String getLivingSound() {
		return "mob.spider";
	}

	protected String getHurtSound() {
		return "mob.spider";
	}

	protected String getDeathSound() {
		return "mob.spiderdeath";
	}

	protected void attackEntity(Entity entity, float var2) {
		float brightness = this.getBrightness(1.0F);
		if(brightness > 0.5F && !this.shouldGetBloodmoonBuffs() && this.rand.nextInt(100) == 0) {
			this.entityToAttack = null;
		} else if(var2 > 2.0F && var2 < 6.0F && this.rand.nextInt(10) == 0) {
			if(this.onGround) {
				double var4 = entity.posX - this.posX;
				double var6 = entity.posZ - this.posZ;
				float var8 = MathHelper.sqrt_double(var4 * var4 + var6 * var6);
				this.motionX = var4 / (double)var8 * 0.5D * (double)0.8F + this.motionX * (double)0.2F;
				this.motionZ = var6 / (double)var8 * 0.5D * (double)0.8F + this.motionZ * (double)0.2F;
				this.motionY = (double)0.4F;
			}
		} else {
			super.attackEntity(entity, var2);
		}

	}

	public String getAttackMessage() {
		return "%s was eaten alive by a Spider";
	}

	public void writeEntityToNBT(NBTTagCompound var1) {
		super.writeEntityToNBT(var1);
	}

	public void readEntityFromNBT(NBTTagCompound NBT) {
		super.readEntityFromNBT(NBT);
	}

	protected int getDropItemId() {
		return Item.silk.shiftedIndex;
	}
}
