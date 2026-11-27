package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.n;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ce;
import net.minecraft.world.World;

public class f extends i {
   private ItemStack cNS;

   public f(World var1) {
      super(var1);
   }

   public f(World var1, EntityLivingBase var2, int var3) {
      this(var1, var2, new ItemStack(Items.cUT, 1, var3));
   }

   public f(World var1, EntityLivingBase var2, ItemStack var3) {
      super(var1, var2);
      this.cNS = var3;
   }

   public f(World var1, double var2, double var4, double var6, int var8) {
      this(var1, var2, var4, var6, new ItemStack(Items.cUT, 1, var8));
   }

   public f(World var1, double var2, double var4, double var6, ItemStack var8) {
      super(var1, var2, var4, var6);
      this.cNS = var8;
   }

   @Override
   protected float YP() {
      return 0.05F;
   }

   @Override
   protected float YQ() {
      return 0.5F;
   }

   @Override
   protected float YR() {
      return -20.0F;
   }

   public void fL(int var1) {
      if (this.cNS == null) {
         this.cNS = new ItemStack(Items.cUT, 1, 0);
      }

      this.cNS.gf(var1);
   }

   public int adC() {
      if (this.cNS == null) {
         this.cNS = new ItemStack(Items.cUT, 1, 0);
      }

      return this.cNS.yP();
   }

   @Override
   protected void f(ce var1) {
      if (!this.bes.dGM) {
         List var2 = Items.cUT.aH(this.cNS);
         if (var2 != null && !var2.isEmpty()) {
            AxisAlignedBB var3 = this.Ve().af(4.0, 2.0, 4.0);
            List var4 = this.bes.a(EntityLivingBase.class, var3);
            if (!var4.isEmpty()) {
               for (EntityLivingBase var6 : var4) {
                  double var7 = this.U(var6);
                  if (var7 < 16.0) {
                     double var9 = 1.0 - Math.sqrt(var7) / 4.0;
                     if (var6 == var1.dCM) {
                        var9 = 1.0;
                     }

                     for (net.minecraft.potion.d var12 : var2) {
                        int var13 = var12.ajQ();
                        if (net.minecraft.potion.a.djJ[var13].ajI()) {
                           net.minecraft.potion.a.djJ[var13].a(this, this.adD(), var6, var12.ajR(), var9);
                        } else {
                           int var14 = (int)(var9 * (double)var12.getDuration() + 0.5);
                           if (var14 > 20) {
                              var6.b(new net.minecraft.potion.d(var13, var14, var12.ajR()));
                           }
                        }
                     }
                  }
               }
            }
         }

         this.bes.e(2002, new net.minecraft.util.b(this), this.adC());
         this.Uf();
      }
   }

   @Override
   public void e(n var1) {
      super.e(var1);
      if (var1.C("Potion", 10)) {
         this.cNS = ItemStack.s(var1.eQ("Potion"));
      } else {
         this.fL(var1.eJ("potionValue"));
      }

      if (this.cNS == null) {
         this.Uf();
      }
   }

   @Override
   public void d(n var1) {
      super.d(var1);
      if (this.cNS != null) {
         var1.b("Potion", this.cNS.t(new n()));
      }
   }
}
