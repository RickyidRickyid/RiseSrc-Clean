package net.minecraft.client.renderer;

import java.util.BitSet;
import net.minecraft.block.Block;
import net.minecraft.util.ao;
import net.minecraft.util.b;
import net.minecraft.world.l;

public class BlockModelRenderer$AmbientOcclusionFace {
   final float[] bLa = new float[4];
   final int[] bLb = new int[4];

   public BlockModelRenderer$AmbientOcclusionFace() {
      this(null);
   }

   public BlockModelRenderer$AmbientOcclusionFace(BlockModelRenderer var1) {
   }

   public void JC() {
      short var1 = 240;
      this.bLb[0] = this.bLb[0] | 240;
      this.bLb[1] = this.bLb[1] | 240;
      this.bLb[2] = this.bLb[2] | 240;
      this.bLb[3] = this.bLb[3] | 240;
      this.bLa[0] = 1.0F;
      this.bLa[1] = 1.0F;
      this.bLa[2] = 1.0F;
      this.bLa[3] = 1.0F;
   }

   public void a(l var1, Block var2, b var3, ao var4, float[] var5, BitSet var6) {
      b var7 = var6.get(0) ? var3.x(var4) : var3;
      BlockModelRenderer$EnumNeighborInfo var8 = BlockModelRenderer$EnumNeighborInfo.f(var4);
      b var9 = var7.x(var8.bLi[0]);
      b var10 = var7.x(var8.bLi[1]);
      b var11 = var7.x(var8.bLi[2]);
      b var12 = var7.x(var8.bLi[3]);
      int var13 = var2.b(var1, var9);
      int var14 = var2.b(var1, var10);
      int var15 = var2.b(var1, var11);
      int var16 = var2.b(var1, var12);
      float var17 = BlockModelRenderer.ak(var1.L(var9).dg().ys());
      float var18 = BlockModelRenderer.ak(var1.L(var10).dg().ys());
      float var19 = BlockModelRenderer.ak(var1.L(var11).dg().ys());
      float var20 = BlockModelRenderer.ak(var1.L(var12).dg().ys());
      boolean var21 = var1.L(var9.x(var4)).dg().xL();
      boolean var22 = var1.L(var10.x(var4)).dg().xL();
      boolean var23 = var1.L(var11.x(var4)).dg().xL();
      boolean var24 = var1.L(var12.x(var4)).dg().xL();
      float var25;
      int var26;
      if (!var23 && !var21) {
         var25 = var17;
         var26 = var13;
      } else {
         b var27 = var9.x(var8.bLi[2]);
         var25 = BlockModelRenderer.ak(var1.L(var27).dg().ys());
         var26 = var2.b(var1, var27);
      }

      float var28;
      int var60;
      if (!var24 && !var21) {
         var28 = var17;
         var60 = var13;
      } else {
         b var29 = var9.x(var8.bLi[3]);
         var28 = BlockModelRenderer.ak(var1.L(var29).dg().ys());
         var60 = var2.b(var1, var29);
      }

      float var30;
      int var61;
      if (!var23 && !var22) {
         var30 = var18;
         var61 = var14;
      } else {
         b var31 = var10.x(var8.bLi[2]);
         var30 = BlockModelRenderer.ak(var1.L(var31).dg().ys());
         var61 = var2.b(var1, var31);
      }

      float var32;
      int var62;
      if (!var24 && !var22) {
         var32 = var18;
         var62 = var14;
      } else {
         b var33 = var10.x(var8.bLi[3]);
         var32 = BlockModelRenderer.ak(var1.L(var33).dg().ys());
         var62 = var2.b(var1, var33);
      }

      int var63 = var2.b(var1, var3);
      if (var6.get(0) || !var1.L(var3.x(var4)).dg().xX()) {
         var63 = var2.b(var1, var3.x(var4));
      }

      float var34 = var6.get(0) ? var1.L(var7).dg().ys() : var1.L(var3).dg().ys();
      var34 = BlockModelRenderer.ak(var34);
      BlockModelRenderer$VertexTranslations var35 = BlockModelRenderer$VertexTranslations.g(var4);
      if (var6.get(1) && var8.bLk) {
         float var65 = (var20 + var17 + var28 + var34) * 0.25F;
         float var66 = (var19 + var17 + var25 + var34) * 0.25F;
         float var67 = (var19 + var18 + var30 + var34) * 0.25F;
         float var68 = (var20 + var18 + var32 + var34) * 0.25F;
         float var40 = var5[var8.bLl[0].bLD] * var5[var8.bLl[1].bLD];
         float var41 = var5[var8.bLl[2].bLD] * var5[var8.bLl[3].bLD];
         float var42 = var5[var8.bLl[4].bLD] * var5[var8.bLl[5].bLD];
         float var43 = var5[var8.bLl[6].bLD] * var5[var8.bLl[7].bLD];
         float var44 = var5[var8.bLm[0].bLD] * var5[var8.bLm[1].bLD];
         float var45 = var5[var8.bLm[2].bLD] * var5[var8.bLm[3].bLD];
         float var46 = var5[var8.bLm[4].bLD] * var5[var8.bLm[5].bLD];
         float var47 = var5[var8.bLm[6].bLD] * var5[var8.bLm[7].bLD];
         float var48 = var5[var8.bLn[0].bLD] * var5[var8.bLn[1].bLD];
         float var49 = var5[var8.bLn[2].bLD] * var5[var8.bLn[3].bLD];
         float var50 = var5[var8.bLn[4].bLD] * var5[var8.bLn[5].bLD];
         float var51 = var5[var8.bLn[6].bLD] * var5[var8.bLn[7].bLD];
         float var52 = var5[var8.bLo[0].bLD] * var5[var8.bLo[1].bLD];
         float var53 = var5[var8.bLo[2].bLD] * var5[var8.bLo[3].bLD];
         float var54 = var5[var8.bLo[4].bLD] * var5[var8.bLo[5].bLD];
         float var55 = var5[var8.bLo[6].bLD] * var5[var8.bLo[7].bLD];
         this.bLa[var35.bLL] = var65 * var40 + var66 * var41 + var67 * var42 + var68 * var43;
         this.bLa[var35.bLM] = var65 * var44 + var66 * var45 + var67 * var46 + var68 * var47;
         this.bLa[var35.bLN] = var65 * var48 + var66 * var49 + var67 * var50 + var68 * var51;
         this.bLa[var35.bLO] = var65 * var52 + var66 * var53 + var67 * var54 + var68 * var55;
         int var56 = this.g(var16, var13, var60, var63);
         int var57 = this.g(var15, var13, var26, var63);
         int var58 = this.g(var15, var14, var61, var63);
         int var59 = this.g(var16, var14, var62, var63);
         this.bLb[var35.bLL] = this.a(var56, var57, var58, var59, var40, var41, var42, var43);
         this.bLb[var35.bLM] = this.a(var56, var57, var58, var59, var44, var45, var46, var47);
         this.bLb[var35.bLN] = this.a(var56, var57, var58, var59, var48, var49, var50, var51);
         this.bLb[var35.bLO] = this.a(var56, var57, var58, var59, var52, var53, var54, var55);
      } else {
         float var36 = (var20 + var17 + var28 + var34) * 0.25F;
         float var37 = (var19 + var17 + var25 + var34) * 0.25F;
         float var38 = (var19 + var18 + var30 + var34) * 0.25F;
         float var39 = (var20 + var18 + var32 + var34) * 0.25F;
         this.bLb[var35.bLL] = this.g(var16, var13, var60, var63);
         this.bLb[var35.bLM] = this.g(var15, var13, var26, var63);
         this.bLb[var35.bLN] = this.g(var15, var14, var61, var63);
         this.bLb[var35.bLO] = this.g(var16, var14, var62, var63);
         this.bLa[var35.bLL] = var36;
         this.bLa[var35.bLM] = var37;
         this.bLa[var35.bLN] = var38;
         this.bLa[var35.bLO] = var39;
      }
   }

   private int g(int var1, int var2, int var3, int var4) {
      if (var1 == 0) {
         var1 = var4;
      }

      if (var2 == 0) {
         var2 = var4;
      }

      if (var3 == 0) {
         var3 = var4;
      }

      return var1 + var2 + var3 + var4 >> 2 & 16711935;
   }

   int a(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      int var9 = (int)(
            (float)(var1 >> 16 & 0xFF) * var5 + (float)(var2 >> 16 & 0xFF) * var6 + (float)(var3 >> 16 & 0xFF) * var7 + (float)(var4 >> 16 & 0xFF) * var8
         )
         & 0xFF;
      int var10 = (int)((float)(var1 & 0xFF) * var5 + (float)(var2 & 0xFF) * var6 + (float)(var3 & 0xFF) * var7 + (float)(var4 & 0xFF) * var8) & 0xFF;
      return var9 << 16 | var10;
   }
}
