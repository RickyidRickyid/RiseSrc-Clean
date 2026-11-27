package net.optifine.shaders;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.lwjgl.opengl.GL20;

public class z {
   int ezp;
   int ezq;
   int ezr;
   int ezs;
   boolean ezt;
   boolean ezu;
   boolean ezv;
   boolean ezw;
   long[] ezx = new long[10];
   int ezy = 0;

   public z() {
      this.ezx[this.ezy] = 0L;
   }

   public static void d(WorldRenderer var0) {
      var0.bTG = new z();
   }

   public void S(long var1) {
      this.ezy++;
      this.ezx[this.ezy] = var1;
   }

   public void aFF() {
      this.ezx[this.ezy] = 0L;
      this.ezy--;
   }

   public static void b(IBlockState var0, net.minecraft.util.b var1, net.minecraft.world.l var2, WorldRenderer var3) {
      Block var4 = var0.dg();
      int var5;
      int var6;
      if (var0 instanceof BlockStateBase var7) {
         var5 = var7.AI();
         var6 = var7.yP();
      } else {
         var5 = Block.i(var4);
         var6 = var4.c(var0);
      }

      int var11 = b.bL(var5, var6);
      if (var11 >= 0) {
         var5 = var11;
      }

      int var8 = var4.xT();
      int var9 = ((var8 & 65535) << 16) + (var5 & 65535);
      int var10 = var6 & 65535;
      var3.bTG.S(((long)var10 << 32) + (long)var9);
   }

   public static void e(WorldRenderer var0) {
      var0.bTG.aFF();
   }

   public static boolean a(boolean var0, WorldRenderer var1) {
      var1.bTG.aFF();
      return var0;
   }

   public static void f(WorldRenderer var0) {
      z var1 = var0.bTG;
      VertexFormat var2 = var0.Mn();
      var1.ezp = var2.PF() / 4;
      var1.ezt = var2.Pz();
      var1.ezu = var1.ezt;
      var1.ezv = var2.dQ(0);
      var1.ezq = var1.ezt ? var2.PA() / 4 : 0;
      var1.ezr = var1.ezv ? var2.dR(0) / 4 : 0;
      var1.ezs = 8;
   }

   public static void g(WorldRenderer var0) {
      if (var0.bTr == 0) {
         f(var0);
      }
   }

   public static void h(WorldRenderer var0) {
      z var1 = var0.bTG;
      if (var1.ezp == 14) {
         if (var0.bTv == 7 && var0.bTr % 4 == 0) {
            var1.a(var0, var0.Mh() - 4 * var1.ezp);
         }

         long var2 = var1.ezx[var1.ezy];
         int var4 = var0.Mh() - 14 + 12;
         var0.bTo.put(var4, (int)var2);
         var0.bTo.put(var4 + 1, (int)(var2 >> 32));
      }
   }

   public static void a(WorldRenderer var0, int[] var1) {
      if (var0.bTr == 0) {
         f(var0);
      }

      z var2 = var0.bTG;
      if (var2.ezp == 14) {
         long var3 = var2.ezx[var2.ezy];

         for (int var5 = 12; var5 + 1 < var1.length; var5 += 14) {
            var1[var5] = (int)var3;
            var1[var5 + 1] = (int)(var3 >> 32);
         }
      }
   }

   public static void a(WorldRenderer var0, ByteBuffer var1) {
      if (var0.bTr == 0) {
         f(var0);
      }

      z var2 = var0.bTG;
      if (var2.ezp == 14) {
         long var3 = var2.ezx[var2.ezy];
         int var5 = var1.limit() / 4;

         for (int var6 = 12; var6 + 1 < var5; var6 += 14) {
            int var7 = (int)var3;
            int var8 = (int)(var3 >> 32);
            var1.putInt(var6 * 4, var7);
            var1.putInt((var6 + 1) * 4, var8);
         }
      }
   }

