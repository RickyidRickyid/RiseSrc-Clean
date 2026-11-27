package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class dc extends dm {
   public dc() {
   }

   public dc(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
   }

   public static dc g(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      w var8 = w.a(var3, var4, var5, 0, 0, 0, 9, 7, 11, var6);
      return f(var8) && y.a(var1, var8) == null ? new dc(var0, var7, var2, var8, var6) : null;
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
      this.a(var1, var3, 2, 0, 6, 8, 0, 10, Blocks.cOv.yz(), Blocks.cOv.yz(), false);
      this.a(var1, Blocks.cOw.yz(), 6, 0, 6, var3);
      this.a(var1, var3, 2, 1, 6, 2, 1, 10, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
      this.a(var1, var3, 8, 1, 6, 8, 1, 10, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
      this.a(var1, var3, 3, 1, 10, 7, 1, 10, Blocks.cQg.yz(), Blocks.cQg.yz(), false);
      this.a(var1, var3, 1, 0, 1, 7, 0, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 0, 0, 0, 3, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 8, 0, 0, 8, 3, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 0, 0, 7, 1, 0, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 0, 5, 7, 1, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 2, 0, 7, 3, 0, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 2, 5, 7, 3, 5, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 4, 1, 8, 4, 1, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 4, 4, 8, 4, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 0, 5, 2, 8, 5, 3, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, Blocks.cOx.yz(), 0, 4, 2, var3);
      this.a(var1, Blocks.cOx.yz(), 0, 4, 3, var3);
      this.a(var1, Blocks.cOx.yz(), 8, 4, 2, var3);
      this.a(var1, Blocks.cOx.yz(), 8, 4, 3, var3);
      int var4 = this.g(Blocks.cPv, 3);
      int var5 = this.g(Blocks.cPv, 2);

      for (int var6 = -1; var6 <= 2; var6++) {
         for (int var7 = 0; var7 <= 8; var7++) {
            this.a(var1, Blocks.cPv.aM(var4), var7, 4 + var6, var6, var3);
            this.a(var1, Blocks.cPv.aM(var5), var7, 4 + var6, 5 - var6, var3);
         }
      }

      this.a(var1, Blocks.cOJ.yz(), 0, 2, 1, var3);
      this.a(var1, Blocks.cOJ.yz(), 0, 2, 4, var3);
      this.a(var1, Blocks.cOJ.yz(), 8, 2, 1, var3);
      this.a(var1, Blocks.cOJ.yz(), 8, 2, 4, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 3, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 2, 3, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 2, 5, var3);
      this.a(var1, Blocks.cQB.yz(), 3, 2, 5, var3);
      this.a(var1, Blocks.cQB.yz(), 5, 2, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 6, 2, 5, var3);
      this.a(var1, Blocks.cQg.yz(), 2, 1, 3, var3);
      this.a(var1, Blocks.cPT.yz(), 2, 2, 3, var3);
      this.a(var1, Blocks.cOx.yz(), 1, 1, 4, var3);
      this.a(var1, Blocks.cPv.aM(this.g(Blocks.cPv, 3)), 2, 1, 4, var3);
      this.a(var1, Blocks.cPv.aM(this.g(Blocks.cPv, 1)), 1, 1, 3, var3);
      this.a(var1, var3, 5, 0, 1, 7, 0, 3, Blocks.cPl.yz(), Blocks.cPl.yz(), false);
      this.a(var1, Blocks.cPl.yz(), 6, 1, 1, var3);
      this.a(var1, Blocks.cPl.yz(), 6, 1, 2, var3);
      this.a(var1, Blocks.cOs.yz(), 2, 1, 0, var3);
      this.a(var1, Blocks.cOs.yz(), 2, 2, 0, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ), 2, 3, 1, var3);
      this.a(var1, var3, var2, 2, 1, 0, net.minecraft.util.ao.hz(this.g(Blocks.cPG, 1)));
      if (this.a(var1, 2, 0, -1, var3).dg().xO() == Material.bhM && this.a(var1, 2, -1, -1, var3).dg().xO() != Material.bhM) {
         this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 2, 0, -1, var3);
      }

      this.a(var1, Blocks.cOs.yz(), 6, 1, 5, var3);
      this.a(var1, Blocks.cOs.yz(), 6, 2, 5, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ.ato()), 6, 3, 4, var3);
      this.a(var1, var3, var2, 6, 1, 5, net.minecraft.util.ao.hz(this.g(Blocks.cPG, 1)));

      for (int var8 = 0; var8 < 5; var8++) {
         for (int var9 = 0; var9 < 9; var9++) {
            this.b(var1, var9, 7, var8, var3);
            this.b(var1, Blocks.cOw.yz(), var9, -1, var8, var3);
         }
      }

      this.a(var1, var3, 4, 1, 2, 2);
      return true;
   }

   @Override
   protected int bs(int var1, int var2) {
      return var1 == 0 ? 4 : super.bs(var1, var2);
   }
}
