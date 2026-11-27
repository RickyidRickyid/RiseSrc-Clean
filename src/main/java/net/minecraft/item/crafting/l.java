package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.inventory.af;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

class l implements d {
   l() {
   }

   @Override
   public boolean c(af var1, World var2) {
      ItemStack var3 = null;
      ItemStack var4 = null;

      for (int var5 = 0; var5 < var1.Zu(); var5++) {
         ItemStack var6 = var1.fi(var5);
         if (var6 != null) {
            if (var6.bP() != Items.cVY) {
               return false;
            }

            if (var3 != null && var4 != null) {
               return false;
            }

            int var7 = net.minecraft.tileentity.h.aR(var6);
            boolean var8 = net.minecraft.tileentity.h.aS(var6) > 0;
            if (var3 != null) {
               if (var8) {
                  return false;
               }

               if (var7 != net.minecraft.tileentity.h.aR(var3)) {
                  return false;
               }

               var4 = var6;
            } else if (var4 != null) {
               if (!var8) {
                  return false;
               }

               if (var7 != net.minecraft.tileentity.h.aR(var4)) {
                  return false;
               }

               var3 = var6;
            } else if (var8) {
               var3 = var6;
            } else {
               var4 = var6;
            }
         }
      }

      return var3 != null && var4 != null;
   }

   @Override
   public ItemStack a(af var1) {
      for (int var2 = 0; var2 < var1.Zu(); var2++) {
         ItemStack var3 = var1.fi(var2);
         if (var3 != null && net.minecraft.tileentity.h.aS(var3) > 0) {
            ItemStack var4 = var3.aeS();
            var4.dap = 1;
            return var4;
         }
      }

      return null;
   }

   @Override
   public int afo() {
      return 2;
   }

   @Override
   public ItemStack afp() {
      return null;
   }

   @Override
   public ItemStack[] b(af var1) {
      ItemStack[] var2 = new ItemStack[var1.Zu()];

      for (int var3 = 0; var3 < var2.length; var3++) {
         ItemStack var4 = var1.fi(var3);
         if (var4 != null) {
            if (var4.bP().aem()) {
               var2[var3] = new ItemStack(var4.bP().ael());
            } else if (var4.aeV() && net.minecraft.tileentity.h.aS(var4) > 0) {
               var2[var3] = var4.aeS();
               var2[var3].dap = 1;
            }
         }
      }

      return var2;
   }
}
