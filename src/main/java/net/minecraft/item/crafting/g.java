package net.minecraft.item.crafting;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.inventory.af;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class g implements d {
   @Override
   public boolean c(af var1, World var2) {
      ArrayList var3 = Lists.newArrayList();

      for (int var4 = 0; var4 < var1.Zu(); var4++) {
         ItemStack var5 = var1.fi(var4);
         if (var5 != null) {
            var3.add(var5);
            if (var3.size() > 1) {
               ItemStack var6 = (ItemStack)var3.get(0);
               if (var5.bP() != var6.bP() || var6.dap != 1 || var5.dap != 1 || !var6.bP().aeg()) {
                  return false;
               }
            }
         }
      }

      return var3.size() == 2;
   }

   @Override
   public ItemStack a(af var1) {
      ArrayList var2 = Lists.newArrayList();

      for (int var3 = 0; var3 < var1.Zu(); var3++) {
         ItemStack var4 = var1.fi(var3);
         if (var4 != null) {
            var2.add(var4);
            if (var2.size() > 1) {
               ItemStack var5 = (ItemStack)var2.get(0);
               if (var4.bP() != var5.bP() || var5.dap != 1 || var4.dap != 1 || !var5.bP().aeg()) {
                  return null;
               }
            }
         }
      }

      if (var2.size() == 2) {
         ItemStack var10 = (ItemStack)var2.get(0);
         ItemStack var11 = (ItemStack)var2.get(1);
         if (var10.bP() == var11.bP() && var10.dap == 1 && var11.dap == 1 && var10.bP().aeg()) {
            Item var12 = var10.bP();
            int var6 = var12.aef() - var10.aeR();
            int var7 = var12.aef() - var11.aeR();
            int var8 = var6 + var7 + var12.aef() * 5 / 100;
            int var9 = var12.aef() - var8;
            if (var9 < 0) {
               var9 = 0;
            }

            return new ItemStack(var10.bP(), 1, var9);
         }
      }

      return null;
   }

   @Override
   public int afo() {
      return 4;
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
         if (var4 != null && var4.bP().aem()) {
            var2[var3] = new ItemStack(var4.bP().ael());
         }
      }

      return var2;
   }
}
