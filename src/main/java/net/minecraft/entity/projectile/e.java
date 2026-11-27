package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.n;
import net.minecraft.util.ad;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class e extends c {
   public int cNR = 1;

   public e(World var1) {
      super(var1);
   }

   public e(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
   }

   public e(World var1, EntityLivingBase var2, double var3, double var5, double var7) {
      super(var1, var2, var3, var5, var7);
   }

   @Override
   protected void f(ce var1) {
      if (!this.bes.dGM) {
         if (var1.dCM != null) {
            var1.dCM.a(ad.a(this, this.cNt), 6.0F);
            this.c(this.cNt, var1.dCM);
         }

         boolean var2 = this.bes.SU().gy("mobGriefing");
         this.bes.a(null, this.gW, this.gX, this.gY, (float)this.cNR, var2, var2);
         this.Uf();
      }
   }

   @Override
   public void d(n var1) {
      super.d(var1);
      var1.B("ExplosionPower", this.cNR);
   }

   @Override
   public void e(n var1) {
      super.e(var1);
      if (var1.C("ExplosionPower", 99)) {
         this.cNR = var1.eJ("ExplosionPower");
      }
   }
}
