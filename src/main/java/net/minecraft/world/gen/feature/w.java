package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class w extends ao {
   private final Block dRV;

   public w(Block var1) {
      this.dRV = var1;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      if (var1.L(var3.arJ()).dg() != Blocks.cOt) {
         return false;
      } else if (var1.L(var3.arK()).dg() != Blocks.cOt) {
         return false;
      } else if (var1.L(var3).dg().xO() != Material.bhM && var1.L(var3).dg() != Blocks.cOt) {
         return false;
      } else {
         int var4 = 0;
         if (var1.L(var3.arN()).dg() == Blocks.cOt) {
            var4++;
         }

         if (var1.L(var3.arO()).dg() == Blocks.cOt) {
            var4++;
         }

         if (var1.L(var3.arL()).dg() == Blocks.cOt) {
            var4++;
         }

         if (var1.L(var3.arM()).dg() == Blocks.cOt) {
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

         if (var4 == 3 && var5 == 1) {
            var1.a(var3, this.dRV.yz(), 2);
            var1.a(this.dRV, var3, var2);
         }

         return true;
      }
   }
}
