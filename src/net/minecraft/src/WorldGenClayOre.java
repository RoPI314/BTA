package net.minecraft.src;

public class WorldGenClayOre extends WorldGenClay {
    public WorldGenClayOre(int numBlocks) {
        super(numBlocks);
        this.clayBlockId = Block.clayOre.blockID;
    }
}
