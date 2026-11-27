package net.optifine.override;

import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.d;
import net.minecraft.world.ap;
import net.minecraft.world.l;
import net.minecraft.world.biome.j;
import net.optifine.ao;
import net.optifine.reflect.g;

public class a implements l {
   private final net.minecraft.world.a eoU;
   private final int eoV;
   private final int eoW;
   private final int eoX;
   private final int eoY;
   private final int eoZ;
   private final int epa;
   private final int epb;
   private int[] bQY;
   private IBlockState[] bQZ;
   private final int epc;
   private final boolean epd = net.minecraft.src.a.apM();
   private static final net.optifine.util.a epe = new net.optifine.util.a(int.class, 16);
   private static final net.optifine.util.a epf = new net.optifine.util.a(IBlockState.class, 16);

   public a(net.minecraft.world.a var1, net.minecraft.util.b var2, net.minecraft.util.b var3, int var4) {
      this.eoU = var1;
      int var5 = var2.xf() - var4 >> 4;
      int var6 = var2.xg() - var4 >> 4;
      int var7 = var2.xj() - var4 >> 4;
      int var8 = var3.xf() + var4 >> 4;
      int var9 = var3.xg() + var4 >> 4;
      int var10 = var3.xj() + var4 >> 4;
      this.eoY = var8 - var5 + 1 << 4;
      this.eoZ = var9 - var6 + 1 << 4;
      this.epa = var10 - var7 + 1 << 4;
      this.epb = this.eoY * this.eoZ;
      this.epc = this.eoY * this.eoZ * this.epa;
      this.eoV = var5 << 4;
      this.eoW = var6 << 4;
      this.eoX = var7 << 4;
   }

   private int N(net.minecraft.util.b var1) {
      int var2 = var1.xf() - this.eoV;
      if (var2 >= 0 && var2 < this.eoY) {
         int var3 = var1.xg() - this.eoW;
         if (var3 >= 0 && var3 < this.eoZ) {
            int var4 = var1.xj() - this.eoX;
            return var4 >= 0 && var4 < this.epa ? var4 * this.epb + var3 * this.eoY + var2 : -1;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   @Override
   public int b(net.minecraft.util.b var1, int var2) {
      int var3 = this.N(var1);
      if (var3 >= 0 && var3 < this.epc && this.bQY != null) {
         int var4 = this.bQY[var3];
         if (var4 == -1) {
            var4 = this.h(var1, var2);
            this.bQY[var3] = var4;
         }

         return var4;
      } else {
         return this.h(var1, var2);
      }
   }

   private int h(net.minecraft.util.b var1, int var2) {
      int var3 = this.eoU.b(var1, var2);
      if (this.epd && !this.L(var1).dg().xX()) {
         var3 = ao.b(var1, var3);
      }

      return var3;
   }

   @Override
   public IBlockState L(net.minecraft.util.b var1) {
      int var2 = this.N(var1);
      if (var2 >= 0 && var2 < this.epc && this.bQZ != null) {
         IBlockState var3 = this.bQZ[var2];
         if (var3 == null) {
            var3 = this.eoU.L(var1);
            this.bQZ[var2] = var3;
         }

         return var3;
      } else {
         return this.eoU.L(var1);
      }
   }

   public void aDZ() {
      if (this.bQY == null) {
         this.bQY = (int[])epe.kr(this.epc);
      }

      Arrays.fill(this.bQY, -1);
      if (this.bQZ == null) {
         this.bQZ = (IBlockState[])epf.kr(this.epc);
      }

      Arrays.fill(this.bQZ, null);
   }

   public void aEa() {
      epe.G(this.bQY);
      this.bQY = null;
      epf.G(this.bQZ);
      this.bQZ = null;
   }

   @Override
   public boolean avz() {
      return this.eoU.avz();
   }

   @Override
   public j aF(net.minecraft.util.b var1) {
      return this.eoU.aF(var1);
   }

   @Override
   public int i(net.minecraft.util.b var1, net.minecraft.util.ao var2) {
      return this.eoU.i(var1, var2);
   }

   @Override
   public d K(net.minecraft.util.b var1) {
      return this.eoU.K(var1);
   }

   @Override
   public ap agZ() {
      return this.eoU.agZ();
   }

   @Override
   public boolean aG(net.minecraft.util.b var1) {
      return this.eoU.aG(var1);
   }

   public boolean a(net.minecraft.util.b var1, net.minecraft.util.ao var2, boolean var3) {
      return g.b(this.eoU, g.erL, var1, var2, var3);
   }
}
