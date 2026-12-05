package net.minecraft.src;

public class ItemBlockPlacer extends Item {
    private int blockID;

    public ItemBlockPlacer(int var1, Block var2) {
        super(var1);
        this.blockID = var2.blockID;
    }

    protected boolean attemptPlace(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side) {
        if(world.getBlockId(x, y, z) == Block.snow.blockID) {
            side = 0;
        } else {
            y += side == 0 ? -1 : (side == 1 ? 1 : 0);
            z += side == 2 ? -1 : (side == 3 ? 1 : 0);
            x += side == 4 ? -1 : (side == 5 ? 1 : 0);
        }

        if(itemStack.stackSize == 0) {
            return false;
        } else {
            if(world.canBlockBePlacedAt(this.blockID, x, y, z, false)) {
                Block var8 = Block.blocksList[this.blockID];
                if(world.setBlockWithNotify(x, y, z, this.blockID)) {
                    Block.blocksList[this.blockID].onBlockPlaced(world, x, y, z, side);
                    world.playSoundEffect((double)((float)x + 0.5F), (double)((float)y + 0.5F), (double)((float)z + 0.5F), var8.stepSound.getStepSound(), (var8.stepSound.getVolume() + 1.0F) / 2.0F, var8.stepSound.getPitch() * 0.8F);
                    --itemStack.stackSize;
                }
            }

            return true;
        }
    }

    public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side) {
        return this.attemptPlace(itemStack, player, world, x, y, z, side);
    }
}