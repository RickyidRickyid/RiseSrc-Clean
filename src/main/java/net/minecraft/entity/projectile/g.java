package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.p;
import net.minecraft.init.Blocks;
import net.minecraft.util.ad;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class g extends c {
   public g(World var1) {
      super(var1);
      this.p(0.3125F, 0.3125F);
   }

   public g(World var1, EntityLivingBase var2, double var3, double var5, double var7) {
      super(var1, var2, var3, var5, var7);
      this.p(0.3125F, 0.3125F);
   }

   public g(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.p(0.3125F, 0.3125F);
   }

   @Override
   protected void f(ce var1) {
      if (!this.bes.dGM) {
         if (var1.dCM != null) {
            boolean var2 = var1.dCM.a(ad.a(this, this.cNt), 5.0F);
            if (var2) {
               this.c(this.cNt, var1.dCM);
               if (!var1.dCM.Ur()) {
                  var1.dCM.ev(5);
               }
            }
         } else {
            boolean var4 = true;
            if (this.cNt != null && this.cNt instanceof p) {
               var4 = this.bes.SU().gy("mobGriefing");
            }

            if (var4) {
               net.minecraft.util.b var3 = var1.dh().x(var1.dCL);
               if (this.bes.aG(var3)) {
                  this.bes.d(var3, Blocks.cPt.yz());
               }
            }
         }

         this.Uf();
      }
   }

   @Override
   public boolean UA() {
      return false;
   }

   @Override
   public boolean a(ad var1, float var2) {
      return false;
   }
}
