package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class dd extends dm {
   public dd() {
   }

   public dd(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
   }

   public static dd h(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      w var8 = w.a(var3, var4, var5, 0, 0, 0, 9, 9, 6, var6);
      return f(var8) && y.a(var1, var8) == null ? new dd(var0, var7, var2, var8, var6) : null;
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dWh < 0) {
         this.dWh = this.b(var1, var3);
         if (this.dWh < 0) {
            return true;
         }

         this.dTY.ad(0, this.dWh - this.dTY.dTV + 9 - 1, 0);
      }

      this.a(var1, var3, 1, 1, 1, 7, 5, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 0, 0, 8, 0, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 5, 0, 8, 5, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 6, 1, 8, 6, 4, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 7, 2, 8, 7, 3, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      int var4 = this.g(Blocks.cPv, 3);
      int var5 = this.g(Blocks.cPv, 2);

      for (int var6 = -1; var6 <= 2; var6++) {
         for (int var7 = 0; var7 <= 8; var7++) {
            this.a(var1, Blocks.cPv.aM(var4), var7, 6 + var6, var6, var3);
            this.a(var1, Blocks.cPv.aM(var5), var7, 6 + var6, 5 - var6, var3);
         }
      }

      this.a(var1, var3, 0, 1, 0, 0, 1, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 1, 5, 8, 1, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 8, 1, 0, 8, 1, 4, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 2, 1, 0, 7, 1, 0, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 2, 0, 0, 4, 0, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 2, 5, 0, 4, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 8, 2, 5, 8, 4, 5, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 8, 2, 0, 8, 4, 0, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 2, 1, 0, 4, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 2, 5, 7, 4, 5, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 8, 2, 1, 8, 4, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 2, 0, 7, 4, 0, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, Blocks.cQB.yz(), 4, 2, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 5, 2, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 6, 2, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 4, 3, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 5, 3, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 6, 3, 0, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 3, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 3, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 0, 3, 3, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 2, 3, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 3, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 8, 3, 3, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 2, 5, var3);
      this.a(var1, Blocks.cQB.yz(), 3, 2, 5, var3);
      this.a(var1, Blocks.cQB.yz(), 5, 2, 5, var3);
      this.a(var1, Blocks.cQB.yz(), 6, 2, 5, var3);
      this.a(var1, var3, 1, 4, 1, 7, 4, 1, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 4, 4, 7, 4, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 3, 4, 7, 3, 4, Blocks.cPp.yz(), Blocks.cPp.yz(), false);
      this.a(var1, Blocks.cOx.yz(), 7, 1, 4, var3);
      this.a(var1, Blocks.cPv.aM(this.g(Blocks.cPv, 0)), 7, 1, 3, var3);
      int var9 = this.g(Blocks.cPv, 3);
      this.a(var1, Blocks.cPv.aM(var9), 6, 1, 4, var3);
      this.a(var1, Blocks.cPv.aM(var9), 5, 1, 4, var3);
      this.a(var1, Blocks.cPv.aM(var9), 4, 1, 4, var3);
      this.a(var1, Blocks.cPv.aM(var9), 3, 1, 4, var3);
      this.a(var1, Blocks.cQg.yz(), 6, 1, 3, var3);
      this.a(var1, Blocks.cPT.yz(), 6, 2, 3, var3);
      this.a(var1, Blocks.cQg.yz(), 4, 1, 3, var3);
      this.a(var1, Blocks.cPT.yz(), 4, 2, 3, var3);
      this.a(var1, Blocks.cPA.yz(), 7, 1, 1, var3);
      this.a(var1, Blocks.cOs.yz(), 1, 1, 0, var3);
      this.a(var1, Blocks.cOs.yz(), 1, 2, 0, var3);
      this.a(var1, var3, var2, 1, 1, 0, net.minecraft.util.ao.hz(this.g(Blocks.cPG, 1)));
      if (this.a(var1, 1, 0, -1, var3).dg().xO() == Material.bhM && this.a(var1, 1, -1, -1, var3).dg().xO() != Material.bhM) {
         this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 1, 0, -1, var3);
      }

      for (int var10 = 0; var10 < 6; var10++) {
         for (int var8 = 0; var8 < 9; var8++) {
            this.b(var1, var8, 9, var10, var3);
            this.b(var1, Blocks.cOw.yz(), var8, -1, var10, var3);
         }
      }

      this.a(var1, var3, 2, 1, 2, 1);
      return true;
   }

   @Override
   protected int bs(int var1, int var2) {
      return 1;
   }
}