   public static void i(WorldRenderer var0) {
      z var1 = var0.bTG;
      if (var1.ezp == 14 && var0.bTv == 7 && var0.bTr % 4 == 0) {
         var1.a(var0, var0.Mh() - 4 * var1.ezp);
      }
   }

   public void a(WorldRenderer var1, int var2) {
      FloatBuffer var3 = var1.bTq;
      IntBuffer var4 = var1.bTo;
      int var5 = var1.Mh();
      float var6 = var3.get(var2 + 0 * this.ezp);
      float var7 = var3.get(var2 + 0 * this.ezp + 1);
      float var8 = var3.get(var2 + 0 * this.ezp + 2);
      float var9 = var3.get(var2 + 0 * this.ezp + this.ezr);
      float var10 = var3.get(var2 + 0 * this.ezp + this.ezr + 1);
      float var11 = var3.get(var2 + 1 * this.ezp);
      float var12 = var3.get(var2 + 1 * this.ezp + 1);
      float var13 = var3.get(var2 + 1 * this.ezp + 2);
      float var14 = var3.get(var2 + 1 * this.ezp + this.ezr);
      float var15 = var3.get(var2 + 1 * this.ezp + this.ezr + 1);
      float var16 = var3.get(var2 + 2 * this.ezp);
      float var17 = var3.get(var2 + 2 * this.ezp + 1);
      float var18 = var3.get(var2 + 2 * this.ezp + 2);
      float var19 = var3.get(var2 + 2 * this.ezp + this.ezr);
      float var20 = var3.get(var2 + 2 * this.ezp + this.ezr + 1);
      float var21 = var3.get(var2 + 3 * this.ezp);
      float var22 = var3.get(var2 + 3 * this.ezp + 1);
      float var23 = var3.get(var2 + 3 * this.ezp + 2);
      float var24 = var3.get(var2 + 3 * this.ezp + this.ezr);
      float var25 = var3.get(var2 + 3 * this.ezp + this.ezr + 1);
      float var26 = var16 - var6;
      float var27 = var17 - var7;
      float var28 = var18 - var8;
      float var29 = var21 - var11;
      float var30 = var22 - var12;
      float var31 = var23 - var13;
      float var32 = var27 * var31 - var30 * var28;
      float var33 = var28 * var29 - var31 * var26;
      float var34 = var26 * var30 - var29 * var27;
      float var35 = var32 * var32 + var33 * var33 + var34 * var34;
      float var36 = (double)var35 != 0.0 ? (float)(1.0 / Math.sqrt((double)var35)) : 1.0F;
      var32 *= var36;
      var33 *= var36;
      var34 *= var36;
      var26 = var11 - var6;
      var27 = var12 - var7;
      var28 = var13 - var8;
      float var37 = var14 - var9;
      float var38 = var15 - var10;
      var29 = var16 - var6;
      var30 = var17 - var7;
      var31 = var18 - var8;
      float var39 = var19 - var9;
      float var40 = var20 - var10;
      float var41 = var37 * var40 - var39 * var38;
      float var42 = var41 != 0.0F ? 1.0F / var41 : 1.0F;
      float var43 = (var40 * var26 - var38 * var29) * var42;
      float var44 = (var40 * var27 - var38 * var30) * var42;
      float var45 = (var40 * var28 - var38 * var31) * var42;
      float var46 = (var37 * var29 - var39 * var26) * var42;
      float var47 = (var37 * var30 - var39 * var27) * var42;
      float var48 = (var37 * var31 - var39 * var28) * var42;
      var35 = var43 * var43 + var44 * var44 + var45 * var45;
      var36 = (double)var35 != 0.0 ? (float)(1.0 / Math.sqrt((double)var35)) : 1.0F;
      var43 *= var36;
      var44 *= var36;
      var45 *= var36;
      var35 = var46 * var46 + var47 * var47 + var48 * var48;
      var36 = (double)var35 != 0.0 ? (float)(1.0 / Math.sqrt((double)var35)) : 1.0F;
      var46 *= var36;
      var47 *= var36;
      var48 *= var36;
      float var49 = var34 * var44 - var33 * var45;
      float var50 = var32 * var45 - var34 * var43;
      float var51 = var33 * var43 - var32 * var44;
      float var52 = var46 * var49 + var47 * var50 + var48 * var51 < 0.0F ? -1.0F : 1.0F;
      int var53 = (int)(var32 * 127.0F) & 0xFF;
      int var54 = (int)(var33 * 127.0F) & 0xFF;
      int var55 = (int)(var34 * 127.0F) & 0xFF;
      int var56 = (var55 << 16) + (var54 << 8) + var53;
      var4.put(var2 + 0 * this.ezp + this.ezq, var56);
      var4.put(var2 + 1 * this.ezp + this.ezq, var56);
      var4.put(var2 + 2 * this.ezp + this.ezq, var56);
      var4.put(var2 + 3 * this.ezp + this.ezq, var56);
      int var57 = ((int)(var43 * 32767.0F) & 65535) + (((int)(var44 * 32767.0F) & 65535) << 16);
      int var58 = ((int)(var45 * 32767.0F) & 65535) + (((int)(var52 * 32767.0F) & 65535) << 16);
      var4.put(var2 + 0 * this.ezp + 10, var57);
      var4.put(var2 + 0 * this.ezp + 10 + 1, var58);
      var4.put(var2 + 1 * this.ezp + 10, var57);
      var4.put(var2 + 1 * this.ezp + 10 + 1, var58);
      var4.put(var2 + 2 * this.ezp + 10, var57);
      var4.put(var2 + 2 * this.ezp + 10 + 1, var58);
      var4.put(var2 + 3 * this.ezp + 10, var57);
      var4.put(var2 + 3 * this.ezp + 10 + 1, var58);
      float var59 = (var9 + var14 + var19 + var24) / 4.0F;
      float var60 = (var10 + var15 + var20 + var25) / 4.0F;
      var3.put(var2 + 0 * this.ezp + 8, var59);
      var3.put(var2 + 0 * this.ezp + 8 + 1, var60);
      var3.put(var2 + 1 * this.ezp + 8, var59);
      var3.put(var2 + 1 * this.ezp + 8 + 1, var60);
      var3.put(var2 + 2 * this.ezp + 8, var59);
      var3.put(var2 + 2 * this.ezp + 8 + 1, var60);
      var3.put(var2 + 3 * this.ezp + 8, var59);
      var3.put(var2 + 3 * this.ezp + 8 + 1, var60);
   }

