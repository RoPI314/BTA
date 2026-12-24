package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;

public class EntityCow extends EntityAnimal {
	private int kickCooldown = 0;
	private boolean isKicking = false;
	private double kickRange = 3.5;

	public static final int KICK_ANIM_TICKS = 10; // the amount of ticks the kick animation should play for

	public EntityCow(World var1) {
		super(var1);
		this.texture = "/mob/cow.png";
		this.setSize(0.9F, 1.3F);
	}

	public int getKickCooldown() {
		return this.kickCooldown;
	}

	public void writeEntityToNBT(NBTTagCompound NBT) {
		super.writeEntityToNBT(NBT);
	}

	public void readEntityFromNBT(NBTTagCompound NBT) {
		super.readEntityFromNBT(NBT);
	}

	protected String getLivingSound() {
		return "mob.cow";
	}

	protected String getHurtSound() {
		return "mob.cowhurt";
	}

	protected String getDeathSound() {
		return "mob.cowhurt";
	}

	protected float getSoundVolume() {
		return 0.4F;
	}

	protected int getDropItemId() {
		return Item.leather.shiftedIndex;
	}

	public void attackSurroundingMobs() {
		AxisAlignedBB AABB = this.boundingBox.expand(this.kickRange, this.kickRange, this.kickRange);
		AABB.addCoord(this.posX, this.posY, this.posZ);

		List<Entity> targets = new ArrayList<Entity>(worldObj.getEntitiesWithinAABBExcludingEntity(this, AABB));
        for (Entity target : targets) {
            if (target instanceof EntityLiving) {
                EntityLiving entity = (EntityLiving) target;

                if (this.getDistanceSqToEntity(entity) <= kickRange * kickRange) {
                    this.kickCooldown = 0;
                    entity.attackEntityFrom(this, 7, "%s was pummeled to death by a Cow");
                }
            }
        }
	}

	public void eventEntityHurt(Entity attacker) {
		super.eventEntityHurt(attacker);

		if (this.kickCooldown < 50 || isKicking) return;
		isKicking = true;
		try {
			attackSurroundingMobs();
		} finally {
			isKicking = false;
		}
	}

	public void eventEntityUpdate() {
		++this.kickCooldown;
	}

	public boolean interact(EntityPlayer var1) {
		ItemStack var2 = var1.inventory.getCurrentItem();
		if(var2 != null && var2.itemID == Item.bucketEmpty.shiftedIndex) {
			var1.inventory.setInventorySlotContents(var1.inventory.currentItem, new ItemStack(Item.bucketMilk));
			return true;
		} else {
			return false;
		}
	}
}
