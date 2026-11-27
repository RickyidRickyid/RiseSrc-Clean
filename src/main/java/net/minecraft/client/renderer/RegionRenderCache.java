package net.minecraft.client.renderer;

import java.util.ArrayDeque;
import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.d;
import net.minecraft.util.Vec3i;
import net.minecraft.util.b;
import net.minecraft.world.World;
import net.minecraft.world.a;
import net.minecraft.world.chunk.e;
import net.optifine.ao;

public class RegionRenderCache extends a {
   private static final IBlockState bQW = Blocks.cOs.yz();
   private final b bQX;
   private final int[] bQY;
   private final IBlockState[] bQZ;
   private static final ArrayDeque<int[]> bRa = new ArrayDeque<>();
   private static final ArrayDeque<IBlockState[]> bRb = new ArrayDeque<>();
   private static final int bRc = net.minecraft.src.a.A(Runtime.getRuntime().availableProcessors(), 1, 32);

   public RegionRenderCache(World var1, b var2, b var3, int var4) {
      super(var1, var2, var3, var4);
      this.bQX = var2.c(new Vec3i(var4, var4, var4));
      short var5 = 8000;
      this.bQY = dg(8000);
      Arrays.fill(this.bQY, -1);
      this.bQZ = dh(8000);
   }

   @Override
   public d K(b var1) {
      int var2 = (var1.xf() >> 4) - this.dgD;
      int var3 = (var1.xj() >> 4) - this.dgE;
      return this.dEY[var2][var3].a(var1, e.dMw);
   }

   @Override
   public int b(b var1, int var2) {
      int var3 = this.N(var1);
      int var4 = this.bQY[var3];
      if (var4 == -1) {
         var4 = super.b(var1, var2);
         if (net.minecraft.src.a.apM() && !this.L(var1).dg().xX()) {
            var4 = ao.b(var1, var4);
         }

         this.bQY[var3] = var4;
      }

      return var4;
   }

   @Override
   public IBlockState L(b var1) {
      int var2 = this.N(var1);
      IBlockState var3 = this.bQZ[var2];
      if (var3 == null) {
         var3 = this.M(var1);
         this.bQZ[var2] = var3;
      }

      return var3;
   }

   private IBlockState M(b var1) {
      return super.L(var1);
   }

   private int N(b var1) {
      int var2 = var1.xf() - this.bQX.xf();
      int var3 = var1.xg() - this.bQX.xg();
      int var4 = var1.xj() - this.bQX.xj();
      return var2 * 400 + var4 * 20 + var3;
   }

   public void Lm() {
      b(this.bQY);
      a(this.bQZ);
   }

   private static int[] dg(int var0) {
      synchronized (bRa) {
         int[] var2 = bRa.pollLast();
         if (var2 == null || var2.length < var0) {
            var2 = new int[var0];
         }

         return var2;
      }
   }

   public static void b(int[] var0) {
      synchronized (bRa) {
         if (bRa.size() < bRc) {
            bRa.add(var0);
         }
      }
   }

   private static IBlockState[] dh(int var0) {
      synchronized (bRb) {
         IBlockState[] var2 = bRb.pollLast();
         if (var2 != null && var2.length >= var0) {
            Arrays.fill(var2, null);
         } else {
            var2 = new IBlockState[var0];
         }

         return var2;
      }
   }

   public static void a(IBlockState[] var0) {
      synchronized (bRb) {
         if (bRb.size() < bRc) {
            bRb.add(var0);
         }
      }
   }
}
