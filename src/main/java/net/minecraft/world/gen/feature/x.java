package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockVine;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.bt;
import net.minecraft.world.World;

public class x extends s {
   public x(boolean var1, int var2, int var3, IBlockState var4, IBlockState var5) {
      super(var1, var2, var3, var4, var5);
   }

   @Override
   public boolean b(World var1, Random var2, net.minecraft.util.b var3) {
      int var4 = this.m(var2);
      if (!this.a(var1, var2, var3, var4)) {
         return false;
      } else {
         this.j(var1, var3.hq(var4), 2);

         for (int var5 = var3.xg() + var4 - 2 - var2.nextInt(4); var5 > var3.xg() + var4 / 2; var5 -= 2 + var2.nextInt(4)) {
            float var6 = var2.nextFloat() * (float) Math.PI * 2.0F;
            int var7 = var3.xf() + (int)(0.5F + bt.bB(var6) * 4.0F);
            int var8 = var3.xj() + (int)(0.5F + bt.bx(var6) * 4.0F);

            for (int var9 = 0; var9 < 5; var9++) {
               var7 = var3.xf() + (int)(1.5F + bt.bB(var6) * (float)var9);
               var8 = var3.xj() + (int)(1.5F + bt.bx(var6) * (float)var9);
               this.N(var1, new net.minecraft.util.b(var7, var5 - 3 + var9 / 2, var8), this.dRP);
            }

            int var17 = 1 + var2.nextInt(2);
            int var10 = var5;

            for (int var11 = var5 - var17; var11 <= var10; var11++) {
               int var12 = var11 - var10;
               this.i(var1, new net.minecraft.util.b(var7, var11, var8), 1 - var12);
            }
         }

         for (int var13 = 0; var13 < var4; var13++) {
            net.minecraft.util.b var14 = var3.hq(var13);
            if (this.L(var1.L(var14).dg())) {
               this.N(var1, var14, this.dRP);
               if (var13 > 0) {
                  this.a(var1, var2, var14.arN(), BlockVine.bgC);
                  this.a(var1, var2, var14.arL(), BlockVine.bgD);
               }
            }

            if (var13 < var4 - 1) {
               net.minecraft.util.b var15 = var14.arO();
               if (this.L(var1.L(var15).dg())) {
                  this.N(var1, var15, this.dRP);
                  if (var13 > 0) {
                     this.a(var1, var2, var15.arO(), BlockVine.bgE);
                     this.a(var1, var2, var15.arL(), BlockVine.bgD);
                  }
               }

               net.minecraft.util.b var16 = var14.arM().arO();
               if (this.L(var1.L(var16).dg())) {
                  this.N(var1, var16, this.dRP);
                  if (var13 > 0) {
                     this.a(var1, var2, var16.arO(), BlockVine.bgE);
                     this.a(var1, var2, var16.arM(), BlockVine.bgB);
                  }
               }

               net.minecraft.util.b var18 = var14.arM();
               if (this.L(var1.L(var18).dg())) {
                  this.N(var1, var18, this.dRP);
                  if (var13 > 0) {
                     this.a(var1, var2, var18.arN(), BlockVine.bgC);
                     this.a(var1, var2, var18.arM(), BlockVine.bgB);
                  }
               }
            }
         }

         return true;
      }
   }

   private void a(World var1, Random var2, net.minecraft.util.b var3, PropertyBool var4) {
      if (var2.nextInt(3) > 0 && var1.aG(var3)) {
         this.N(var1, var3, Blocks.cQF.yz().a(var4, true));
      }
   }

   private void j(World var1, net.minecraft.util.b var2, int var3) {
      byte var4 = 2;

      for (int var5 = -2; var5 <= 0; var5++) {
         this.h(var1, var2.hq(var5), var3 + 1 - var5);
      }
   }
}
