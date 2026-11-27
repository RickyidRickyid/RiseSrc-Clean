package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class dg extends dm {
   private boolean dVV;

   public dg() {
   }

   public dg(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
      this.dVV = var3.nextBoolean();
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.o("Terrace", this.dVV);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dVV = var1.eR("Terrace");
   }

   public static dg k(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      w var8 = w.a(var3, var4, var5, 0, 0, 0, 5, 6, 5, var6);
      return y.a(var1, var8) != null ? null : new dg(var0, var7, var2, var8, var6);
   }

   @Override
   public boolean a(World var1, Random var2, w var3) {
      if (this.dWh < 0) {
         this.dWh = this.b(var1, var3);
         if (this.dWh < 0) {
            return true;
         }

         this.dTY.ad(0, this.dWh - this.dTY.dTV + 6 - 1, 0);
      }

      this.a(var1, var3, 0, 0, 0, 4, 0, 4, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 0, 4, 0, 4, 4, 4, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 1, 4, 1, 3, 4, 3, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, Blocks.cOw.yz(), 0, 1, 0, var3);
      this.a(var1, Blocks.cOw.yz(), 0, 2, 0, var3);
      this.a(var1, Blocks.cOw.yz(), 0, 3, 0, var3);
      this.a(var1, Blocks.cOw.yz(), 4, 1, 0, var3);
      this.a(var1, Blocks.cOw.yz(), 4, 2, 0, var3);
      this.a(var1, Blocks.cOw.yz(), 4, 3, 0, var3);
      this.a(var1, Blocks.cOw.yz(), 0, 1, 4, var3);
      this.a(var1, Blocks.cOw.yz(), 0, 2, 4, var3);
      this.a(var1, Blocks.cOw.yz(), 0, 3, 4, var3);
      this.a(var1, Blocks.cOw.yz(), 4, 1, 4, var3);
      this.a(var1, Blocks.cOw.yz(), 4, 2, 4, var3);
      this.a(var1, Blocks.cOw.yz(), 4, 3, 4, var3);
      this.a(var1, var3, 0, 1, 1, 0, 3, 3, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 4, 1, 1, 4, 3, 3, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 1, 4, 3, 3, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 2, 2, 4, var3);
      this.a(var1, Blocks.cQB.yz(), 4, 2, 2, var3);
      this.a(var1, Blocks.cOx.yz(), 1, 1, 0, var3);
      this.a(var1, Blocks.cOx.yz(), 1, 2, 0, var3);
      this.a(var1, Blocks.cOx.yz(), 1, 3, 0, var3);
      this.a(var1, Blocks.cOx.yz(), 2, 3, 0, var3);
      this.a(var1, Blocks.cOx.yz(), 3, 3, 0, var3);
      this.a(var1, Blocks.cOx.yz(), 3, 2, 0, var3);
      this.a(var1, Blocks.cOx.yz(), 3, 1, 0, var3);
      if (this.a(var1, 2, 0, -1, var3).dg().xO() == Material.bhM && this.a(var1, 2, -1, -1, var3).dg().xO() != Material.bhM) {
         this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 2, 0, -1, var3);
      }

      this.a(var1, var3, 1, 1, 1, 3, 3, 3, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      if (this.dVV) {
         this.a(var1, Blocks.cQg.yz(), 0, 5, 0, var3);
         this.a(var1, Blocks.cQg.yz(), 1, 5, 0, var3);
         this.a(var1, Blocks.cQg.yz(), 2, 5, 0, var3);
         this.a(var1, Blocks.cQg.yz(), 3, 5, 0, var3);
         this.a(var1, Blocks.cQg.yz(), 4, 5, 0, var3);
         this.a(var1, Blocks.cQg.yz(), 0, 5, 4, var3);
         this.a(var1, Blocks.cQg.yz(), 1, 5, 4, var3);
         this.a(var1, Blocks.cQg.yz(), 2, 5, 4, var3);
         this.a(var1, Blocks.cQg.yz(), 3, 5, 4, var3);
         this.a(var1, Blocks.cQg.yz(), 4, 5, 4, var3);
         this.a(var1, Blocks.cQg.yz(), 4, 5, 1, var3);
         this.a(var1, Blocks.cQg.yz(), 4, 5, 2, var3);
         this.a(var1, Blocks.cQg.yz(), 4, 5, 3, var3);
         this.a(var1, Blocks.cQg.yz(), 0, 5, 1, var3);
         this.a(var1, Blocks.cQg.yz(), 0, 5, 2, var3);
         this.a(var1, Blocks.cQg.yz(), 0, 5, 3, var3);
      }

      if (this.dVV) {
         int var4 = this.g(Blocks.cPM, 3);
         this.a(var1, Blocks.cPM.aM(var4), 3, 1, 3, var3);
         this.a(var1, Blocks.cPM.aM(var4), 3, 2, 3, var3);
         this.a(var1, Blocks.cPM.aM(var4), 3, 3, 3, var3);
         this.a(var1, Blocks.cPM.aM(var4), 3, 4, 3, var3);
      }

      this.a(var1, Blocks.cPs.yz().a(BlockTorch.bgd, this.dTZ), 2, 3, 1, var3);

      for (int var6 = 0; var6 < 5; var6++) {
         for (int var5 = 0; var5 < 5; var5++) {
            this.b(var1, var5, 6, var6, var3);
            this.b(var1, Blocks.cOw.yz(), var5, -1, var6, var3);
         }
      }

      this.a(var1, var3, 1, 1, 2, 1);
      return true;
   }
}
