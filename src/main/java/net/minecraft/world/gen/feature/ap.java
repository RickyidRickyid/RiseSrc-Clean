package net.minecraft.world.gen.feature;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.dg;
import net.minecraft.world.World;

public class ap extends ao {
   private final List<dg> dSy;
   private final int dSz;

   public ap(List<dg> var1, int var2) {
      this.dSy = var1;
      this.dSz = var2;
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      Block var4;
      while (((var4 = var1.L(var3).dg()).xO() == Material.bhM || var4.xO() == Material.bhV) && var3.xg() > 1) {
         var3 = var3.arK();
      }

      if (var3.xg() < 1) {
         return false;
      } else {
         var3 = var3.arJ();

         for (int var5 = 0; var5 < 4; var5++) {
            net.minecraft.util.b var6 = var3.C(var2.nextInt(4) - var2.nextInt(4), var2.nextInt(3) - var2.nextInt(3), var2.nextInt(4) - var2.nextInt(4));
            if (var1.aG(var6) && World.v(var1, var6.arK())) {
               var1.a(var6, Blocks.cPw.yz(), 2);
               net.minecraft.tileentity.d var7 = var1.K(var6);
               if (var7 instanceof net.minecraft.tileentity.m) {
                  dg.a(var2, this.dSy, (net.minecraft.tileentity.m)var7, this.dSz);
               }

               net.minecraft.util.b var8 = var6.arO();
               net.minecraft.util.b var9 = var6.arN();
               net.minecraft.util.b var10 = var6.arL();
               net.minecraft.util.b var11 = var6.arM();
               if (var1.aG(var9) && World.v(var1, var9.arK())) {
                  var1.a(var9, Blocks.cPs.yz(), 2);
               }

               if (var1.aG(var8) && World.v(var1, var8.arK())) {
                  var1.a(var8, Blocks.cPs.yz(), 2);
               }

               if (var1.aG(var10) && World.v(var1, var10.arK())) {
                  var1.a(var10, Blocks.cPs.yz(), 2);
               }

               if (var1.aG(var11) && World.v(var1, var11.arK())) {
                  var1.a(var11, Blocks.cPs.yz(), 2);
               }

               return true;
            }
         }

         return false;
      }
   }
}
