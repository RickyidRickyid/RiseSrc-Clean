package net.minecraft.inventory;

import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ah {
   private static final Random cXp = new Random();

   public static void a(World var0, net.minecraft.util.b var1, ab var2) {
      a(var0, (double)var1.xf(), (double)var1.xg(), (double)var1.xj(), var2);
   }

   public static void a(World var0, Entity var1, ab var2) {
      a(var0, var1.gW, var1.gX, var1.gY, var2);
   }

   private static void a(World var0, double var1, double var3, double var5, ab var7) {
      for (int var8 = 0; var8 < var7.Zu(); var8++) {
         ItemStack var9 = var7.fi(var8);
         if (var9 != null) {
            a(var0, var1, var3, var5, var9);
         }
      }
   }

   private static void a(World var0, double var1, double var3, double var5, ItemStack var7) {
      float var8 = cXp.nextFloat() * 0.8F + 0.1F;
      float var9 = cXp.nextFloat() * 0.8F + 0.1F;
      float var10 = cXp.nextFloat() * 0.8F + 0.1F;

      while (var7.dap > 0) {
         int var11 = cXp.nextInt(21) + 10;
         if (var11 > var7.dap) {
            var11 = var7.dap;
         }

         var7.dap -= var11;
         net.minecraft.entity.item.i var12 = new net.minecraft.entity.item.i(
            var0, var1 + (double)var8, var3 + (double)var9, var5 + (double)var10, new ItemStack(var7.bP(), var11, var7.yP())
         );
         if (var7.aeV()) {
            var12.YW().u((net.minecraft.nbt.n)var7.aeW().afs());
         }

         float var13 = 0.05F;
         var12.uf = cXp.nextGaussian() * 0.05F;
         var12.ug = cXp.nextGaussian() * 0.05F + 0.2F;
         var12.uh = cXp.nextGaussian() * 0.05F;
         var0.H(var12);
      }
   }
}
