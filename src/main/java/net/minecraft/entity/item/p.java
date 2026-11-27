package net.minecraft.entity.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class p extends k {
   public p(World var1) {
      super(var1);
   }

   public p(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   public boolean o(EntityPlayer var1) {
      if (this.cuY != null && this.cuY instanceof EntityPlayer && this.cuY != var1) {
         return true;
      } else if (this.cuY != null && this.cuY != var1) {
         return false;
      } else {
         if (!this.bes.dGM) {
            var1.E(this);
         }

         return true;
      }
   }

   @Override
   public void b(int var1, int var2, int var3, boolean var4) {
      if (var4) {
         if (this.cuY != null) {
            this.cuY.E(null);
         }

         if (this.Zm() == 0) {
            this.ff(-this.Zn());
            this.fe(10);
            this.be(50.0F);
            this.Uy();
         }
      }
   }

   @Override
   public m WY() {
      return m.cFY;
   }
}
