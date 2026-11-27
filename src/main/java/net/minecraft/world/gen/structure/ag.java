package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ag extends y {
   public ag() {
   }

   public ag(int var1, Random var2, w var3, net.minecraft.util.ao var4) {
      super(var1);
      this.dTZ = var4;
      this.dTY = var3;
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
   }

   public static w c(List<y> var0, Random var1, int var2, int var3, int var4, net.minecraft.util.ao var5) {
      w var6 = new w(var2, var3 - 5, var4, var2, var3 + 2, var4);
      switch (var5) {
         case dzI:
            var6.dTU = var2 + 2;
            var6.dTT = var4 - 8;
            break;
         case dzJ:
            var6.dTU = var2 + 2;
            var6.dTW = var4 + 8;
            break;
         case dzK:
            var6.dTR = var2 - 8;
            var6.dTW = var4 + 2;
            break;
         case dzL:
            var6.dTU = var2 + 8;
            var6.dTW = var4 + 2;
      }

      return y.a(var0, var6) != null ? null : var6;
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      int var4 = this.azE();
      if (this.dTZ != null) {
         switch (this.dTZ) {
            case dzI:
               ab.a(var1, var2, var3, this.dTY.dTR, this.dTY.dTS, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, var4);
               break;
            case dzJ:
               ab.a(var1, var2, var3, this.dTY.dTR, this.dTY.dTS, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, var4);
               break;
            case dzK:
               ab.a(var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTS, this.dTY.dTT, net.minecraft.util.ao.dzK, var4);
               break;
            case dzL:
               ab.a(var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTS, this.dTY.dTT, net.minecraft.util.ao.dzL, var4);
         }
      }
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.a(var1, var3)) {
         return false;
      } else {
         this.a(var1, var3, 0, 5, 0, 2, 7, 1, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         this.a(var1, var3, 0, 0, 7, 2, 2, 8, Blocks.cOs.yz(), Blocks.cOs.yz(), false);

         for (int var4 = 0; var4 < 5; var4++) {
            this.a(var1, var3, 0, 5 - var4 - (var4 < 4 ? 1 : 0), 2 + var4, 2, 7 - var4, 2 + var4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
         }

         return true;
      }
   }
}
