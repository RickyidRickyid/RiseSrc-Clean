package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class b extends i {
   public b(World var1) {
      super(var1);
   }

   public b(World var1, EntityLivingBase var2) {
      super(var1, var2);
   }

   public b(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   protected void f(ce var1) {
      if (var1.dCM != null) {
         var1.dCM.a(ad.c(this, this.adD()), 0.0F);
      }

      if (!this.bes.dGM && this.tc.nextInt(8) == 0) {
         byte var2 = 1;
         if (this.tc.nextInt(32) == 0) {
            var2 = 4;
         }

         for (int var3 = 0; var3 < var2; var3++) {
            net.minecraft.entity.passive.d var4 = new net.minecraft.entity.passive.d(this.bes);
            var4.eC(-24000);
            var4.b(this.gW, this.gX, this.gY, this.pn, 0.0F);
            this.bes.H(var4);
         }
      }

      double var5 = 0.08;

      for (int var6 = 0; var6 < 8; var6++) {
         this.bes
            .a(
               as.dAW,
               this.gW,
               this.gX,
               this.gY,
               ((double)this.tc.nextFloat() - 0.5) * 0.08,
               ((double)this.tc.nextFloat() - 0.5) * 0.08,
               ((double)this.tc.nextFloat() - 0.5) * 0.08,
               Item.p(Items.cUj)
            );
      }

      if (!this.bes.dGM) {
         this.Uf();
      }
   }
}
