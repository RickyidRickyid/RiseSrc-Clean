package net.minecraft.entity.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class f extends net.minecraft.entity.projectile.i {
   public f(World var1) {
      super(var1);
   }

   public f(World var1, EntityLivingBase var2) {
      super(var1, var2);
   }

   public f(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   protected float YP() {
      return 0.07F;
   }

   @Override
   protected float YQ() {
      return 0.7F;
   }

   @Override
   protected float YR() {
      return -20.0F;
   }

   @Override
   protected void f(ce var1) {
      if (!this.bes.dGM) {
         this.bes.e(2002, new net.minecraft.util.b(this), 0);
         int var2 = 3 + this.bes.dGA.nextInt(5) + this.bes.dGA.nextInt(5);

         while (var2 > 0) {
            int var3 = w.fl(var2);
            var2 -= var3;
            this.bes.H(new w(this.bes, this.gW, this.gX, this.gY, var3));
         }

         this.Uf();
      }
   }
}
