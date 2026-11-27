package net.minecraft.entity.ai;

import net.minecraft.world.World;

class bj extends net.minecraft.tileentity.b {
   bj(bi var1) {
      this.cDL = var1;
   }

   @Override
   public void eQ(int var1) {
      this.cDL.bes.a(this.cDL, (byte)var1);
   }

   @Override
   public World XV() {
      return this.cDL.bes;
   }

   @Override
   public net.minecraft.util.b XW() {
      return new net.minecraft.util.b(this.cDL);
   }
}
