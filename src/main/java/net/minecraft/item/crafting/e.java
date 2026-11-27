package net.minecraft.item.crafting;

import net.minecraft.init.Items;
import net.minecraft.inventory.af;
import net.minecraft.item.ItemStack;
import net.minecraft.item.as;
import net.minecraft.world.World;

public class e implements d {
   @Override
   public boolean c(af var1, World var2) {
      int var3 = 0;
      ItemStack var4 = null;

      for (int var5 = 0; var5 < var1.Zu(); var5++) {
         ItemStack var6 = var1.fi(var5);
         if (var6 != null) {
            if (var6.bP() == Items.cVh) {
               if (var4 != null) {
                  return false;
               }

               var4 = var6;
            } else {
               if (var6.bP() != Items.cVg) {
                  return false;
               }

               var3++;
            }
         }
      }

      return var4 != null && var3 > 0;
   }

   @Override
   public ItemStack a(af var1) {
      int var2 = 0;
      ItemStack var3 = null;

      for (int var4 = 0; var4 < var1.Zu(); var4++) {
         ItemStack var5 = var1.fi(var4);
         if (var5 != null) {
            if (var5.bP() == Items.cVh) {
               if (var3 != null) {
                  return null;
               }

               var3 = var5;
            } else {
               if (var5.bP() != Items.cVg) {
                  return null;
               }

               var2++;
            }
         }
      }

      if (var3 != null && var2 >= 1 && as.aC(var3) < 2) {
         ItemStack var6 = new ItemStack(Items.cVh, var2);
         var6.u((net.minecraft.nbt.n)var3.aeW().afs());
         var6.aeW().B("generation", as.aC(var3) + 1);
         if (var3.aeZ()) {
            var6.eB(var3.getDisplayName());
         }

         return var6;
      } else {
         return null;
      }
   }

   @Override
   public int afo() {
      return 9;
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
         if (var4 != null && var4.bP() instanceof as) {
            var2[var3] = var4;
            break;
         }
      }

      return var2;
   }
}
