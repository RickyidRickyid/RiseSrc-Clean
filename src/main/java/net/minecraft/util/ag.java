package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class ag extends af {
   private final Entity dyV;

   public ag(String var1, Entity var2, Entity var3) {
      super(var1, var2);
      this.dyV = var3;
   }

   @Override
   public Entity asR() {
      return this.dyT;
   }

   @Override
   public Entity dl() {
      return this.dyV;
   }

   @Override
   public ba ad(EntityLivingBase var1) {
      ba var2 = this.dyV == null ? this.dyT.yJ() : this.dyV.yJ();
      ItemStack var3 = this.dyV instanceof EntityLivingBase ? ((EntityLivingBase)this.dyV).VW() : null;
      String var4 = "death.attack." + this.dyP;
      String var5 = var4 + ".item";
      return var3 != null && var3.aeZ() && cr.gq(var5) ? new t(var5, var1.yJ(), var2, var3.Ey()) : new t(var4, var1.yJ(), var2);
   }
}
