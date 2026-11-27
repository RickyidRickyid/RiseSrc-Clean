package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class df extends dm {
   public df() {
   }

   public df(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
   }

   public static df j(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      w var8 = w.a(var3, var4, var5, 0, 0, 0, 9, 7, 12, var6);
      return f(var8) && y.a(var1, var8) == null ? new df(var0, var7, var2, var8, var6) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dWh < 0) {
         this.dWh = this.b(var1, var3);
         if (this.dWh < 0) {
            return true;
         }

         this.dTY.ad(0, this.dWh - this.dTY.dTV + 7 - 1, 0);
      }

      this.a(var1, var3, 1, 1, 1, 7, 4, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 2, 1, 6, 8, 4, 10, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 2, 0, 5, 8, 0, 10, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 0, 1, 7, 0, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 0, 0, 0, 3, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 8, 0, 0, 8, 3, 10, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 0, 0, 7, 2, 0, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 0, 5, 2, 1, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 2, 0, 6, 2, 3, 10, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 3, 0, 10, 7, 3, 10, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 2, 0, 7, 3, 0, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 2, 5, 2, 3, 5, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 4, 1, 8, 4, 1, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 4, 4, 3, 4, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 5, 2, 8, 5, 3, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, Blocks.cOx.yz(), 0, 4, 2, var3);
      this.a(var1, Blocks.cOx.yz(), 0, 4, 3, var3);
      this.a(var1, Blocks.cOx.yz(), 8, 4, 2, var3);
      this.a(var1, Blocks.cOx.yz(), 8, 4, 3, var3);
      this.a(var1, Blocks.cOx.yz(), 8, 4, 4, var3);
      int var4 = this.g(Blocks.cPv, 3);
      int var5 = this.g(Blocks.cPv, 2);

      for (int var6 = -1; var6 <= 2; var6++) {
         for (int var7 = 0; var7 <= 8; var7++) {
            this.a(var1, Blocks.cPv.aM(var4), var7, 4 + var6, var6, var3);
            if ((var6 > -1 || var7 <= 1) && (var6 > 0 || var7 <= 3) && (var6 > 1 || var7 <= 4 || var7 >= 6)) {
               this.a(var1, Blocks.cPv.aM(var5), var7, 4 + var6, 5 - var6, var3);
            }
         }
      }

      this.a(var1, var3, 3, 4, 5, 3, 4, 10, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 7, 4, 2, 7, 4, 10, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 4, 5, 4, 4, 5, 10, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 6, 5, 4, 6, 5, 10, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 5, 6, 3, 5, 6, 10, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      int var10 = this.g(Blocks.cPv, 0);

      for (int var11 = 4; var11 >= 1; var11--) {
         this.a(var1, Blocks.cOx.yz(), var11, 2 + var11, 7 - var11, var3);

         for (int var8 = 8 - var11; var8 <= 10; var8++) {
            this.a(var1, Blocks.cPv.aM(var10), var11, 2 + var11, var8, var3);
         }
      }

      int var12 = this.g(Blocks.cPv, 1);
      this.a(var1, Blocks.cOx.yz(), 6, 6, 3, var3);
      this.a(var1, Blocks.cOx.yz(), 7, 5, 4, var3);
      this.a(var1, Blocks.cPv.aM(var12), 6, 6, 4, var3);

      for (int var13 = 6; var13 <= 8; var13++) {
         for (int var9 = 5; var9 <= 10; var9++) {
            this.a(var1, Blocks.cPv.aM(var12), var13, 12 - var13, var9, var3);
         }
      }

      this.a(var1, Blocks.cOJ.yz(), 0, 2, 1, var3);
      this.a(var1, Blocks.cOJ.yz(), 0, 2, 4, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 3, var3);
      this.a(var1, Blocks.cOJ.yz(), 4, 2, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 5, 2, 0, var3);
      this.a(var1, Blocks.cOJ.yz(), 6, 2, 0, var3);
      this.a(var1, Blocks.cOJ.yz(), 8, 2, 1, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 2, 3, var3);
      this.a(var1, Blocks.cOJ.yz(), 8, 2, 4, var3);
      this.a(var1, Blocks.cOx.yz(), 8, 2, 5, var3);
      this.a(var1, Blocks.cOJ.yz(), 8, 2, 6, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 2, 7, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 2, 8, var3);
      this.a(var1, Blocks.cOJ.yz(), 8, 2, 9, var3);
      this.a(var1, Blocks.cOJ.yz(), 2, 2, 6, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 2, 7, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 2, 8, var3);
      this.a(var1, Blocks.cOJ.yz(), 2, 2, 9, var3);
      this.a(var1, Blocks.cOJ.yz(), 4, 4, 10, var3);
      this.a(var1, Blocks.cQB.yz(), 5, 4, 10, var3);
      this.a(var1, Blocks.cOJ.yz(), 6, 4, 10, var3);
      this.a(var1, Blocks.cOx.yz(), 5, 5, 10, var3);
      this.a(var1, Blocks.cOs.yz(), 2, 1, 0, var3);
      this.a(var1, Blocks.cOs.yz(), 2, 2, 0, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ), 2, 3, 1, var3);
      this.a(var1, var3, var2, 2, 1, 0, net.minecraft.util.ao.hz(this.g(Blocks.cPG, 1)));
      this.a(var1, var3, 1, 0, -1, 3, 2, -1, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      if (this.a(var1, 2, 0, -1, var3).dg().xO() == Material.bhM && this.a(var1, 2, -1, -1, var3).dg().xO() != Material.bhM) {
         this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 2, 0, -1, var3);
      }

      for (int var14 = 0; var14 < 5; var14++) {
         for (int var16 = 0; var16 < 9; var16++) {
            this.b(var1, var16, 7, var14, var3);
            this.b(var1, Blocks.cOw.yz(), var16, -1, var14, var3);
         }
      }

      for (int var15 = 5; var15 < 11; var15++) {
         for (int var17 = 2; var17 < 9; var17++) {
            this.b(var1, var17, 7, var15, var3);
            this.b(var1, Blocks.cOw.yz(), var17, -1, var15, var3);
         }
      }

      this.a(var1, var3, 4, 1, 2, 2);
      return true;
   }
}
