package net.minecraft.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class cc extends Item {
   public cc() {
      this.cYD = 1;
      this.d(net.minecraft.creativetab.a.csY);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, EntityLivingBase var3) {
      if (var3 instanceof net.minecraft.entity.passive.k var4) {
         if (!var4.abC() && !var4.Vl()) {
            var4.bA(true);
            var4.bes.a(var4, "mob.horse.leather", 0.5F, 1.0F);
            var1.dap--;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean a(ItemStack var1, EntityLivingBase var2, EntityLivingBase var3) {
      this.a(var1, null, var2);
      return true;
   }
}
