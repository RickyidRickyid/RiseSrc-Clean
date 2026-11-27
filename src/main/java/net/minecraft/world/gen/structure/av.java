package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

abstract class av extends y {
   protected static final List<net.minecraft.util.dg> dUs = Lists.newArrayList(
      new net.minecraft.util.dg[]{
         new net.minecraft.util.dg(Items.cSC, 0, 1, 3, 5),
         new net.minecraft.util.dg(Items.cSD, 0, 1, 5, 5),
         new net.minecraft.util.dg(Items.cSE, 0, 1, 3, 15),
         new net.minecraft.util.dg(Items.cSV, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cTB, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cSx, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cUS, 0, 3, 7, 5),
         new net.minecraft.util.dg(Items.cTU, 0, 1, 1, 10),
         new net.minecraft.util.dg(Items.cVF, 0, 1, 1, 8),
         new net.minecraft.util.dg(Items.cVE, 0, 1, 1, 5),
         new net.minecraft.util.dg(Items.cVG, 0, 1, 1, 3),
         new net.minecraft.util.dg(Item.I(Blocks.cPr), 0, 2, 4, 2)
      }
   );

   public av() {
   }

   protected av(int var1) {
      super(var1);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
   }

   private int K(List<aw> var1) {
      boolean var2 = false;
      int var3 = 0;

      for (aw var5 : var1) {
         if (var5.dUw > 0 && var5.dUv < var5.dUw) {
            var2 = true;
         }

         var3 += var5.dUu;
      }

      return var2 ? var3 : -1;
   }

   private av a(ay var1, List<aw> var2, List<y> var3, Random var4, int var5, int var6, int var7, net.minecraft.util.ao var8, int var9) {
      int var10 = this.K(var2);
      boolean var11 = var10 > 0 && var9 <= 30;
      int var12 = 0;

      while (var12 < 5 && var11) {
         var12++;
         int var13 = var4.nextInt(var10);

         for (aw var15 : var2) {
            var13 -= var15.dUu;
            if (var13 < 0) {
               if (!var15.iI(var9) || var15 == var1.dUy && !var15.dUx) {
                  break;
               }

               av var16 = ai.a(var15, var3, var4, var5, var6, var7, var8, var9);
               if (var16 != null) {
                  var15.dUv++;
                  var1.dUy = var15;
                  if (!var15.azI()) {
                     var2.remove(var15);
                  }

                  return var16;
               }
            }
         }
      }

      return as.j(var3, var4, var5, var6, var7, var8, var9);
   }

   private y a(ay var1, List<y> var2, Random var3, int var4, int var5, int var6, net.minecraft.util.ao var7, int var8, boolean var9) {
      if (Math.abs(var4 - var1.azD().dTR) <= 112 && Math.abs(var6 - var1.azD().dTT) <= 112) {
         List var10 = var1.dUz;
         if (var9) {
            var10 = var1.dUA;
         }

         av var11 = this.a(var1, var10, var2, var3, var4, var5, var6, var7, var8 + 1);
         if (var11 != null) {
            var2.add(var11);
            var1.dUB.add(var11);
         }

         return var11;
      } else {
         return as.j(var2, var3, var4, var5, var6, var7, var8);
      }
   }

   protected y a(ay var1, List<y> var2, Random var3, int var4, int var5, boolean var6) {
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               return this.a(var1, var2, var3, this.dTY.dTR + var4, this.dTY.dTS + var5, this.dTY.dTT - 1, this.dTZ, this.azE(), var6);
            case dzJ:
               return this.a(var1, var2, var3, this.dTY.dTR + var4, this.dTY.dTS + var5, this.dTY.dTW + 1, this.dTZ, this.azE(), var6);
            case dzK:
               return this.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var5, this.dTY.dTT + var4, this.dTZ, this.azE(), var6);
            case dzL:
               return this.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var5, this.dTY.dTT + var4, this.dTZ, this.azE(), var6);
         }
      }

      return null;
   }

   protected y b(ay var1, List<y> var2, Random var3, int var4, int var5, boolean var6) {
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               return this.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzK, this.azE(), var6);
            case dzJ:
               return this.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzK, this.azE(), var6);
            case dzK:
               return this.a(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE(), var6);
            case dzL:
               return this.a(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE(), var6);
         }
      }

      return null;
   }

   protected y c(ay var1, List<y> var2, Random var3, int var4, int var5, boolean var6) {
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               return this.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzL, this.azE(), var6);
            case dzJ:
               return this.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS + var4, this.dTY.dTT + var5, net.minecraft.util.ao.dzL, this.azE(), var6);
            case dzK:
               return this.a(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE(), var6);
            case dzL:
               return this.a(var1, var2, var3, this.dTY.dTR + var5, this.dTY.dTS + var4, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE(), var6);
         }
      }

      return null;
   }

   protected static boolean d(w var0) {
      return var0 != null && var0.dTS > 10;
   }
}
