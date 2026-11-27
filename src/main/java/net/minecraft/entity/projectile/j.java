package net.minecraft.entity.projectile;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ad;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class j extends c {
   public j(World var1) {
      super(var1);
      this.p(0.3125F, 0.3125F);
   }

   public j(World var1, EntityLivingBase var2, double var3, double var5, double var7) {
      super(var1, var2, var3, var5, var7);
      this.p(0.3125F, 0.3125F);
   }

   @Override
   protected float ady() {
      return this.isInvulnerable() ? 0.73F : super.ady();
   }

   public j(World var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.p(0.3125F, 0.3125F);
   }

   @Override
   public boolean isBurning() {
      return false;
   }

   @Override
   public float a(net.minecraft.world.h var1, World var2, net.minecraft.util.b var3, IBlockState var4) {
      float var5 = super.a(var1, var2, var3, var4);
      Block var6 = var4.dg();
      if (this.isInvulnerable() && net.minecraft.entity.boss.d.D(var6)) {
         var5 = Math.min(0.8F, var5);
      }

      return var5;
   }

   @Override
   protected void f(ce var1) {
      if (!this.bes.dGM) {
         if (var1.dCM != null) {
            if (this.cNt != null) {
               if (var1.dCM.a(ad.ac(this.cNt), 8.0F)) {
                  if (!var1.dCM.UE()) {
                     this.cNt.P(5.0F);
                  } else {
                     this.c(this.cNt, var1.dCM);
                  }
               }
            } else {
               var1.dCM.a(ad.dyC, 5.0F);
            }

            if (var1.dCM instanceof EntityLivingBase) {
               byte var2 = 0;
               if (this.bes.agY() == net.minecraft.world.f.dFj) {
                  var2 = 10;
               } else if (this.bes.agY() == net.minecraft.world.f.dFk) {
                  var2 = 40;
               }

               if (var2 > 0) {
                  ((EntityLivingBase)var1.dCM).b(new net.minecraft.potion.d(net.minecraft.potion.a.dkf.dkr, 20 * var2, 1));
               }
            }
         }

         this.bes.a(this, this.gW, this.gX, this.gY, 1.0F, false, this.bes.SU().gy("mobGriefing"));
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

   @Override
   protected void Jm() {
      this.cvY.a(10, (byte)0);
   }

   public boolean isInvulnerable() {
      return this.cvY.el(10) == 1;
   }

   public void setInvulnerable(boolean var1) {
      this.cvY.b(10, (byte)(var1 ? 1 : 0));
   }
}
