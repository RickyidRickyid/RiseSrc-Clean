package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.b;
import net.minecraft.world.World;

public class BlockBarrier extends Block {
   protected BlockBarrier() {
      super(Material.biu);
      this.xU();
      this.K(6000001.0F);
      this.yq();
      this.aVL = true;
   }

   @Override
   public int xT() {
      return -1;
   }

   @Override
   public boolean xX() {
      return false;
   }

   @Override
   public float ys() {
      return 1.0F;
   }

   @Override
   public void a(World var1, b var2, IBlockState var3, float var4, int var5) {
   }
}
