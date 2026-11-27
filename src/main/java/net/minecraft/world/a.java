package net.minecraft.world;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public class a implements l {
   protected int dgD;
   protected int dgE;
   protected net.minecraft.world.chunk.a[][] dEY;
   protected boolean dEZ;
   protected World bes;

   public a(World var1, net.minecraft.util.b var2, net.minecraft.util.b var3, int var4) {
      this.bes = var1;
      this.dgD = var2.xf() - var4 >> 4;
      this.dgE = var2.xj() - var4 >> 4;
      int var5 = var3.xf() + var4 >> 4;
      int var6 = var3.xj() + var4 >> 4;
      this.dEY = new net.minecraft.world.chunk.a[var5 - this.dgD + 1][var6 - this.dgE + 1];
      this.dEZ = true;

      for (int var7 = this.dgD; var7 <= var5; var7++) {
         for (int var8 = this.dgE; var8 <= var6; var8++) {
            this.dEY[var7 - this.dgD][var8 - this.dgE] = var1.aN(var7, var8);
         }
      }

      for (int var10 = var2.xf() >> 4; var10 <= var3.xf() >> 4; var10++) {
         for (int var11 = var2.xj() >> 4; var11 <= var3.xj() >> 4; var11++) {
            net.minecraft.world.chunk.a var9 = this.dEY[var10 - this.dgD][var11 - this.dgE];
            if (var9 != null && !var9.aY(var2.xg(), var3.xg())) {
               this.dEZ = false;
            }
         }
      }
   }

   @Override
   public boolean avz() {
      return this.dEZ;
   }

   @Override
   public net.minecraft.tileentity.d K(net.minecraft.util.b var1) {
      int var2 = (var1.xf() >> 4) - this.dgD;
      int var3 = (var1.xj() >> 4) - this.dgE;
      return this.dEY[var2][var3].a(var1, net.minecraft.world.chunk.e.dMv);
   }

   @Override
   public int b(net.minecraft.util.b var1, int var2) {
      int var3 = this.a(g.dFp, var1);
      int var4 = this.a(g.dFq, var1);
      if (var4 < var2) {
         var4 = var2;
      }

      return var3 << 20 | var4 << 4;
   }

   @Override
   public IBlockState L(net.minecraft.util.b var1) {
      if (var1.xg() >= 0 && var1.xg() < 256) {
         int var2 = (var1.xf() >> 4) - this.dgD;
         int var3 = (var1.xj() >> 4) - this.dgE;
         if (var2 >= 0 && var2 < this.dEY.length && var3 >= 0 && var3 < this.dEY[var2].length) {
            net.minecraft.world.chunk.a var4 = this.dEY[var2][var3];
            if (var4 != null) {
               return var4.L(var1);
            }
         }
      }

      return Blocks.cOs.yz();
   }

   @Override
   public net.minecraft.world.biome.j aF(net.minecraft.util.b var1) {
      return this.bes.aF(var1);
   }

   private int a(g var1, net.minecraft.util.b var2) {
      if (var1 == g.dFp && this.bes.dGB.awR()) {
         return 0;
      } else if (var2.xg() >= 0 && var2.xg() < 256) {
         if (this.L(var2).dg().xN()) {
            int var9 = 0;

            for (net.minecraft.util.ao var7 : net.minecraft.util.ao.values()) {
               int var8 = this.b(var1, var2.x(var7));
               if (var8 > var9) {
                  var9 = var8;
               }

               if (var9 >= 15) {
                  return var9;
               }
            }

            return var9;
         } else {
            int var3 = (var2.xf() >> 4) - this.dgD;
            int var4 = (var2.xj() >> 4) - this.dgE;
            return this.dEY[var3][var4].b(var1, var2);
         }
      } else {
         return var1.dFr;
      }
   }

   @Override
   public boolean aG(net.minecraft.util.b var1) {
      return this.L(var1).dg().xO() == Material.bhM;
   }

   public int b(g var1, net.minecraft.util.b var2) {
      if (var2.xg() >= 0 && var2.xg() < 256) {
         int var3 = (var2.xf() >> 4) - this.dgD;
         int var4 = (var2.xj() >> 4) - this.dgE;
         return this.dEY[var3][var4].b(var1, var2);
      } else {
         return var1.dFr;
      }
   }

   @Override
   public int i(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      IBlockState var3 = this.L(var1);
      return var3.dg().b(this, var1, var3, var2);
   }

   @Override
   public ap agZ() {
      return this.bes.agZ();
   }
}
