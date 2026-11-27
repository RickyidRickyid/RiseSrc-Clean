package net.minecraft.world.chunk.storage;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public class g {
   private final int dMU;
   private int dMV;
   private int dMW;
   private char[] dMX;
   private net.minecraft.world.chunk.i dMY;
   private net.minecraft.world.chunk.i dMZ;

   public g(int var1, boolean var2) {
      this.dMU = var1;
      this.dMX = new char[4096];
      this.dMY = new net.minecraft.world.chunk.i();
      if (var2) {
         this.dMZ = new net.minecraft.world.chunk.i();
      }
   }

   public IBlockState V(int var1, int var2, int var3) {
      IBlockState var4 = Block.aVu.hS(this.dMX[var2 << 8 | var3 << 4 | var1]);
      return var4 != null ? var4 : Blocks.cOs.yz();
   }

   public void b(int var1, int var2, int var3, IBlockState var4) {
      if (net.optifine.reflect.g.etl.F(var4)) {
         var4 = (IBlockState)net.optifine.reflect.g.g(var4, net.optifine.reflect.g.etm);
      }

      IBlockState var5 = this.V(var1, var2, var3);
      Block var6 = var5.dg();
      Block var7 = var4.dg();
      if (var6 != Blocks.cOs) {
         this.dMV--;
         if (var6.xV()) {
            this.dMW--;
         }
      }

      if (var7 != Blocks.cOs) {
         this.dMV++;
         if (var7.xV()) {
            this.dMW++;
         }
      }

      this.dMX[var2 << 8 | var3 << 4 | var1] = (char)Block.aVu.x(var4);
   }

   public Block W(int var1, int var2, int var3) {
      return this.V(var1, var2, var3).dg();
   }

   public int X(int var1, int var2, int var3) {
      IBlockState var4 = this.V(var1, var2, var3);
      return var4.dg().c(var4);
   }

   public boolean isEmpty() {
      return this.dMV == 0;
   }

   public boolean ayI() {
      return this.dMW > 0;
   }

   public int ayJ() {
      return this.dMU;
   }

   public void z(int var1, int var2, int var3, int var4) {
      this.dMZ.u(var1, var2, var3, var4);
   }

   public int Y(int var1, int var2, int var3) {
      return this.dMZ.T(var1, var2, var3);
   }

   public void A(int var1, int var2, int var3, int var4) {
      this.dMY.u(var1, var2, var3, var4);
   }

   public int Z(int var1, int var2, int var3) {
      return this.dMY.T(var1, var2, var3);
   }

   public void ayK() {
      IBlockState var1 = Blocks.cOs.yz();
      int var2 = 0;
      int var3 = 0;

      for (int var4 = 0; var4 < 16; var4++) {
         for (int var5 = 0; var5 < 16; var5++) {
            for (int var6 = 0; var6 < 16; var6++) {
               Block var7 = this.W(var6, var4, var5);
               if (var7 != Blocks.cOs) {
                  var2++;
                  if (var7.xV()) {
                     var3++;
                  }
               }
            }
         }
      }

      this.dMV = var2;
      this.dMW = var3;
   }

   public char[] ayL() {
      return this.dMX;
   }

   public void a(char[] var1) {
      this.dMX = var1;
   }

   public net.minecraft.world.chunk.i ayM() {
      return this.dMY;
   }

   public net.minecraft.world.chunk.i ayN() {
      return this.dMZ;
   }

   public void a(net.minecraft.world.chunk.i var1) {
      this.dMY = var1;
   }

   public void b(net.minecraft.world.chunk.i var1) {
      this.dMZ = var1;
   }

   public int ayO() {
      return this.dMV;
   }
}
