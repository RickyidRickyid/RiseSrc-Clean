package net.minecraft.client.renderer;

import java.util.BitSet;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.Block$EnumOffsetType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.d;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.crash.i;
import net.minecraft.src.a;
import net.minecraft.util.Vec3i;
import net.minecraft.util.ao;
import net.minecraft.util.av;
import net.minecraft.util.b;
import net.minecraft.util.bt;
import net.minecraft.util.cl;
import net.minecraft.world.l;
import net.optifine.s;
import net.optifine.model.c;
import net.optifine.reflect.g;
import net.optifine.shaders.ah;
import net.optifine.shaders.z;

public class BlockModelRenderer {
   private static float bKU = 0.2F;
   private static boolean bKV = false;
   private static final av[] bKW = new av[]{av.dBn, av.dBm, av.dBo};
   final Tessellator bKX = Tessellator.LU();
   final WorldRenderer bKY = this.bKX.LV();

   public BlockModelRenderer() {
      if (g.esP.aEm()) {
         g.a(g.esP, Boolean.valueOf(false));
      }
   }

   public boolean a(l var1, IBakedModel var2, IBlockState var3, b var4, WorldRenderer var5) {
      Block var6 = var3.dg();
      var6.c(var1, var4);
      return this.a(var1, var2, var3, var4, var5, true);
   }

   public boolean a(l var1, IBakedModel var2, IBlockState var3, b var4, WorldRenderer var5, boolean var6) {
      boolean var7 = d.BJ() && var3.dg().xM() == 0 && var2.Nd();

      try {
         if (a.aps()) {
            z.b(var3, var4, var1, var5);
         }

         net.optifine.render.g var8 = var5.b(var3, var4);
         var2 = net.optifine.model.a.a(var2, var3, var8);
         boolean var13 = var7 ? this.b(var1, var2, var3, var4, var5, var6) : this.c(var1, var2, var3, var4, var5, var6);
         if (var13) {
            this.a(var1, var2, var3, var4, var5, var6, 0L, var8, var7);
         }

         if (a.aps()) {
            z.e(var5);
         }

         return var13;
      } catch (Throwable var11) {
         net.minecraft.crash.a var9 = net.minecraft.crash.a.a(var11, "Tesselating block model");
         i var10 = var9.eb("Block model being tesselated");
         i.a(var10, var4, var3);
         var10.b("Using AO", var7);
         throw new cl(var9);
      }
   }

   public boolean a(l var1, IBakedModel var2, Block var3, b var4, WorldRenderer var5, boolean var6) {
      IBlockState var7 = var1.L(var4);
      return this.b(var1, var2, var7, var4, var5, var6);
   }

   private boolean b(l var1, IBakedModel var2, IBlockState var3, b var4, WorldRenderer var5, boolean var6) {
      boolean var7 = false;
      Block var8 = var3.dg();
      net.optifine.render.g var9 = var5.b(var3, var4);
      av var10 = var5.ya();

      for (ao var14 : ao.dzT) {
         List var15 = var2.p(var14);
         if (!var15.isEmpty()) {
            b var16 = var4.x(var14);
            if (!var6 || var8.a(var1, var16, var14)) {
               var15 = net.optifine.model.a.a(var15, var1, var3, var4, var14, var10, 0L, var9);
               this.a(var1, var3, var4, var5, var15, var9);
               var7 = true;
            }
         }
      }

      List var17 = var2.QW();
      if (var17.size() > 0) {
         var17 = net.optifine.model.a.a(var17, var1, var3, var4, null, var10, 0L, var9);
         this.a(var1, var3, var4, var5, var17, var9);
         var7 = true;
      }

      return var7;
   }

   public boolean b(l var1, IBakedModel var2, Block var3, b var4, WorldRenderer var5, boolean var6) {
      IBlockState var7 = var1.L(var4);
      return this.c(var1, var2, var7, var4, var5, var6);
   }

