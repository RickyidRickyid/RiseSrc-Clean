package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class r extends ao {
   private final Block dRM;
   private final boolean dRN;

   public r(Block var1, boolean var2) {
      this.dRM = var1;
      this.dRN = var2;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      if (var1.L(var3.arJ()).dg() != Blocks.cQn) {
         return false;
      } else if (var1.L(var3).dg().xO() != Material.bhM && var1.L(var3).dg() != Blocks.cQn) {
         return false;
      } else {
         int var4 = 0;
         if (var1.L(var3.arN()).dg() == Blocks.cQn) {
            var4++;
         }

         if (var1.L(var3.arO()).dg() == Blocks.cQn) {
            var4++;
         }

         if (var1.L(var3.arL()).dg() == Blocks.cQn) {
            var4++;
         }

         if (var1.L(var3.arM()).dg() == Blocks.cQn) {
            var4++;
         }

         if (var1.L(var3.arK()).dg() == Blocks.cQn) {
            var4++;
         }

         int var5 = 0;
         if (var1.aG(var3.arN())) {
            var5++;
         }

         if (var1.aG(var3.arO())) {
            var5++;
         }

         if (var1.aG(var3.arL())) {
            var5++;
         }

         if (var1.aG(var3.arM())) {
            var5++;
         }

         if (var1.aG(var3.arK())) {
            var5++;
         }

         if (!this.dRN && var4 == 4 && var5 == 1 || var4 == 5) {
            var1.a(var3, this.dRM.yz(), 2);
            var1.a(this.dRM, var3, var2);
         }

         return true;
      }
   }
}
