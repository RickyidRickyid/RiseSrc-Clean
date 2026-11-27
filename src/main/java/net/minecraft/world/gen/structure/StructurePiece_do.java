package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class StructurePiece_do extends dm {
   private boolean dWk;
   private int dWl;

   public StructurePiece_do() {
   }

   public StructurePiece_do(dk var1, int var2, Random var3, w var4, net.minecraft.util.ao var5) {
      super(var1, var2);
      this.dTZ = var5;
      this.dTY = var4;
      this.dWk = var3.nextBoolean();
      this.dWl = var3.nextInt(3);
   }

   @Override
   protected void N(net.minecraft.nbt.n var1) {
      super.N(var1);
      var1.B("T", this.dWl);
      var1.o("C", this.dWk);
   }

   @Override
   protected void O(net.minecraft.nbt.n var1) {
      super.O(var1);
      this.dWl = var1.eJ("T");
      this.dWk = var1.eR("C");
   }

   public static StructurePiece_do l(dk var0, List<y> var1, Random var2, int var3, int var4, int var5, net.minecraft.util.ao var6, int var7) {
      w var8 = w.a(var3, var4, var5, 0, 0, 0, 4, 6, 5, var6);
      return f(var8) && y.a(var1, var8) == null ? new StructurePiece_do(var0, var7, var2, var8, var6) : null;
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

      this.a(var1, var3, 1, 1, 1, 3, 5, 4, Blocks.cOs.yz(), Blocks.cOs.yz(), false);
      this.a(var1, var3, 0, 0, 0, 3, 0, 4, Blocks.cOw.yz(), Blocks.cOw.yz(), false);
      this.a(var1, var3, 1, 0, 1, 2, 0, 3, Blocks.cOv.yz(), Blocks.cOv.yz(), false);
      if (this.dWk) {
         this.a(var1, var3, 1, 4, 1, 2, 4, 3, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      } else {
         this.a(var1, var3, 1, 5, 1, 2, 5, 3, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      }

      this.a(var1, Blocks.cOJ.yz(), 1, 4, 0, var3);
      this.a(var1, Blocks.cOJ.yz(), 2, 4, 0, var3);
      this.a(var1, Blocks.cOJ.yz(), 1, 4, 4, var3);
      this.a(var1, Blocks.cOJ.yz(), 2, 4, 4, var3);
      this.a(var1, Blocks.cOJ.yz(), 0, 4, 1, var3);
      this.a(var1, Blocks.cOJ.yz(), 0, 4, 2, var3);
      this.a(var1, Blocks.cOJ.yz(), 0, 4, 3, var3);
      this.a(var1, Blocks.cOJ.yz(), 3, 4, 1, var3);
      this.a(var1, Blocks.cOJ.yz(), 3, 4, 2, var3);
      this.a(var1, Blocks.cOJ.yz(), 3, 4, 3, var3);
      this.a(var1, var3, 0, 1, 0, 0, 3, 0, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 3, 1, 0, 3, 3, 0, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 0, 1, 4, 0, 3, 4, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 3, 1, 4, 3, 3, 4, Blocks.cOJ.yz(), Blocks.cOJ.yz(), false);
      this.a(var1, var3, 0, 1, 1, 0, 3, 3, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 3, 1, 1, 3, 3, 3, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 1, 0, 2, 3, 0, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, var3, 1, 1, 4, 2, 3, 4, Blocks.cOx.yz(), Blocks.cOx.yz(), false);
      this.a(var1, Blocks.cQB.yz(), 0, 2, 2, var3);
      this.a(var1, Blocks.cQB.yz(), 3, 2, 2, var3);
      if (this.dWl > 0) {
         this.a(var1, Blocks.cQg.yz(), this.dWl, 1, 3, var3);
         this.a(var1, Blocks.cPT.yz(), this.dWl, 2, 3, var3);
      }

      this.a(var1, Blocks.cOs.yz(), 1, 1, 0, var3);
      this.a(var1, Blocks.cOs.yz(), 1, 2, 0, var3);
      this.a(var1, var3, var2, 1, 1, 0, net.minecraft.util.ao.hz(this.g(Blocks.cPG, 1)));
      if (this.a(var1, 1, 0, -1, var3).dg().xO() == Material.bhM && this.a(var1, 1, -1, -1, var3).dg().xO() != Material.bhM) {
         this.a(var1, Blocks.cPO.aM(this.g(Blocks.cPO, 3)), 1, 0, -1, var3);
      }

      for (int var4 = 0; var4 < 5; var4++) {
         for (int var5 = 0; var5 < 4; var5++) {
            this.b(var1, var5, 6, var4, var3);
            this.b(var1, Blocks.cOw.yz(), var5, -1, var4, var3);
         }
      }

      this.a(var1, var3, 1, 1, 2, 1);
      return true;
   }
}