   public boolean c(l var1, IBakedModel var2, IBlockState var3, b var4, WorldRenderer var5, boolean var6) {
      boolean var7 = false;
      Block var8 = var3.dg();
      net.optifine.render.g var9 = var5.b(var3, var4);
      av var10 = var5.ya();

      for (ao var14 : ao.dzT) {
         List var15 = var2.p(var14);
         if (!var15.isEmpty()) {
            b var16 = var4.x(var14);
            if (!var6 || var8.a(var1, var16, var14)) {
               int var17 = var8.b(var1, var16);
               var15 = net.optifine.model.a.a(var15, var1, var3, var4, var14, var10, 0L, var9);
               this.a(var1, var3, var4, var14, var17, false, var5, var15, var9);
               var7 = true;
            }
         }
      }

      List var18 = var2.QW();
      if (var18.size() > 0) {
         var18 = net.optifine.model.a.a(var18, var1, var3, var4, null, var10, 0L, var9);
         this.a(var1, var3, var4, null, -1, true, var5, var18, var9);
         var7 = true;
      }

      return var7;
   }

   private void a(l var1, IBlockState var2, b var3, WorldRenderer var4, List<BakedQuad> var5, net.optifine.render.g var6) {
      Block var7 = var2.dg();
      float[] var8 = var6.aEH();
      BitSet var9 = var6.aEI();
      BlockModelRenderer$AmbientOcclusionFace var10 = var6.aEJ();
      double var11 = (double)var3.xf();
      double var13 = (double)var3.xg();
      double var15 = (double)var3.xj();
      Block$EnumOffsetType var17 = var7.yA();
      if (var17 != Block$EnumOffsetType.aWh) {
         long var18 = bt.g(var3);
         var11 += ((double)((float)(var18 >> 16 & 15L) / 15.0F) - 0.5) * 0.5;
         var15 += ((double)((float)(var18 >> 24 & 15L) / 15.0F) - 0.5) * 0.5;
         if (var17 == Block$EnumOffsetType.aWj) {
            var13 += ((double)((float)(var18 >> 20 & 15L) / 15.0F) - 1.0) * 0.2;
         }
      }

      for (BakedQuad var19 : var5) {
         this.a(var7, var19.MB(), var19.ME(), var8, var9);
         var10.a(var1, var7, var3, var19.ME(), var8, var9);
         if (var19.MA().cbT) {
            var10.JC();
         }

         if (var4.Mq()) {
            var4.c(var19.MF());
         } else {
            var4.c(var19.MB());
         }

         var4.b(var19.MA());
         var4.q(var10.bLb[0], var10.bLb[1], var10.bLb[2], var10.bLb[3]);
         int var20 = s.a(var19, var2, var1, var3, var6);
         if (!var19.MC() && var20 == -1) {
            if (bKV) {
               var4.c(1.0F, 1.0F, 1.0F, var10.bLa[0], 4);
               var4.c(1.0F, 1.0F, 1.0F, var10.bLa[1], 3);
               var4.c(1.0F, 1.0F, 1.0F, var10.bLa[2], 2);
               var4.c(1.0F, 1.0F, 1.0F, var10.bLa[3], 1);
            } else {
               var4.a(var10.bLa[0], var10.bLa[0], var10.bLa[0], 4);
               var4.a(var10.bLa[1], var10.bLa[1], var10.bLa[1], 3);
               var4.a(var10.bLa[2], var10.bLa[2], var10.bLa[2], 2);
               var4.a(var10.bLa[3], var10.bLa[3], var10.bLa[3], 1);
            }
         } else {
            int var21;
            if (var20 != -1) {
               var21 = var20;
            } else {
               var21 = var7.a(var1, var3, var19.MD());
            }

            if (EntityRenderer.bMp) {
               var21 = TextureUtil.dM(var21);
            }

            float var22 = (float)(var21 >> 16 & 0xFF) / 255.0F;
            float var23 = (float)(var21 >> 8 & 0xFF) / 255.0F;
            float var24 = (float)(var21 & 0xFF) / 255.0F;
            if (bKV) {
               var4.c(var22, var23, var24, var10.bLa[0], 4);
               var4.c(var22, var23, var24, var10.bLa[1], 3);
               var4.c(var22, var23, var24, var10.bLa[2], 2);
               var4.c(var22, var23, var24, var10.bLa[3], 1);
            } else {
               var4.a(var10.bLa[0] * var22, var10.bLa[0] * var23, var10.bLa[0] * var24, 4);
               var4.a(var10.bLa[1] * var22, var10.bLa[1] * var23, var10.bLa[1] * var24, 3);
               var4.a(var10.bLa[2] * var22, var10.bLa[2] * var23, var10.bLa[2] * var24, 2);
               var4.a(var10.bLa[3] * var22, var10.bLa[3] * var23, var10.bLa[3] * var24, 1);
            }
         }

         var4.G(var11, var13, var15);
      }
   }

