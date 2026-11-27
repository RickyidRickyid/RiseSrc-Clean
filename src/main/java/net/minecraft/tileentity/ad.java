package net.minecraft.tileentity;

import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class ad extends d {
   public byte dwD;
   public boolean dwE;

   @Override
   public void b(net.minecraft.nbt.n var1) {
      super.b(var1);
      var1.a("note", this.dwD);
   }

   @Override
   public void a(net.minecraft.nbt.n var1) {
      super.a(var1);
      this.dwD = var1.eH("note");
      this.dwD = (byte)bt.F(this.dwD, 0, 24);
   }

   public void arv() {
      this.dwD = (byte)((this.dwD + 1) % 25);
      this.Mi();
   }

   public void ae(World var1, net.minecraft.util.b var2) {
      if (var1.L(var2.arJ()).dg().xO() == Material.bhM) {
         Material var3 = var1.L(var2.arK()).dg().xO();
         byte var4 = 0;
         if (var3 == Material.bhQ) {
            var4 = 1;
         }

         if (var3 == Material.bib) {
            var4 = 2;
         }

         if (var3 == Material.bie) {
            var4 = 3;
         }

         if (var3 == Material.bhP) {
            var4 = 4;
         }

         var1.c(var2, Blocks.cOT, var4, this.dwD);
      }
   }
}
