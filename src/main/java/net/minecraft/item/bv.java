package net.minecraft.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class bv extends Item {
   public bv() {
      this.d(net.minecraft.creativetab.a.ctc);
   }

   @Override
   public boolean a(ItemStack var1, EntityPlayer var2, EntityLivingBase var3) {
      if (!var1.aeZ()) {
         return false;
      } else if (var3 instanceof net.minecraft.entity.p var4) {
         var4.ef(var1.getDisplayName());
         var4.VY();
         var1.dap--;
         return true;
      } else {
         return super.a(var1, var2, var3);
      }
   }
}