   private void a(Block var1, int[] var2, ao var3, float[] var4, BitSet var5) {
      float var6 = 32.0F;
      float var7 = 32.0F;
      float var8 = 32.0F;
      float var9 = -32.0F;
      float var10 = -32.0F;
      float var11 = -32.0F;
      int var12 = var2.length / 4;

      for (int var13 = 0; var13 < 4; var13++) {
         float var14 = Float.intBitsToFloat(var2[var13 * var12]);
         float var15 = Float.intBitsToFloat(var2[var13 * var12 + 1]);
         float var16 = Float.intBitsToFloat(var2[var13 * var12 + 2]);
         var6 = Math.min(var6, var14);
         var7 = Math.min(var7, var15);
         var8 = Math.min(var8, var16);
         var9 = Math.max(var9, var14);
         var10 = Math.max(var10, var15);
         var11 = Math.max(var11, var16);
      }

      if (var4 != null) {
         var4[ao.dzK.PK()] = var6;
         var4[ao.dzL.PK()] = var9;
         var4[ao.dzG.PK()] = var7;
         var4[ao.dzH.PK()] = var10;
         var4[ao.dzI.PK()] = var8;
         var4[ao.dzJ.PK()] = var11;
         int var17 = ao.dzT.length;
         var4[ao.dzK.PK() + var17] = 1.0F - var6;
         var4[ao.dzL.PK() + var17] = 1.0F - var9;
         var4[ao.dzG.PK() + var17] = 1.0F - var7;
         var4[ao.dzH.PK() + var17] = 1.0F - var10;
         var4[ao.dzI.PK() + var17] = 1.0F - var8;
         var4[ao.dzJ.PK() + var17] = 1.0F - var11;
      }

      switch (var3) {
         case dzG:
            var5.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var7 < 1.0E-4F || var1.xS()) && var7 == var10);
            break;
         case dzH:
            var5.set(1, var6 >= 1.0E-4F || var8 >= 1.0E-4F || var9 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var10 > 0.9999F || var1.xS()) && var7 == var10);
            break;
         case dzI:
            var5.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
            var5.set(0, (var8 < 1.0E-4F || var1.xS()) && var8 == var11);
            break;
         case dzJ:
            var5.set(1, var6 >= 1.0E-4F || var7 >= 1.0E-4F || var9 <= 0.9999F || var10 <= 0.9999F);
            var5.set(0, (var11 > 0.9999F || var1.xS()) && var8 == var11);
            break;
         case dzK:
            var5.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var6 < 1.0E-4F || var1.xS()) && var6 == var9);
            break;
         case dzL:
            var5.set(1, var7 >= 1.0E-4F || var8 >= 1.0E-4F || var10 <= 0.9999F || var11 <= 0.9999F);
            var5.set(0, (var9 > 0.9999F || var1.xS()) && var6 == var9);
      }
   }

   private void a(l var1, IBlockState var2, b var3, ao var4, int var5, boolean var6, WorldRenderer var7, List<BakedQuad> var8, net.optifine.render.g var9) {
      Block var10 = var2.dg();
      BitSet var11 = var9.aEI();
      double var12 = (double)var3.xf();
      double var14 = (double)var3.xg();
      double var16 = (double)var3.xj();
      Block$EnumOffsetType var18 = var10.yA();
      if (var18 != Block$EnumOffsetType.aWh) {
         int var19 = var3.xf();
         int var20 = var3.xj();
         long var21 = (long)var19 * 3129871L ^ (long)var20 * 116129781L;
         var21 = var21 * var21 * 42317861L + var21 * 11L;
         var12 += ((double)((float)(var21 >> 16 & 15L) / 15.0F) - 0.5) * 0.5;
         var16 += ((double)((float)(var21 >> 24 & 15L) / 15.0F) - 0.5) * 0.5;
         if (var18 == Block$EnumOffsetType.aWj) {
            var14 += ((double)((float)(var21 >> 20 & 15L) / 15.0F) - 1.0) * 0.2;
         }
      }

      for (BakedQuad var27 : var8) {
         if (var6) {
            this.a(var10, var27.MB(), var27.ME(), null, var11);
            var5 = var11.get(0) ? var10.b(var1, var3.x(var27.ME())) : var10.b(var1, var3);
         }

         if (var27.MA().cbT) {
            var5 |= 240;
         }

         if (var7.Mq()) {
            var7.c(var27.MF());
         } else {
            var7.c(var27.MB());
         }

         var7.b(var27.MA());
         var7.q(var5, var5, var5, var5);
         int var29 = s.a(var27, var2, var1, var3, var9);
         if (var27.MC() || var29 != -1) {
            int var22;
            if (var29 != -1) {
               var22 = var29;
            } else {
               var22 = var10.a(var1, var3, var27.MD());
            }

            if (EntityRenderer.bMp) {
               var22 = TextureUtil.dM(var22);
            }

            float var23 = (float)(var22 >> 16 & 0xFF) / 255.0F;
            float var24 = (float)(var22 >> 8 & 0xFF) / 255.0F;
            float var25 = (float)(var22 & 0xFF) / 255.0F;
            var7.a(var23, var24, var25, 4);
            var7.a(var23, var24, var25, 3);
            var7.a(var23, var24, var25, 2);
            var7.a(var23, var24, var25, 1);
         }

         var7.G(var12, var14, var16);
      }
   }

   public void a(IBakedModel var1, float var2, float var3, float var4, float var5) {
      for (ao var9 : ao.dzT) {
         this.a(var2, var3, var4, var5, var1.p(var9));
      }

      this.a(var2, var3, var4, var5, var1.QW());
   }

   public void a(IBakedModel var1, IBlockState var2, float var3, boolean var4) {
      Block var5 = var2.dg();
      var5.yj();
      GlStateManager.d(90.0F, 0.0F, 1.0F, 0.0F);
      int var6 = var5.e(var5.g(var2));
      if (EntityRenderer.bMp) {
         var6 = TextureUtil.dM(var6);
      }

      float var7 = (float)(var6 >> 16 & 0xFF) / 255.0F;
      float var8 = (float)(var6 >> 8 & 0xFF) / 255.0F;
      float var9 = (float)(var6 & 0xFF) / 255.0F;
      if (!var4) {
         GlStateManager.e(var3, var3, var3, 1.0F);
      }

      this.a(var1, var3, var7, var8, var9);
   }

   private void a(float var1, float var2, float var3, float var4, List<BakedQuad> var5) {
      for (BakedQuad var7 : var5) {
         this.bKY.a(7, DefaultVertexFormats.ceU);
         this.bKY.c(var7.MB());
         this.bKY.b(var7.MA());
         if (var7.MC()) {
            this.bKY.o(var2 * var1, var3 * var1, var4 * var1);
         } else {
            this.bKY.o(var1, var1, var1);
         }

         Vec3i var8 = var7.ME().aty();
         this.bKY.m((float)var8.xf(), (float)var8.xg(), (float)var8.xj());
         this.bKX.qu();
      }
   }

   public static float ak(float var0) {
      return var0 == 0.2F ? bKU : var0;
   }

   public static void JB() {
      bKU = 1.0F - a.aoz() * 0.8F;
      bKV = a.aps() && ah.aGe();
   }

   private void a(l var1, IBakedModel var2, IBlockState var3, b var4, WorldRenderer var5, boolean var6, long var7, net.optifine.render.g var9, boolean var10) {
      if (var9.aES()) {
         for (av var14 : bKW) {
            c var15 = var9.k(var14);
            if (var15.size() > 0) {
               RegionRenderCacheBuilder var16 = var9.Ns();
               if (var16 != null) {
                  WorldRenderer var17 = var16.b(var14);
                  if (!var17.Mt()) {
                     var17.a(7, DefaultVertexFormats.ceT);
                     var17.I(var5.Mu(), var5.Mv(), var5.Mw());
                  }

                  for (int var18 = 0; var18 < var15.size(); var18++) {
                     BakedQuad var19 = var15.jz(var18);
                     List var20 = var15.c(var19);
                     IBlockState var21 = var15.is(var18);
                     if (var19.MO() != null) {
                        var15.a(var19.MO(), var21);
                     }

                     var9.c(var21, var4);
                     if (var10) {
                        this.a(var1, var21, var4, var17, var20, var9);
                     } else {
                        int var22 = var21.dg().b(var1, var4.x(var19.ME()));
                        this.a(var1, var21, var4, var19.ME(), var22, false, var17, var20, var9);
                     }
                  }
               }

               var15.clear();
            }
         }
      }

      if (a.aoX() && !var9.aEK() && net.optifine.b.a(var1, var3, var4)) {
         IBakedModel var23 = net.optifine.b.aAM();
         IBlockState var24 = net.optifine.b.aAN();
         this.a(var1, var23, var24, var4, var5, var6);
      }
   }
}
