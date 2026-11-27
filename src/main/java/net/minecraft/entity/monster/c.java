package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class c extends ap {
   public c(World var1) {
      super(var1);
      this.p(0.7F, 0.5F);
   }

   @Override
   protected void VC() {
      super.VC();
      this.a(net.minecraft.entity.aj.czF).as(12.0);
   }

   @Override
   public boolean ah(Entity var1) {
      if (super.ah(var1)) {
         if (var1 instanceof EntityLivingBase) {
            byte var2 = 0;
            if (this.bes.agY() == net.minecraft.world.f.dFj) {
               var2 = 7;
            } else if (this.bes.agY() == net.minecraft.world.f.dFk) {
               var2 = 15;
            }

            if (var2 > 0) {
               ((EntityLivingBase)var1).b(new net.minecraft.potion.d(net.minecraft.potion.a.dke.dkr, var2 * 20, 0));
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public net.minecraft.entity.ab a(net.minecraft.world.e var1, net.minecraft.entity.ab var2) {
      return var2;
   }

   @Override
   public float getEyeHeight() {
      return 0.45F;
   }
}
