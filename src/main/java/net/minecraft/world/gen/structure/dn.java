package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class dn extends dm {
   public dn() {
   }

   public dn(dk var1, int var2, Random var3, int var4, int var5) {
      super(var1, var2);
      this.dTZ = net.minecraft.util.ar.dAj.g(var3);
      switch (this.dTZ) {
         case dzI:
         case dzJ:
            this.dTY = new w(var4, 64, var5, var4 + 6 - 1, 78, var5 + 6 - 1);
            break;
         default:
            this.dTY = new w(var4, 64, var5, var4 + 6 - 1, 78, var5 + 6 - 1);
      }
   }

   @Override
   public void a(y var1, List<y> var2, Random var3) {
      cx.c((dk)var1, var2, var3, this.dTY.dTR - 1, this.dTY.dTV - 4, this.dTY.dTT + 1, net.minecraft.util.ao.dzK, this.azE());
      cx.c((dk)var1, var2, var3, this.dTY.dTU + 1, this.dTY.dTV - 4, this.dTY.dTT + 1, net.minecraft.util.ao.dzL, this.azE());
      cx.c((dk)var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTV - 4, this.dTY.dTT - 1, net.minecraft.util.ao.dzI, this.azE());
      cx.c((dk)var1, var2, var3, this.dTY.dTR + 1, this.dTY.dTV - 4, this.dTY.dTW + 1, net.minecraft.util.ao.dzJ, this.azE());
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dWh < 0) {
         this.dWh = this.b(var1, var3);
         if (this.dWh < 0) {
            return true;
         }

         this.dTY.ad(0, this.dWh - this.dTY.dTV + 3, 0);
      }

      this.a(var1, var3, 1, 0, 1, 4, 12, 4, Blocks.cOw.yz(), Blocks.cOA.yz(), false);
      this.a(var1, Blocks.cOs.yz(), 2, 12, 2, var3);
      this.a(var1, Blocks.cOs.yz(), 3, 12, 2, var3);
      this.a(var1, Blocks.cOs.yz(), 2, 12, 3, var3);
      this.a(var1, Blocks.cOs.yz(), 3, 12, 3, var3);
      this.a(var1, Blocks.cQg.yz(), 1, 13, 1, var3);
      this.a(var1, Blocks.cQg.yz(), 1, 14, 1, var3);
      this.a(var1, Blocks.cQg.yz(), 4, 13, 1, var3);
      this.a(var1, Blocks.cQg.yz(), 4, 14, 1, var3);
      this.a(var1, Blocks.cQg.yz(), 1, 13, 4, var3);
      this.a(var1, Blocks.cQg.yz(), 1, 14, 4, var3);
      this.a(var1, Blocks.cQg.yz(), 4, 13, 4, var3);
      this.a(var1, Blocks.cQg.yz(), 4, 14, 4, var3);
      this.a(var1, var3, 1, 15, 1, 4, 15, 4, Blocks.cOw.yz(), Blocks.cOw.yz(), false);

      for (int var4 = 0; var4 <= 5; var4++) {
         for (int var5 = 0; var5 <= 5; var5++) {
            if (var5 == 0 || var5 == 5 || var4 == 0 || var4 == 5) {
               this.a(var1, Blocks.cOF.yz(), var5, 11, var4, var3);
               this.b(var1, var5, 12, var4, var3);
            }
         }
      }

      return true;
   }
}
