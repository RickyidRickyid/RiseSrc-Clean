package net.minecraft.enchantment;

import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ad;

public class v extends a {
   public v(int var1, ResourceLocation var2, int var3) {
      super(var1, var2, var3, z.cuy);
      this.ee("thorns");
   }

   @Override
   public int ei(int var1) {
      return 10 + 20 * (var1 - 1);
   }

   @Override
   public int ej(int var1) {
      return super.ei(var1) + 50;
   }

   @Override
   public int TQ() {
      return 3;
   }

   @Override
   public boolean T(ItemStack var1) {
      return var1.bP() instanceof net.minecraft.item.y || super.T(var1);
   }

   @Override
   public void b(EntityLivingBase var1, Entity var2, int var3) {
      Random var4 = var1.Wn();
      ItemStack var5 = l.a(a.ctC, var1);
      if (b(var3, var4)) {
         if (var2 != null) {
            var2.a(ad.ax(var1), (float)c(var3, var4));
            var2.a("damage.thorns", 0.5F, 1.0F);
         }

         if (var5 != null) {
            var5.b(3, var1);
         }
      } else if (var5 != null) {
         var5.b(1, var1);
      }
   }

   public static boolean b(int var0, Random var1) {
      return var0 > 0 && var1.nextFloat() < 0.15F * (float)var0;
   }

   public static int c(int var0, Random var1) {
      return var0 > 10 ? var0 - 10 : 1 + var1.nextInt(4);
   }
}
