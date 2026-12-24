package net.minecraft.src;

public class EntityPig extends EntityAnimal {
	public boolean saddled = false;

	public EntityPig(World var1) {
		super(var1);
		this.texture = "/mob/pig.png";
		this.setSize(0.9F, 0.9F);
		this.saddled = false;
	}

	public void writeEntityToNBT(NBTTagCompound NBT) {
		super.writeEntityToNBT(NBT);
		NBT.setBoolean("Saddle", this.saddled);
	}

	public void readEntityFromNBT(NBTTagCompound NBT) {
		super.readEntityFromNBT(NBT);
		this.saddled = NBT.getBoolean("Saddle");
	}

	protected String getLivingSound() {
		return "mob.pig";
	}

	protected String getHurtSound() {
		return "mob.pig";
	}

	protected String getDeathSound() {
		return "mob.pigdeath";
	}

	public boolean interact(EntityPlayer var1) {
		if(this.saddled) {
			var1.mountEntity(this);
			return true;
		} else {
			return false;
		}
	}

	protected int getDropItemId() {
		if (this.fire > 0) return Item.burntMeat.shiftedIndex;
		return Item.porkRaw.shiftedIndex;
	}
}
