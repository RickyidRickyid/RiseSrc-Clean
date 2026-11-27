package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class ck extends cv {
   private static final List<net.minecraft.util.dg> dVv = Lists.newArrayList(
      new net.minecraft.util.dg[]{
         new net.minecraft.util.dg(Items.cUf, 0, 1, 3, 20),
         new net.minecraft.util.dg(Items.cUe, 0, 2, 7, 20),
         new net.minecraft.util.dg(Items.cVp, 0, 1, 1, 1),
         new net.minecraft.util.dg(Items.cUk, 0, 1, 1, 1)
      }
   );
   private boolean dVw;

   public ck() {
   }

   public ck(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dVJ = this.o(var2);
      this.dTY = var3;
      this.dVw = var3.azy() > 6;
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Tall", this.dVw);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVw = var1.eR("Tall");
   }

   public static ck q(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5, int var6) {
      w var7 = w.a(var2, var3, var4, -4, -1, 0, 14, 11, 15, var5);
      if (!e(var7) || y.a(var0, var7) != null) {
         var7 = w.a(var2, var3, var4, -4, -1, 0, 14, 6, 15, var5);
         if (!e(var7) || y.a(var0, var7) != null) {
            return null;
         }
      }

      return new ck(var6, var1, var7, var5);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         byte var4 = 11;
         if (!this.dVw) {
            var4 = 6;
         }

         this.a(var1, var3, 0, 0, 0, 13, var4 - 1, 14, true, var2, cc.dVm);
         this.a(var1, var2, var3, this.dVJ, 4, 1, 0);
         this.a(var1, var3, var2, 0.07F, 2, 1, 1, 11, 4, 13, Blocks.cOY.yz(), Blocks.cOY.yz(), false);
         boolean var5 = true;
         byte var6 = 12;

         for (int var7 = 1; var7 <= 13; var7++) {
            if ((var7 - 1) % 4 == 0) {
               this.a(var1, var3, 1, 1, var7, 1, 4, var7, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
               this.a(var1, var3, 12, 1, var7, 12, 4, var7, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
               this.a(var1, Blocks.cPs.yz(), 2, 3, var7, var3);
               this.a(var1, Blocks.cPs.yz(), 11, 3, var7, var3);
               if (this.dVw) {
                  this.a(var1, var3, 1, 6, var7, 1, 9, var7, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
                  this.a(var1, var3, 12, 6, var7, 12, 9, var7, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
               }
            } else {
               this.a(var1, var3, 1, 1, var7, 1, 4, var7, Blocks.cPp.yz(), Blocks.cPp.yz(), false);
               this.a(var1, var3, 12, 1, var7, 12, 4, var7, Blocks.cPp.yz(), Blocks.cPp.yz(), false);
               if (this.dVw) {
                  this.a(var1, var3, 1, 6, var7, 1, 9, var7, Blocks.cPp.yz(), Blocks.cPp.yz(), false);
                  this.a(var1, var3, 12, 6, var7, 12, 9, var7, Blocks.cPp.yz(), Blocks.cPp.yz(), false);
               }
            }
         }

         for (byte var10 = 3; var10 < 12; var10 += 2) {
            this.a(var1, var3, 3, 1, var10, 4, 3, var10, Blocks.cPp.yz(), Blocks.cPp.yz(), false);
            this.a(var1, var3, 6, 1, var10, 7, 3, var10, Blocks.cPp.yz(), Blocks.cPp.yz(), false);
            this.a(var1, var3, 9, 1, var10, 10, 3, var10, Blocks.cPp.yz(), Blocks.cPp.yz(), false);
         }

         if (this.dVw) {
            this.a(var1, var3, 1, 5, 1, 3, 5, 13, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
            this.a(var1, var3, 10, 5, 1, 12, 5, 13, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
            this.a(var1, var3, 4, 5, 1, 9, 5, 2, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
            this.a(var1, var3, 4, 5, 12, 9, 5, 13, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
            this.a(var1, Blocks.cOx.yz(), 9, 5, 11, var3);
            this.a(var1, Blocks.cOx.yz(), 8, 5, 11, var3);
            this.a(var1, Blocks.cOx.yz(), 9, 5, 10, var3);
            this.a(var1, var3, 3, 6, 2, 3, 6, 12, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
            this.a(var1, var3, 10, 6, 2, 10, 6, 10, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
            this.a(var1, var3, 4, 6, 2, 9, 6, 2, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
            this.a(var1, var3, 4, 6, 12, 8, 6, 12, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
            this.a(var1, Blocks.cQg.yz(), 9, 6, 11, var3);
            this.a(var1, Blocks.cQg.yz(), 8, 6, 11, var3);
            this.a(var1, Blocks.cQg.yz(), 9, 6, 10, var3);
            int var11 = this.g(Blocks.cPM, 3);
            this.a(var1, Blocks.cPM.aM(var11), 10, 1, 13, var3);
            this.a(var1, Blocks.cPM.aM(var11), 10, 2, 13, var3);
            this.a(var1, Blocks.cPM.aM(var11), 10, 3, 13, var3);
            this.a(var1, Blocks.cPM.aM(var11), 10, 4, 13, var3);
            this.a(var1, Blocks.cPM.aM(var11), 10, 5, 13, var3);
            this.a(var1, Blocks.cPM.aM(var11), 10, 6, 13, var3);
            this.a(var1, Blocks.cPM.aM(var11), 10, 7, 13, var3);
            byte var8 = 7;
            byte var9 = 7;
            this.a(var1, Blocks.cQg.yz(), 6, 9, 7, var3);
            this.a(var1, Blocks.cQg.yz(), 7, 9, 7, var3);
            this.a(var1, Blocks.cQg.yz(), 6, 8, 7, var3);
            this.a(var1, Blocks.cQg.yz(), 7, 8, 7, var3);
            this.a(var1, Blocks.cQg.yz(), 6, 7, 7, var3);
            this.a(var1, Blocks.cQg.yz(), 7, 7, 7, var3);
            this.a(var1, Blocks.cQg.yz(), 5, 7, 7, var3);
            this.a(var1, Blocks.cQg.yz(), 8, 7, 7, var3);
            this.a(var1, Blocks.cQg.yz(), 6, 7, 6, var3);
            this.a(var1, Blocks.cQg.yz(), 6, 7, 8, var3);
            this.a(var1, Blocks.cQg.yz(), 7, 7, 6, var3);
            this.a(var1, Blocks.cQg.yz(), 7, 7, 8, var3);
            this.a(var1, Blocks.cPs.yz(), 5, 8, 7, var3);
            this.a(var1, Blocks.cPs.yz(), 8, 8, 7, var3);
            this.a(var1, Blocks.cPs.yz(), 6, 8, 6, var3);
            this.a(var1, Blocks.cPs.yz(), 6, 8, 8, var3);
            this.a(var1, Blocks.cPs.yz(), 7, 8, 6, var3);
            this.a(var1, Blocks.cPs.yz(), 7, 8, 8, var3);
         }

         this.a(var1, var3, var2, 3, 3, 5, net.minecraft.util.dg.a(dVv, Items.cVx.a(var2, 1, 5, 2)), 1 + var2.nextInt(4));
         if (this.dVw) {
            this.a(var1, Blocks.cOs.yz(), 12, 9, 1, var3);
            this.a(var1, var3, var2, 12, 8, 1, net.minecraft.util.dg.a(dVv, Items.cVx.a(var2, 1, 5, 2)), 1 + var2.nextInt(4));
         }

         return true;
      }
   }
}
