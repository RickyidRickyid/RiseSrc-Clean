package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class ab {
   static final List<net.minecraft.util.dg> dUd = Lists.newArrayList(
      new net.minecraft.util.dg[]{
         new net.minecraft.util.dg(Items.cSD, 0, 1, 5, 10),
         new net.minecraft.util.dg(Items.cSE, 0, 1, 3, 5),
         new net.minecraft.util.dg(Items.cTW, 0, 4, 9, 5),
         new net.minecraft.util.dg(Items.cUq, net.minecraft.item.b.cYd.aea(), 4, 9, 5),
         new net.minecraft.util.dg(Items.cSC, 0, 1, 2, 3),
         new net.minecraft.util.dg(Items.cSB, 0, 3, 8, 10),
         new net.minecraft.util.dg(Items.cTj, 0, 1, 3, 15),
         new net.minecraft.util.dg(Items.cSv, 0, 1, 1, 1),
         new net.minecraft.util.dg(Item.I(Blocks.cPN), 0, 4, 8, 1),
         new net.minecraft.util.dg(Items.cUB, 0, 2, 4, 10),
         new net.minecraft.util.dg(Items.cUA, 0, 2, 4, 10),
         new net.minecraft.util.dg(Items.cTU, 0, 1, 1, 3),
         new net.minecraft.util.dg(Items.cVE, 0, 1, 1, 1)
      }
   );

   public static void azG() {
      t.d(ad.class, "MSCorridor");
      t.d(ae.class, "MSCrossing");
      t.d(af.class, "MSRoom");
      t.d(ag.class, "MSStairs");
   }

   static y a(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      int var7 = var1.nextInt(100);
      if (var7 >= 80) {
         w var8 = ae.b(var0, var1, var2, var3, var4, var5);
         if (var8 != null) {
            return new ae(var6, var1, var8, var5);
         }
      } else if (var7 >= 70) {
         w var9 = ag.c(var0, var1, var2, var3, var4, var5);
         if (var9 != null) {
            return new ag(var6, var1, var9, var5);
         }
      } else {
         w var10 = ad.a(var0, var1, var2, var3, var4, var5);
         if (var10 != null) {
            return new ad(var6, var1, var10, var5);
         }
      }

      return null;
   }

   static y a(y var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      if (var7 > 8) {
         return null;
      } else if (Math.abs(var3 - var0.azD().dTR) <= 80 && Math.abs(var5 - var0.azD().dTT) <= 80) {
         y var8 = a(var1, var2, var3, var4, var5, var6, var7 + 1);
         if (var8 != null) {
            var1.add(var8);
            var8.a(var0, var1, var2);
         }

         return var8;
      } else {
         return null;
      }
   }
}
