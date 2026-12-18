package net.minecraft.src;

public class EntityFastZombie extends EntityZombie {
    public EntityFastZombie(World world) {
        super(world);
        this.moveSpeed = 1.0F;
        this.attackStrength = 3;
    }

    public String getAttackMessage() {
        return "%s got their brains eaten by a Fast Zombie";
    }
}
