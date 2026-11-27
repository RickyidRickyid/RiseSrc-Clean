package net.minecraft.entity.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ad;
import net.minecraft.util.as;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class e extends net.minecraft.entity.projectile.i {
   private EntityLivingBase cFA;

   public e(World var1) {
      super(var1);
   }

   public e(World var1, EntityLivingBase var2) {
      super(var1, var2);
      this.cFA = var2;
   }

   public e(World var1, double var2, double var4, double var6) {
      super(var1, var2, var4, var6);
   }

   @Override
   protected void f(ce var1) {
      EntityLivingBase var2 = this.adD();
      if (var1.dCM != null) {
         if (var1.dCM == this.cFA) {
            return;
         }

         var1.dCM.a(ad.c(this, var2), 0.0F);
      }

      for (int var3 = 0; var3 < 32; var3++) {
         this.bes.a(as.dAK, this.gW, this.gX + this.tc.nextDouble() * 2.0, this.gY, this.tc.nextGaussian(), 0.0, this.tc.nextGaussian());
      }

      if (!this.bes.dGM) {
         if (var2 instanceof net.minecraft.entity.player.e var5) {
            if (var5.cMn.dt().afQ() && var5.bes == this.bes && !var5.WS()) {
               if (this.tc.nextFloat() < 0.05F && this.bes.SU().gy("doMobSpawning")) {
                  net.minecraft.entity.monster.j var4 = new net.minecraft.entity.monster.j(this.bes);
                  var4.bc(true);
                  var4.b(var2.gW, var2.gX, var2.gY, var2.pn, var2.po);
                  this.bes.H(var4);
               }

               if (var2.isRiding()) {
                  var2.E(null);
               }

               var2.S(this.gW, this.gX, this.gY);
               var2.cvA = 0.0F;
               var2.a(ad.dyz, 5.0F);
            }
         } else if (var2 != null) {
            var2.S(this.gW, this.gX, this.gY);
            var2.cvA = 0.0F;
         }

         this.Uf();
      }
   }

   @Override
   public void DY() {
      EntityLivingBase var1 = this.adD();
      if (var1 != null && var1 instanceof EntityPlayer && !var1.UE()) {
         this.Uf();
      } else {
         super.DY();
      }
   }
}
