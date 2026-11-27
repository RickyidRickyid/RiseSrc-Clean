package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class h extends i {
   public h(World var1) {
      super(var1);
   }

   public h(World var1, EntityLivingBase var2) {
      super(var1, var2);
   }

   public h(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   protected void f(ce var1) {
      if (var1.dCM != null) {
         byte var2 = 0;
         if (var1.dCM instanceof net.minecraft.entity.monster.a) {
            var2 = 3;
         }

         var1.dCM.a(ad.c(this, this.adD()), (float)var2);
      }

      for (int var3 = 0; var3 < 8; var3++) {
         this.bes.a(as.dAR, this.gW, this.gX, this.gY, 0.0, 0.0, 0.0);
      }

      if (!this.bes.dGM) {
         this.Uf();
      }
   }
}
