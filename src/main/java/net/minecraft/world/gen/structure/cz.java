package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class cz extends dm {
   public cz() {
   }

   public cz(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
   }

   public static cz d(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      w var8 = w.a(var3, var4, var5, 0, 0, 0, 5, 12, 9, var6);
      return f(var8) && y.a(var1, var8) == null ? new cz(var0, var7, var2, var8, var6) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dWh < 0) {
         this.dWh = this.b(var1, var3);
         if (this.dWh < 0) {
            return true;
         }

         this.dTY.ad(0, this.dWh - this.dTY.dTV + 12 - 1, 0);
      }

      this.a(var1, var3, 1, 1, 1, 3, 3, 7, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 1, 5, 1, 3, 9, 3, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 1, 0, 0, 3, 0, 8, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 1, 0, 3, 10, 0, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 1, 1, 0, 10, 3, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 4, 1, 1, 4, 10, 3, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 0, 4, 0, 4, 7, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 4, 0, 4, 4, 4, 7, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 1, 8, 3, 4, 8, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 5, 4, 3, 10, 4, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 5, 5, 3, 5, 7, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 9, 0, 4, 9, 4, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 4, 0, 4, 4, 4, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, Blocks.cOw.yz(), 0, 11, 2, var3);
      this.a(var1, Blocks.cOw.yz(), 4, 11, 2, var3);
      this.a(var1, Blocks.cOw.yz(), 2, 11, 0, var3);
      this.a(var1, Blocks.cOw.yz(), 2, 11, 4, var3);
      this.a(var1, Blocks.cOw.yz(), 1, 1, 6, var3);
      this.a(var1, Blocks.cOw.yz(), 1, 1, 7, var3);
      this.a(var1, Blocks.cOw.yz(), 2, 1, 7, var3);
      this.a(var1, Blocks.cOw.yz(), 3, 1, 6, var3);
      this.a(var1, Blocks.cOw.yz(), 3, 1, 7, var3);
      this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 1, 1, 5, var3);
      this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 2, 1, 6, var3);
      this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 3, 1, 5, var3);
      this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 1)), 1, 2, 7, var3);
      this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 0)), 3, 2, 7, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 3, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 4, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 4, 3, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 6, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 7, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 4, 6, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 4, 7, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 6, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 7, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 6, 4, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 7, 4, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 3, 6, var3);
      this.a(var1, Blocks.cQB.yz(), 4, 3, 6, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 3, 8, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ.ato()), 2, 4, 7, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ.atp()), 1, 4, 6, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ.ats()), 3, 4, 6, var3);
      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ), 2, 4, 5, var3);
      int var4 = this.g(Blocks.cPM, 4);

      for (int var5 = 1; var5 <= 9; var5++) {
         this.a(var1, Blocks.cPM.aM(var4), 3, var5, 3, var3);
      }

      this.a(var1, Blocks.cOs.yz(), 2, 1, 0, var3);
      this.a(var1, Blocks.cOs.yz(), 2, 2, 0, var3);
      this.a(var1, var3, var2, 2, 1, 0, net.minecraft.util.ao.hz(this.g(Blocks.cPG, 1)));
      if (this.a(var1, 2, 0, -1, var3).dg().xO() == Material.bhM && this.a(var1, 2, -1, -1, var3).dg().xO() != Material.bhM) {
         this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 2, 0, -1, var3);
      }

      for (int var7 = 0; var7 < 9; var7++) {
         for (int var6 = 0; var6 < 5; var6++) {
            this.b(var1, var6, 12, var7, var3);
            this.b(var1, Blocks.cOw.yz(), var6, -1, var7, var3);
         }
      }

      this.a(var1, var3, 2, 1, 2, 1);
      return true;
   }

   @Override
   protected int bs(int var1, int var2) {
      return 2;
   }
}
