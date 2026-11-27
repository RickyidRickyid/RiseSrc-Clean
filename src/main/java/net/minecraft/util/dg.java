package net.minecraft.util;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class dg extends df {
   private final ItemStack dEi;
   private final int dEj;
   private final int dEk;

   public dg(Item var1, int var2, int var3, int var4, int var5) {
      super(var5);
      this.dEi = new ItemStack(var1, 1, var2);
      this.dEj = var3;
      this.dEk = var4;
   }

   public dg(ItemStack var1, int var2, int var3, int var4) {
      super(var4);
      this.dEi = var1;
      this.dEj = var2;
      this.dEk = var3;
   }

   public static void a(Random var0, List<dg> var1, net.minecraft.inventory.ab var2, int var3) {
      for (int var4 = 0; var4 < var3; var4++) {
         dg var5 = de.a(var0, var1);
         int var6 = var5.dEj + var0.nextInt(var5.dEk - var5.dEj + 1);
         if (var5.dEi.aeN() >= var6) {
            ItemStack var9 = var5.dEi.aeS();
            var9.dap = var6;
            var2.g(var0.nextInt(var2.Zu()), var9);
         } else {
            for (int var7 = 0; var7 < var6; var7++) {
               ItemStack var8 = var5.dEi.aeS();
               var8.dap = 1;
               var2.g(var0.nextInt(var2.Zu()), var8);
            }
         }
      }
   }

   public static void a(Random var0, List<dg> var1, net.minecraft.tileentity.s var2, int var3) {
      for (int var4 = 0; var4 < var3; var4++) {
         dg var5 = de.a(var0, var1);
         int var6 = var5.dEj + var0.nextInt(var5.dEk - var5.dEj + 1);
         if (var5.dEi.aeN() >= var6) {
            ItemStack var9 = var5.dEi.aeS();
            var9.dap = var6;
            var2.g(var0.nextInt(var2.Zu()), var9);
         } else {
            for (int var7 = 0; var7 < var6; var7++) {
               ItemStack var8 = var5.dEi.aeS();
               var8.dap = 1;
               var2.g(var0.nextInt(var2.Zu()), var8);
            }
         }
      }
   }

   public static List<dg> a(List<dg> var0, dg... var1) {
      ArrayList var2 = Lists.newArrayList(var0);
      Collections.addAll(var2, var1);
      return var2;
   }
}
