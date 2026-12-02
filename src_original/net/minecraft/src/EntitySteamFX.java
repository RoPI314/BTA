package net.minecraft.src;

public class EntitySteamFX extends EntitySmokeFX {
	float smokeParticleScale;

	public EntitySteamFX(World var1, double var2, double var4, double var6) {
		this(var1, var2, var4, var6, 1.0F);
	}

	public EntitySteamFX(World var1, double var2, double var4, double var6, float var8) {
		super(var1, var2, var4, var6, var8);
		this.particleRed = this.particleGreen = this.particleBlue = 0.9F - (float)(Math.random() * (double)0.15F);
	}
}