   public static void j(WorldRenderer var0) {
      if (var0.Mn().Pz() && var0.bTv == 7 && var0.bTr % 4 == 0) {
         z var1 = var0.bTG;
         f(var0);
         int var2 = var0.bTr * var1.ezp;

         for (int var3 = 0; var3 < var2; var3 += var1.ezp * 4) {
            var1.a(var0, var3);
         }
      }
   }

   public static void a(int var0, int var1, int var2, WorldRenderer var3) {
      if (var2 != 0) {
         VertexFormat var4 = var3.Mn();
         int var5 = var4.PF();
         if (var5 == 56) {
            ByteBuffer var6 = var3.Mm();
            var6.position(32);
            GL20.glVertexAttribPointer(ah.eCz, 2, 5126, false, var5, var6);
            var6.position(40);
            GL20.glVertexAttribPointer(ah.eCA, 4, 5122, false, var5, var6);
            var6.position(48);
            GL20.glVertexAttribPointer(ah.eCy, 3, 5122, false, var5, var6);
            var6.position(0);
            GL20.glEnableVertexAttribArray(ah.eCz);
            GL20.glEnableVertexAttribArray(ah.eCA);
            GL20.glEnableVertexAttribArray(ah.eCy);
            GlStateManager.r(var0, var1, var2);
            GL20.glDisableVertexAttribArray(ah.eCz);
            GL20.glDisableVertexAttribArray(ah.eCA);
            GL20.glDisableVertexAttribArray(ah.eCy);
         } else {
            GlStateManager.r(var0, var1, var2);
         }
      }
   }
}
