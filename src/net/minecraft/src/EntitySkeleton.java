package net.minecraft.src;

import java.util.Random;

public class EntitySkeleton extends EntityMob {
	protected float shootRange = 16.0F; // how far a skeleton can shoot
	protected float arrowSpeed = 1.25F; // speed of an arrow

	public EntitySkeleton(World var1) {
		super(var1);
		this.texture = "/mob/skeleton.png";
	}

	protected String getLivingSound() {
		return "mob.skeleton";
	}

	protected String getHurtSound() {
		return "mob.skeletonhurt";
	}

	protected String getDeathSound() {
		return "mob.skeletonhurt";
	}

	public void onLivingUpdate() {
		if(this.worldObj.isDaytime()) {
			float brightness = this.getBrightness(1.0F);
			if(brightness > 0.5F && this.worldObj.canBlockSeeTheSky(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ)) && this.rand.nextFloat() * 30.0F < (brightness - 0.4F) * 2.0F) {
				this.fire = 300;
			}
		}

		// shoot range doubles during bloodmoons
		this.shootRange = this.shouldGetBloodmoonBuffs() ? 32.0F : 16.0F;

		super.onLivingUpdate();
	}

	// Returns true if a pitch was found and the arrow's motion was set.
	private boolean aimArrowAt(EntityArrow arrow, double speed, double px, double py, double pz) {
		double dx = px - arrow.posX;
		double dy = py - arrow.posY;
		double dz = pz - arrow.posZ;
		double dist = MathHelper.sqrt_double(dx * dx + dz * dz);
		if (dist < 1.0E-6D) return false;

		// Scan upward from straight down; the first sign change is the flat (direct) shot.
		double step = Math.toRadians(0.5D);
		double lo = -Math.PI / 2D;
		double loErr = heightErrorAtDistance(lo, speed, dist, dy);
		double found = Double.NaN;

		for (double a = lo + step; a <= Math.PI / 4D; a += step) {
			double err = heightErrorAtDistance(a, speed, dist, dy);
			if (!Double.isNaN(err) && !Double.isNaN(loErr) && loErr < 0 && err >= 0) {
				// Bisect between lo and a
				double l = a - step, h = a;
				for (int i = 0; i < 40; i++) {
					double m = (l + h) * 0.5D;
					double e = heightErrorAtDistance(m, speed, dist, dy);
					if (Double.isNaN(e) || e < 0) l = m; else h = m;
				}
				found = (l + h) * 0.5D;
				break;
			}
			lo = a;
			loErr = err;
		}
		if (Double.isNaN(found)) return false; // out of range

		double ux = dx / dist, uz = dz / dist;
		double cos = Math.cos(found);
		arrow.motionX = ux * cos * speed;
		arrow.motionY = Math.sin(found) * speed;
		arrow.motionZ = uz * cos * speed;

		// Keep rotation consistent with what setArrowHeading would do
		arrow.prevRotationYaw = arrow.rotationYaw = (float) (Math.atan2(dx, dz) * 180D / Math.PI);
		arrow.prevRotationPitch = arrow.rotationPitch = (float) (-found * 180D / Math.PI); // MC pitch: down is positive
		return true;
	}

	// Height of the arrow (relative to launch) when it has traveled `dist` horizontally,
	// minus the target height. NaN if it never gets that far.
	private double heightErrorAtDistance(double elevation, double speed, double dist, double targetDy) {
		double vh = Math.cos(elevation) * speed;
		double vy = Math.sin(elevation) * speed;
		double x = 0D, y = 0D;

		for (int tick = 0; tick < 1200; tick++) {
			double nx = x + vh;
			double ny = y + vy;
			if (nx >= dist) {
				// Interpolate within this tick
				double t = (dist - x) / vh;
				return (y + vy * t) - targetDy;
			}
			x = nx;
			y = ny;

			// Account for air drag & gravity
			vh *= 0.99D;
			vy *= 0.99D;
			vy -= 0.03D;
			if (vh < 1.0E-6D) break;
		}
		return Double.NaN;
	}

	// Gets the estimated time in ticks taken for an arrow to travel to the target position
	private float airTimeForArrow(EntityArrow arrow, double dx, double dy, double dz, float speed) {
		double dist = MathHelper.sqrt_double(dx * dx + dy * dy + dz * dz);
		return (float) (dist / speed);
	}


	protected void shootAtEntity(Entity entity) {
		// Spawn & position arrow
		EntityArrow arrow = new EntityArrow(this.worldObj, this);
		arrow.posY += 1.3999999761581421D; // what the fuck?

		// Predict the position the target will be in when the arrow reaches it.
		double dx = entity.posX - arrow.posX;
		double dy = entity.posY - arrow.posY;
		double dz = entity.posZ - arrow.posZ;
		float speed = 1.25F;
		float time = airTimeForArrow(arrow, dx, dy, dz, speed);

		double px = entity.posX, py = entity.posY, pz = entity.posZ;
		px += entity.motionX * time;
		py += entity.motionY * time * 0.2F; // Dampen vertical movement
		pz += entity.motionZ * time;

		this.worldObj.playSoundAtEntity(this, "random.bow", 1.0F, 1.0F / (this.rand.nextFloat() * 0.4F + 0.8F));
		if (!aimArrowAt(arrow, this.arrowSpeed, px, py, pz)) {
			// Fallback to vanilla
			float scaledDist = MathHelper.sqrt_double(dx * dx + dz * dz) * 0.2F;
			dy = py - (double)0.2F - arrow.posY;
			dy += (double)scaledDist; // Account for gravity
			arrow.setArrowHeading(dx, dy, dz, speed, 12.0F);
		}

		this.worldObj.spawnEntityInWorld(arrow);
	}

	protected void attackEntity(Entity entity, float range) {
		if(range < this.shootRange) {
			if(this.attackTime <= 0) {
				shootAtEntity(entity);
				this.attackTime = 30;
			}

			double dx = entity.posX - this.posX;
			double dy = entity.posZ - this.posZ;
			this.rotationYaw = (float)(Math.atan2(dy, dx) * 180.0D / (double)((float)Math.PI)) - 90.0F;
			this.hasAttacked = true;
		}
	}

	public String getAttackMessage() {
		return "%s got sniped by a Skeleton";
	}

	public void writeEntityToNBT(NBTTagCompound var1) {
		super.writeEntityToNBT(var1);
	}

	public void readEntityFromNBT(NBTTagCompound NBT) {
		super.readEntityFromNBT(NBT);
	}

	protected int getDropItemId(Random random) {
		return Item.bone.shiftedIndex;
	}
}
