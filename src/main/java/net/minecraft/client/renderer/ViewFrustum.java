package net.minecraft.client.renderer;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.src.a;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.bt;
import net.minecraft.world.World;
import net.minecraft.world.b;
import net.optifine.render.i;

public class ViewFrustum {
   protected final RenderGlobal bTg;
   protected final World bTh;
   protected int bTi;
   protected int bTj;
   protected int bTk;
   public RenderChunk[] bTl;
   private final Map<b, i[]> bTm = new HashMap<>();

   public ViewFrustum(World var1, int var2, RenderGlobal var3, IRenderChunkFactory var4) {
      this.bTg = var3;
      this.bTh = var1;
      this.dj(var2);
      this.a(var4);
   }

   protected void a(IRenderChunkFactory var1) {
      int var2 = this.bTj * this.bTi * this.bTk;
      this.bTl = new RenderChunk[var2];
      int var3 = 0;

      for (int var4 = 0; var4 < this.bTj; var4++) {
         for (int var5 = 0; var5 < this.bTi; var5++) {
            for (int var6 = 0; var6 < this.bTk; var6++) {
               int var7 = (var6 * this.bTi + var5) * this.bTj + var4;
               net.minecraft.util.b var8 = new net.minecraft.util.b(var4 * 16, var5 * 16, var6 * 16);
               this.bTl[var7] = var1.a(this.bTh, this.bTg, var8, var3++);
               if (a.apT() && a.apS()) {
                  this.b(this.bTl[var7]);
               }
            }
         }
      }

      for (int var10 = 0; var10 < this.bTl.length; var10++) {
         RenderChunk var11 = this.bTl[var10];

         for (int var12 = 0; var12 < ao.dzT.length; var12++) {
            ao var13 = ao.dzT[var12];
            net.minecraft.util.b var14 = var11.m(var13);
            RenderChunk var9 = this.R(var14);
            var11.a(var13, var9);
         }
      }
   }

   public void Me() {
      for (RenderChunk var4 : this.bTl) {
         var4.Me();
      }

      this.Mf();
   }

   protected void dj(int var1) {
      int var2 = var1 * 2 + 1;
      this.bTj = var2;
      this.bTi = 16;
      this.bTk = var2;
   }

   public void r(double var1, double var3) {
      int var5 = bt.aI(var1) - 8;
      int var6 = bt.aI(var3) - 8;
      int var7 = this.bTj * 16;

      for (int var8 = 0; var8 < this.bTj; var8++) {
         int var9 = this.v(var5, var7, var8);

         for (int var10 = 0; var10 < this.bTk; var10++) {
            int var11 = this.v(var6, var7, var10);

            for (int var12 = 0; var12 < this.bTi; var12++) {
               int var13 = var12 * 16;
               RenderChunk var14 = this.bTl[(var10 * this.bTi + var12) * this.bTj + var8];
               net.minecraft.util.b var15 = var14.yY();
               if (var15.xf() != var9 || var15.xg() != var13 || var15.xj() != var11) {
                  net.minecraft.util.b var16 = new net.minecraft.util.b(var9, var13, var11);
                  if (!var16.equals(var14.yY())) {
                     var14.S(var16);
                  }
               }
            }
         }
      }
   }

   private int v(int var1, int var2, int var3) {
      int var4 = var3 * 16;
      int var5 = var4 - var1 + var2 / 2;
      if (var5 < 0) {
         var5 -= var2 - 1;
      }

      return var4 - var5 / var2 * var2;
   }

   public void e(int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = bt.aH(var1, 16);
      int var8 = bt.aH(var2, 16);
      int var9 = bt.aH(var3, 16);
      int var10 = bt.aH(var4, 16);
      int var11 = bt.aH(var5, 16);
      int var12 = bt.aH(var6, 16);

      for (int var13 = var7; var13 <= var10; var13++) {
         int var14 = var13 % this.bTj;
         if (var14 < 0) {
            var14 += this.bTj;
         }

         for (int var15 = var8; var15 <= var11; var15++) {
            int var16 = var15 % this.bTi;
            if (var16 < 0) {
               var16 += this.bTi;
            }

            for (int var17 = var9; var17 <= var12; var17++) {
               int var18 = var17 % this.bTk;
               if (var18 < 0) {
                  var18 += this.bTk;
               }

               int var19 = (var18 * this.bTi + var16) * this.bTj + var14;
               RenderChunk var20 = this.bTl[var19];
               var20.aq(true);
            }
         }
      }
   }

   public RenderChunk R(net.minecraft.util.b var1) {
      int var2 = var1.xf() >> 4;
      int var3 = var1.xg() >> 4;
      int var4 = var1.xj() >> 4;
      if (var3 >= 0 && var3 < this.bTi) {
         var2 %= this.bTj;
         if (var2 < 0) {
            var2 += this.bTj;
         }

         var4 %= this.bTk;
         if (var4 < 0) {
            var4 += this.bTk;
         }

         int var5 = (var4 * this.bTi + var3) * this.bTj + var2;
         return this.bTl[var5];
      } else {
         return null;
      }
   }

   private void b(RenderChunk var1) {
      net.minecraft.util.b var2 = var1.yY();
      int var3 = var2.xf() >> 8 << 8;
      int var4 = var2.xj() >> 8 << 8;
      b var5 = new b(var3, var4);
      av[] var6 = RenderChunk.bWY;
      i[] var7 = this.bTm.get(var5);
      if (var7 == null) {
         var7 = new i[var6.length];

         for (int var8 = 0; var8 < var6.length; var8++) {
            var7[var8] = new i(var6[var8]);
         }

         this.bTm.put(var5, var7);
      }

      for (int var10 = 0; var10 < var6.length; var10++) {
         i var9 = var7[var10];
         if (var9 != null) {
            var1.du(var10).a(var9);
         }
      }
   }

   public void Mf() {
      for (b var2 : this.bTm.keySet()) {
         i[] var3 = this.bTm.get(var2);

         for (int var4 = 0; var4 < var3.length; var4++) {
            i var5 = var3[var4];
            if (var5 != null) {
               var5.Pw();
            }

            var3[var4] = null;
         }
      }

      this.bTm.clear();
   }
}
